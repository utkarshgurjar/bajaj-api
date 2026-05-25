package com.example.bajajapi.model;

public class StatusResponse {
    private String status;
    private String uptime;
    private String javaVersion;
    private String springVersion;
    private double memoryUsagePct;
    private long totalMemoryBytes;

    public StatusResponse() {
    }

    public StatusResponse(String status, String uptime, String javaVersion, String springVersion, double memoryUsagePct, long totalMemoryBytes) {
        this.status = status;
        this.uptime = uptime;
        this.javaVersion = javaVersion;
        this.springVersion = springVersion;
        this.memoryUsagePct = memoryUsagePct;
        this.totalMemoryBytes = totalMemoryBytes;
    }

    // Getters and Setters
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getUptime() {
        return uptime;
    }

    public void setUptime(String uptime) {
        this.uptime = uptime;
    }

    public String getJavaVersion() {
        return javaVersion;
    }

    public void setJavaVersion(String javaVersion) {
        this.javaVersion = javaVersion;
    }

    public String getSpringVersion() {
        return springVersion;
    }

    public void setSpringVersion(String springVersion) {
        this.springVersion = springVersion;
    }

    public double getMemoryUsagePct() {
        return memoryUsagePct;
    }

    public void setMemoryUsagePct(double memoryUsagePct) {
        this.memoryUsagePct = memoryUsagePct;
    }

    public long getTotalMemoryBytes() {
        return totalMemoryBytes;
    }

    public void setTotalMemoryBytes(long totalMemoryBytes) {
        this.totalMemoryBytes = totalMemoryBytes;
    }
}
