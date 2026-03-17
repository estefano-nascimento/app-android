package com.appsamurai.storyly.verticalfeed;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\f"}, d2 = {"Lcom/appsamurai/storyly/verticalfeed/VFPlayMode;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "Companion", "Default", "FeedGroup", "Feed"}, k = 1, mv = {1, 5, 1})
public enum VFPlayMode {
    Default("default"),
    FeedGroup("sg"),
    Feed("s");


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String value;

    VFPlayMode(String str) {
        this.value = str;
    }

    public final String getValue() {
        return this.value;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/appsamurai/storyly/verticalfeed/VFPlayMode$Companion;", "", "<init>", "()V", "", "s", "Lcom/appsamurai/storyly/verticalfeed/VFPlayMode;", "getFromValue", "(Ljava/lang/String;)Lcom/appsamurai/storyly/verticalfeed/VFPlayMode;"}, k = 1, mv = {1, 5, 1})
    public static final class Companion {
        private Companion() {
        }

        public final VFPlayMode getFromValue(String s) {
            VFPlayMode vFPlayMode;
            Intrinsics.checkNotNullParameter(s, "");
            VFPlayMode[] vFPlayModeArrValues = VFPlayMode.values();
            int length = vFPlayModeArrValues.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    vFPlayMode = null;
                    break;
                }
                vFPlayMode = vFPlayModeArrValues[i];
                if (Intrinsics.areEqual(vFPlayMode.getValue(), s)) {
                    break;
                }
                i++;
            }
            return vFPlayMode == null ? VFPlayMode.Default : vFPlayMode;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}
