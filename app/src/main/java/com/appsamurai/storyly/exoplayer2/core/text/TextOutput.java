package com.appsamurai.storyly.exoplayer2.core.text;

import com.appsamurai.storyly.exoplayer2.common.text.Cue;
import com.appsamurai.storyly.exoplayer2.common.text.CueGroup;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface TextOutput {

    /* JADX INFO: renamed from: com.appsamurai.storyly.exoplayer2.core.text.TextOutput$-CC, reason: invalid class name */
    /* JADX INFO: loaded from: classes9.dex */
    public final /* synthetic */ class CC {
        @Deprecated
        public static void $default$onCues(TextOutput textOutput, List list) {
        }
    }

    void onCues(CueGroup cueGroup);

    @Deprecated
    void onCues(List<Cue> list);
}
