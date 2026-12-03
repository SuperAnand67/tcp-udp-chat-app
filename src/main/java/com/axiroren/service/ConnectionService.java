package com.axiroren.service;

import com.axiroren.model.ConnectionConfig;
import com.axiroren.network.*;
import com.axiroren.service.*;

public class ConnectionService implements MessageListener {
    
    private ConnectionConfig config = new ConnectionConfig();

    private MessageListener listener;

    public ConnectionService(ConnectionConfig config){
        this.config = config;
    }

    public void setMessageListener(MessageListener listener){
        this.listener = listener;
    }

    private void notifyMessageReceived(String message) {
        if (listener != null) {
            listener.onMessageReceived(message);
        }
    }

    public void connect(){
        String mode = config.getMode();

        String protocol = config.getProtocol();

        String ip = config.getIpAddr();



    }

    public void sendMsg(String msg){

    }

    public String recieveMsg(){
        return "HI";
    }

    @Override
    public void onMessageReceived(String message) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'onMessageReceived'");
    }

}
