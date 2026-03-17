package androidx.camera.core;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class UseCaseGroup {
    public final ViewPort ColorUtils;
    public final List<UseCase> IsEnabledMessageCompanion;

    public static final class Builder {
        public ViewPort ColorUtils;
        public final List<UseCase> ColorUtilsCompanion = new ArrayList();
    }

    public UseCaseGroup(ViewPort viewPort, List<UseCase> list) {
        this.ColorUtils = viewPort;
        this.IsEnabledMessageCompanion = list;
    }
}
