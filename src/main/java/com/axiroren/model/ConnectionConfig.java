package com.axiroren.model;

public class ConnectionConfig {
    
    private String mode;
    private String ipAddr;
    private String protocol;

    public ConnectionConfig(String mode, String ipAddr, String protocol){
        this.ipAddr = ipAddr;
        this.protocol = protocol;
        this.mode = mode;
    }

    public ConnectionConfig(){
        System.out.println("Initialized !");
    }

    public String getProtocol() {
        return protocol;
    }

    public String getIpAddr(){
        return ipAddr;
    }

    public String getMode() {
        return mode;
    }

    public void setIpAddr(String ipAddr) {
        this.ipAddr = ipAddr;
    }

    public void setMode(String mode) {
        this.mode = mode;
    }

}
