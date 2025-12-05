package service;

import dao.MessageDao;
import java.util.List;
import model.Messages;
import model.Users;

public class ChatService {

    private final MessageDao messageDao;

    public ChatService() {
        this.messageDao = new MessageDao();
    }

    public void sendMessage(Messages msg) {
        messageDao.save(msg); // You’ll need to implement `save` in MessageDao
    }

    public List<Messages> getChatBetween(int user1, int user2) {
        return messageDao.getChatBetween(user1, user2);
    }
    public List<Users> getChatSendersForOwner(int ownerId){
        return messageDao.getChatSendersForOwner(ownerId);
    }
     public List<Users> getUsersChattedWith(int ownerID){
         return messageDao.getUsersChattedWith(ownerID);
     }
     public List<Users> getShopsChattedWith(int userID){
         return messageDao.getShopsChattedWith(userID);
     }
}
