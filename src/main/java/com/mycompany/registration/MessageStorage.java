/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.registration;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.FileWriter;
import java.io.IOException;


public class MessageStorage {

    
    public JSONArray messages = new JSONArray();
    private String filename = "messages.json";

                public void addMessage(String sender, String messageID, String recipient,
                           String message, String messageHash) {

                JSONObject obj = new JSONObject();

                obj.put("Sender", sender == null ? "+UNKNOWN" : sender);
                obj.put("MessageID", messageID);
                obj.put("Recipient", recipient);
                obj.put("Message", message);
                obj.put("MessageHash", messageHash);
                obj.put("Status", "SENT");

                messages.put(obj);

                saveMessagesToJson(filename);
            }
                public String getLongestMessage() {

                    String longestMessage = "";

                    for (int i = 0; i < messages.length(); i++) {

                        JSONObject obj = messages.getJSONObject(i);

                        String currentMessage = obj.getString("Message");

                        if (currentMessage.length() > longestMessage.length()) {

                            longestMessage = currentMessage;
                        }
                    }

                    return longestMessage;
                }

                public String searchMessageByID(String id) {

                for (int i = 0; i < messages.length(); i++) {

                    JSONObject obj = messages.getJSONObject(i);

                    if (obj.getString("MessageID").equals(id)) {

                        return obj.getString("Message");
                    }
                }

                return "Message ID not found.";
            }
            public String deleteMessageByHash(String hash) {

                for (int i = 0; i < messages.length(); i++) {

                    JSONObject obj = messages.getJSONObject(i);

                    if (obj.getString("MessageHash").equals(hash)) {

                        messages.remove(i);
                        return "Message with hash " + hash + " deleted successfully.";
                    }
                }

                return "Message hash not found.";
            }

            public String printMessages() {

                StringBuilder allMessages = new StringBuilder();

                for (int i = 0; i < messages.length(); i++) {

                    JSONObject m = messages.getJSONObject(i);

                    allMessages.append("Message ID: ").append(m.getString("MessageID"))
                            .append("\nRecipient: ").append(m.getString("Recipient"))
                            .append("\nMessage: ").append(m.getString("Message"))
                            .append("\nHash: ").append(m.getString("MessageHash"))
                            .append("\nStatus: ").append(m.getString("Status"))
                            .append("\n\n");
                }

                return allMessages.toString();
            }
            
            public String displaySenderAndRecipient() {

            StringBuilder output = new StringBuilder();

            for (int i = 0; i < messages.length(); i++) {

                JSONObject obj = messages.getJSONObject(i);

                output.append("Sender: ")
                      .append(obj.optString("Sender", "Unknown"))
                      .append(" | Recipient: ")
                      .append(obj.getString("Recipient"))
                      .append("\n");
            }

            return output.toString();
        }

                    public String saveMessagesToJson(String filename) {

            try (FileWriter writer = new FileWriter(filename)) {

                writer.write(messages.toString(4));
                return "Messages successfully stored in JSON file.";

            } catch (IOException e) {
                return "Error saving messages.";
            }
        }
                        public String searchByRecipient(String recipient) {

                StringBuilder result = new StringBuilder();

                for (int i = 0; i < messages.length(); i++) {

                    JSONObject obj = messages.getJSONObject(i);

                    if (obj.getString("Recipient").equals(recipient)) {

                        result.append(obj.getString("Message"))
                              .append("\n");
                    }
                }

                return result.toString().trim();
            }

            public String generateReport() {

                StringBuilder report = new StringBuilder();

                for (int i = 0; i < messages.length(); i++) {

                    JSONObject obj = messages.getJSONObject(i);

                    report.append("Message Hash: ")
                          .append(obj.getString("MessageHash"))
                          .append("\nRecipient: ")
                          .append(obj.getString("Recipient"))
                          .append("\nMessage: ")
                          .append(obj.getString("Message"))
                          .append("\nStatus: ")
                          .append(obj.getString("Status"))
                          .append("\n\n");
                }

                return report.toString();
            }

        public int getTotalMessages() {
            return messages.length();
    }
}