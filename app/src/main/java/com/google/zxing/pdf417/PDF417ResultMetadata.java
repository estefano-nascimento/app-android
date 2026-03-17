package com.google.zxing.pdf417;

/* JADX INFO: loaded from: classes10.dex */
public final class PDF417ResultMetadata {
    private String addressee;
    private String fileId;
    private String fileName;
    private boolean lastSegment;
    private int[] optionalData;
    private int segmentIndex;
    private String sender;
    private int segmentCount = -1;
    private long fileSize = -1;
    private long timestamp = -1;
    private int checksum = -1;

    public final void setTimestamp(long j) {
        this.timestamp = j;
    }

    public final void setSender(String str) {
        this.sender = str;
    }

    public final void setSegmentIndex(int i) {
        this.segmentIndex = i;
    }

    public final void setSegmentCount(int i) {
        this.segmentCount = i;
    }

    @Deprecated
    public final void setOptionalData(int[] iArr) {
        this.optionalData = iArr;
    }

    public final void setLastSegment(boolean z) {
        this.lastSegment = z;
    }

    public final void setFileSize(long j) {
        this.fileSize = j;
    }

    public final void setFileName(String str) {
        this.fileName = str;
    }

    public final void setFileId(String str) {
        this.fileId = str;
    }

    public final void setChecksum(int i) {
        this.checksum = i;
    }

    public final void setAddressee(String str) {
        this.addressee = str;
    }

    public final boolean isLastSegment() {
        return this.lastSegment;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final String getSender() {
        return this.sender;
    }

    public final int getSegmentIndex() {
        return this.segmentIndex;
    }

    public final int getSegmentCount() {
        return this.segmentCount;
    }

    @Deprecated
    public final int[] getOptionalData() {
        return this.optionalData;
    }

    public final long getFileSize() {
        return this.fileSize;
    }

    public final String getFileName() {
        return this.fileName;
    }

    public final String getFileId() {
        return this.fileId;
    }

    public final int getChecksum() {
        return this.checksum;
    }

    public final String getAddressee() {
        return this.addressee;
    }
}
