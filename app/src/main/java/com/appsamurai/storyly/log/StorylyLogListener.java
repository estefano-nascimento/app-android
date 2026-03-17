package com.appsamurai.storyly.log;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/appsamurai/storyly/log/StorylyLogListener;", "", "", "log", "", "onSTRLogReceived", "(Ljava/lang/String;)V"}, k = 1, mv = {1, 5, 1})
public interface StorylyLogListener {
    void onSTRLogReceived(String log);

    @Metadata(bv = {1, 0, 3}, d1 = {}, d2 = {}, k = 3, mv = {1, 5, 1})
    public static final class DefaultImpls {
        public static void onSTRLogReceived(StorylyLogListener storylyLogListener, String str) {
            Intrinsics.checkNotNullParameter(storylyLogListener, "");
            Intrinsics.checkNotNullParameter(str, "");
        }
    }
}
