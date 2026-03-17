package androidx.compose.material3.carousel;

import com.adobe.marketing.mobile.internal.CoreConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\u0010\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\rR\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0013"}, d2 = {"Landroidx/compose/material3/carousel/KeylineListScopeImpl;", "Landroidx/compose/material3/carousel/KeylineListScope;", "<init>", "()V", "", "p0", "", "p1", "", "ColorUtilsCompanion", "(FZ)V", "", "IsEnabledMessageCompanion", "I", "ColorUtils", CoreConstants.Wrapper.Type.FLUTTER, "FlutterError", "", "Landroidx/compose/material3/carousel/KeylineListScopeImpl$TmpKeyline;", "Ljava/util/List;", "IsEnabledMessage", "TmpKeyline"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class KeylineListScopeImpl implements KeylineListScope {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private float FlutterError;
    private int IsEnabledMessageCompanion = -1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private int ColorUtils = -1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final List<TmpKeyline> IsEnabledMessage = new ArrayList();

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0012\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013"}, d2 = {"Landroidx/compose/material3/carousel/KeylineListScopeImpl$TmpKeyline;", "", "", "p0", "", "p1", "<init>", "(FZ)V", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Z", "ColorUtilsCompanion", CoreConstants.Wrapper.Type.FLUTTER, "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final /* data */ class TmpKeyline {

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final float ColorUtils;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final boolean ColorUtilsCompanion;

        public TmpKeyline(float f, boolean z) {
            this.ColorUtils = f;
            this.ColorUtilsCompanion = z;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("TmpKeyline(ColorUtils=");
            sb.append(this.ColorUtils);
            sb.append(", ColorUtilsCompanion=");
            sb.append(this.ColorUtilsCompanion);
            sb.append(')');
            return sb.toString();
        }

        public final int hashCode() {
            return (Float.floatToIntBits(this.ColorUtils) * 31) + UByte$$ExternalSyntheticBackport0.m(this.ColorUtilsCompanion);
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof TmpKeyline)) {
                return false;
            }
            TmpKeyline tmpKeyline = (TmpKeyline) p0;
            return Float.compare(this.ColorUtils, tmpKeyline.ColorUtils) == 0 && this.ColorUtilsCompanion == tmpKeyline.ColorUtilsCompanion;
        }
    }

    @Override // androidx.compose.material3.carousel.KeylineListScope
    public final void ColorUtilsCompanion(float p0, boolean p1) {
        this.IsEnabledMessage.add(new TmpKeyline(p0, p1));
        if (p0 > this.FlutterError) {
            this.IsEnabledMessageCompanion = CollectionsKt.getLastIndex(this.IsEnabledMessage);
            this.FlutterError = p0;
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CarouselAlignment.values().length];
            try {
                iArr[CarouselAlignment.Start.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CarouselAlignment.Center.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CarouselAlignment.End.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }
}
