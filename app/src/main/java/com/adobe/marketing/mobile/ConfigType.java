package com.adobe.marketing.mobile;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\bp\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t"}, d2 = {"Lcom/adobe/marketing/mobile/ConfigType;", "", "AppID", "Bundled", "FileInAssets", "FileInPath", "Lcom/adobe/marketing/mobile/ConfigType$AppID;", "Lcom/adobe/marketing/mobile/ConfigType$Bundled;", "Lcom/adobe/marketing/mobile/ConfigType$FileInAssets;", "Lcom/adobe/marketing/mobile/ConfigType$FileInPath;"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface ConfigType {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/adobe/marketing/mobile/ConfigType$Bundled;", "Lcom/adobe/marketing/mobile/ConfigType;", "<init>", "()V"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Bundled implements ConfigType {
        public static final int $stable = 0;
        public static final Bundled INSTANCE = new Bundled();

        private Bundled() {
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007"}, d2 = {"Lcom/adobe/marketing/mobile/ConfigType$AppID;", "Lcom/adobe/marketing/mobile/ConfigType;", "", "appID", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/adobe/marketing/mobile/ConfigType$AppID;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getAppID"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class AppID implements ConfigType {
        public static final int $stable = 0;
        private final String appID;

        public AppID(String str) {
            Intrinsics.checkNotNullParameter(str, "");
            this.appID = str;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("AppID(appID=");
            sb.append(this.appID);
            sb.append(')');
            return sb.toString();
        }

        public final int hashCode() {
            return this.appID.hashCode();
        }

        public final String getAppID() {
            return this.appID;
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AppID) && Intrinsics.areEqual(this.appID, ((AppID) other).appID);
        }

        public final AppID copy(String appID) {
            Intrinsics.checkNotNullParameter(appID, "");
            return new AppID(appID);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAppID() {
            return this.appID;
        }

        public static /* synthetic */ AppID copy$default(AppID appID, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = appID.appID;
            }
            return appID.copy(str);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007"}, d2 = {"Lcom/adobe/marketing/mobile/ConfigType$FileInAssets;", "Lcom/adobe/marketing/mobile/ConfigType;", "", "filePath", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/adobe/marketing/mobile/ConfigType$FileInAssets;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getFilePath"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class FileInAssets implements ConfigType {
        public static final int $stable = 0;
        private final String filePath;

        public FileInAssets(String str) {
            Intrinsics.checkNotNullParameter(str, "");
            this.filePath = str;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("FileInAssets(filePath=");
            sb.append(this.filePath);
            sb.append(')');
            return sb.toString();
        }

        public final int hashCode() {
            return this.filePath.hashCode();
        }

        public final String getFilePath() {
            return this.filePath;
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FileInAssets) && Intrinsics.areEqual(this.filePath, ((FileInAssets) other).filePath);
        }

        public final FileInAssets copy(String filePath) {
            Intrinsics.checkNotNullParameter(filePath, "");
            return new FileInAssets(filePath);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getFilePath() {
            return this.filePath;
        }

        public static /* synthetic */ FileInAssets copy$default(FileInAssets fileInAssets, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = fileInAssets.filePath;
            }
            return fileInAssets.copy(str);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007"}, d2 = {"Lcom/adobe/marketing/mobile/ConfigType$FileInPath;", "Lcom/adobe/marketing/mobile/ConfigType;", "", "filePath", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/adobe/marketing/mobile/ConfigType$FileInPath;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getFilePath"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class FileInPath implements ConfigType {
        public static final int $stable = 0;
        private final String filePath;

        public FileInPath(String str) {
            Intrinsics.checkNotNullParameter(str, "");
            this.filePath = str;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("FileInPath(filePath=");
            sb.append(this.filePath);
            sb.append(')');
            return sb.toString();
        }

        public final int hashCode() {
            return this.filePath.hashCode();
        }

        public final String getFilePath() {
            return this.filePath;
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FileInPath) && Intrinsics.areEqual(this.filePath, ((FileInPath) other).filePath);
        }

        public final FileInPath copy(String filePath) {
            Intrinsics.checkNotNullParameter(filePath, "");
            return new FileInPath(filePath);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getFilePath() {
            return this.filePath;
        }

        public static /* synthetic */ FileInPath copy$default(FileInPath fileInPath, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = fileInPath.filePath;
            }
            return fileInPath.copy(str);
        }
    }
}
