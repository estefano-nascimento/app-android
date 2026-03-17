package androidx.compose.ui.semantics;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048G¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Landroidx/compose/ui/semantics/SemanticsPropertiesAndroid;", "", "<init>", "()V", "Landroidx/compose/ui/semantics/SemanticsPropertyKey;", "", "IsEnabledMessage", "Landroidx/compose/ui/semantics/SemanticsPropertyKey;", "ColorUtilsCompanion", "()Landroidx/compose/ui/semantics/SemanticsPropertyKey;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SemanticsPropertiesAndroid {
    public static final SemanticsPropertiesAndroid INSTANCE = new SemanticsPropertiesAndroid();

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private static final SemanticsPropertyKey<Boolean> ColorUtilsCompanion = new SemanticsPropertyKey<>("TestTagsAsResourceId", false, new Function2<Boolean, Boolean, Boolean>() { // from class: androidx.compose.ui.semantics.SemanticsPropertiesAndroid$TestTagsAsResourceId$1
        public final Boolean ColorUtils(Boolean bool, boolean z) {
            return bool;
        }

        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Boolean invoke(Boolean bool, Boolean bool2) {
            return ColorUtils(bool, bool2.booleanValue());
        }
    });
    public static final int ColorUtils = 8;

    private SemanticsPropertiesAndroid() {
    }

    public static SemanticsPropertyKey<Boolean> ColorUtilsCompanion() {
        return ColorUtilsCompanion;
    }
}
