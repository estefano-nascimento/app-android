package com.pichillilorenzo.flutter_inappwebview_android.types;

import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLCredentialContract;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class URLCredential {
    private Long id;
    private String password;
    private Long protectionSpaceId;
    private String username;

    public String toString() {
        StringBuilder sb = new StringBuilder("URLCredential{username='");
        sb.append(this.username);
        sb.append("', password='");
        sb.append(this.password);
        sb.append("'}");
        return sb.toString();
    }

    public Map<String, Object> toMap() {
        HashMap map = new HashMap();
        map.put(URLCredentialContract.FeedEntry.COLUMN_NAME_USERNAME, this.username);
        map.put("password", this.password);
        map.put("certificates", null);
        map.put("persistence", null);
        return map;
    }

    public void setUsername(String str) {
        this.username = str;
    }

    public void setProtectionSpaceId(Long l) {
        this.protectionSpaceId = l;
    }

    public void setPassword(String str) {
        this.password = str;
    }

    public void setId(Long l) {
        this.id = l;
    }

    public int hashCode() {
        String str = this.username;
        int iHashCode = str != null ? str.hashCode() : 0;
        String str2 = this.password;
        return (iHashCode * 31) + (str2 != null ? str2.hashCode() : 0);
    }

    public String getUsername() {
        return this.username;
    }

    public Long getProtectionSpaceId() {
        return this.protectionSpaceId;
    }

    public String getPassword() {
        return this.password;
    }

    public Long getId() {
        return this.id;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        URLCredential uRLCredential = (URLCredential) obj;
        String str = this.username;
        if (str == null ? uRLCredential.username != null : !str.equals(uRLCredential.username)) {
            return false;
        }
        String str2 = this.password;
        String str3 = uRLCredential.password;
        return str2 != null ? str2.equals(str3) : str3 == null;
    }

    public URLCredential(String str, String str2) {
        this.username = str;
        this.password = str2;
    }

    public URLCredential(Long l, String str, String str2, Long l2) {
        this.id = l;
        this.username = str;
        this.password = str2;
        this.protectionSpaceId = l2;
    }
}
