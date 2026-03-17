package br.com.topaz.heartbeat;

/* JADX INFO: loaded from: classes6.dex */
public class OCRFile {
    private final byte[] data;
    private final String fileName;
    private final String mimeType;

    public String getMimeType() {
        return this.mimeType;
    }

    public String getFileName() {
        return this.fileName;
    }

    public byte[] getData() {
        return this.data;
    }

    public OCRFile(String str, String str2, byte[] bArr) {
        this.fileName = str;
        this.mimeType = str2;
        this.data = bArr;
    }
}
