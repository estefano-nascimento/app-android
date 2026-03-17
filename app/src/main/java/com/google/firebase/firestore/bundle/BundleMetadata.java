package com.google.firebase.firestore.bundle;

import com.google.firebase.firestore.model.SnapshotVersion;

/* JADX INFO: loaded from: classes10.dex */
public class BundleMetadata implements BundleElement {
    private final String bundleId;
    private final SnapshotVersion createTime;
    private final int schemaVersion;
    private final long totalBytes;
    private final int totalDocuments;

    public BundleMetadata(String str, int i, SnapshotVersion snapshotVersion, int i2, long j) {
        this.bundleId = str;
        this.schemaVersion = i;
        this.createTime = snapshotVersion;
        this.totalDocuments = i2;
        this.totalBytes = j;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BundleMetadata bundleMetadata = (BundleMetadata) obj;
        if (this.schemaVersion == bundleMetadata.schemaVersion && this.totalDocuments == bundleMetadata.totalDocuments && this.totalBytes == bundleMetadata.totalBytes && this.bundleId.equals(bundleMetadata.bundleId)) {
            return this.createTime.equals(bundleMetadata.createTime);
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = this.bundleId.hashCode();
        int i = this.schemaVersion;
        int i2 = this.totalDocuments;
        long j = this.totalBytes;
        return (((((((iHashCode * 31) + i) * 31) + i2) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.createTime.hashCode();
    }

    public int getTotalDocuments() {
        return this.totalDocuments;
    }

    public long getTotalBytes() {
        return this.totalBytes;
    }

    public int getSchemaVersion() {
        return this.schemaVersion;
    }

    public SnapshotVersion getCreateTime() {
        return this.createTime;
    }

    public String getBundleId() {
        return this.bundleId;
    }
}
