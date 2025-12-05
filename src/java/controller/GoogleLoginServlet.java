package controller;

import com.google.api.client.googleapis.auth.oauth2.GoogleIdToken;
import com.google.api.client.googleapis.auth.oauth2.GoogleIdTokenVerifier;
import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.json.jackson2.JacksonFactory;
import com.google.gson.Gson;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.BufferedReader;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.Date;
import java.util.Map;
import model.Roles;
import model.Users;
import service.UserService;

@WebServlet("/google-login")
public class GoogleLoginServlet extends HttpServlet {

    private static final String CLIENT_ID = "183083485534-i6uc4l59spuscbbb1gk6ndq6r1jtjirs.apps.googleusercontent.com";
    private UserService userService;

    @Override
    public void init() throws ServletException {
        userService = new UserService();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        StringBuilder jsonBody = new StringBuilder();
        String line;
        BufferedReader reader = request.getReader();
        while ((line = reader.readLine()) != null) {
            jsonBody.append(line);
        }

        Gson gson = new Gson();
        Map<String, String> jsonMap = gson.fromJson(jsonBody.toString(), Map.class);
        String idTokenString = jsonMap.get("idToken");
        String roleParam = jsonMap.get("role"); // "user" hoặc "store"

        JacksonFactory jsonFactory = JacksonFactory.getDefaultInstance();

        try {
            GoogleIdTokenVerifier verifier = new GoogleIdTokenVerifier.Builder(
                    GoogleNetHttpTransport.newTrustedTransport(),
                    jsonFactory
            ).setAudience(Collections.singletonList(CLIENT_ID)).build();

            GoogleIdToken idToken = verifier.verify(idTokenString);

            if (idToken != null) {
                GoogleIdToken.Payload payload = idToken.getPayload();
                String email = payload.getEmail();
                String name = (String) payload.get("name");

                // Kiểm tra xem người dùng đã tồn tại chưa
                Users existingUser = userService.getUserByEmail(email);

                if (existingUser == null) {
                    Users newUser = new Users();
                    newUser.setEmail(email);
                    newUser.setUsername(email); // Username là email
                    newUser.setPassword("1"); // OAuth không cần mật khẩu
                    newUser.setStatus(true);
                    newUser.setCreateTime(new Date());
                    newUser.setUserCode(userService.generateNextUserCode());

                    // Trường tạm thời để tránh null
                    newUser.setIDNumber("");
                    newUser.setPhone("");
                    newUser.setAddress("");

                    // Gán role theo lựa chọn từ client
                    Roles selectedRole;
                    if ("store".equalsIgnoreCase(roleParam)) {
                        selectedRole = userService.getRoleByName("Store Owner"); // Store owner
                    } else {
                        selectedRole = userService.getRoleByName("User"); // Default user
                    }
                    newUser.setRoleID(selectedRole);

                    userService.insertUser(newUser);
                    existingUser = newUser;
                }

                // Lưu session
                HttpSession session = request.getSession();
                session.setAttribute("UserLogin", existingUser);
                session.setAttribute("userId", existingUser.getUserID());

                // Phản hồi JSON
                Map<String, Object> responseMap = Map.of(
                        "success", true,
                        "email", existingUser.getEmail(),
                        "name", existingUser.getUsername()
                );
                response.setContentType("application/json");
                response.setCharacterEncoding("UTF-8");
                response.getWriter().write(gson.toJson(responseMap));

            } else {
                response.setContentType("application/json");
                response.setCharacterEncoding("UTF-8");
                response.getWriter().write("{\"success\":false}");
            }

        } catch (GeneralSecurityException | IOException e) {
            e.printStackTrace();
            response.setContentType("application/json");
            response.setCharacterEncoding("UTF-8");
            response.getWriter().write("{\"success\":false}");
        }
    }
}
