/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.time.LocalDateTime;

/**
 *
 * @author ADMIN
 */

public class ChatMessage {

    public enum Sender {
        USER, AI;
    }

    private Sender sender;
    private String message;
    private LocalDateTime timestamp;

    public ChatMessage(Sender sender, String message) {
        this.sender = sender;
        this.message = message;
        this.timestamp = LocalDateTime.now();
    }

    // Getters and Setters
}
