package gestion_des_projet.soa.projetmembre.dto;

public class AuthResponse {
    private String token;
    private String type = "Bearer";
    private MembreDTO membre;

    public AuthResponse() {
    }

    public AuthResponse(String token, MembreDTO membre) {
        this.token = token;
        this.membre = membre;
    }

    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public MembreDTO getMembre() { return membre; }
    public void setMembre(MembreDTO membre) { this.membre = membre; }
}