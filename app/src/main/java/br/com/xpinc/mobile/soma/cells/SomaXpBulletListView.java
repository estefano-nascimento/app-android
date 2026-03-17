package br.com.xpinc.mobile.soma.cells;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.TextViewCompat;
import br.com.xpinc.login.tokenlegacy.storage.di.LocalStorageInjector;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.mobile.soma.base.statecomponent.StateComponent;
import br.com.xpinc.mobile.soma.cells.databinding.ViewSomaXpBulletBinding;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.dynatrace.android.callback.Callback;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import com.google.firebase.dynamiclinks.DynamicLink;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.utils.AttrExtensionKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated(message = "This component will be descontinued")
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0002LMB/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u000f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00102\b\u0010\b\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u000eJ\u000f\u0010\u0012\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0012\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u001d\u0010\u0017\u001a\u0004\u0018\u00010\u00108CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\u001e8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001fR\u0014\u0010\u0012\u001a\u00020\u00078\u0002X\u0083D¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010\u001a\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\"\u0010!R\u0016\u0010\u0014\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010!R\u0016\u0010\r\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b#\u0010!R\"\u0010$\u001a\u00020\u00078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010!\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010)\u001a\u00020\u00078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010!\u001a\u0004\b*\u0010&\"\u0004\b+\u0010(R:\u0010/\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010,2\u000e\u0010.\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010,8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u00105\u001a\u00020\u00078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b5\u0010!\u001a\u0004\b6\u0010&\"\u0004\b7\u0010(R0\u00109\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\f\u0018\u0001088\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u0014\u0010 \u001a\u00020\u00078\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010!R\u0016\u0010\"\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010!R\u0016\u0010#\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b?\u0010!R\"\u0010@\u001a\u00020\u00198\u0017@\u0017X\u0097\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010\u001b\"\u0004\bC\u0010DR*\u0010F\u001a\u00020E2\u0006\u0010.\u001a\u00020E8\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010K"}, d2 = {"Lbr/com/xpinc/mobile/soma/cells/SomaXpBulletListView;", "Landroid/widget/LinearLayout;", "Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "Messages_gKt", "()V", "", "Landroid/graphics/drawable/Drawable;", "Lbr/com/xpinc/mobile/soma/cells/SomaXpBulletListView$LinkVO;", "IsEnabledMessageCompanion", "(Ljava/lang/String;Landroid/graphics/drawable/Drawable;Lbr/com/xpinc/mobile/soma/cells/SomaXpBulletListView$LinkVO;)V", "FlutterError", "Landroid/graphics/drawable/LayerDrawable;", "()Landroid/graphics/drawable/LayerDrawable;", "ColorUtilsCompanion", "()Landroid/graphics/drawable/Drawable;", "Landroid/view/View;", "ColorUtils", "()Landroid/view/View;", "IsEnabledMessage", "Lkotlin/Lazy;", "", CoreConstants.Wrapper.Type.FLUTTER, "WakelockPlusApi", "I", "WakelockPlusApiCompanion", "ToggleMessage", "bulletDividerHeight", "getBulletDividerHeight", "()I", "setBulletDividerHeight", "(I)V", "bulletSkeletonDividerHeight", "getBulletSkeletonDividerHeight", "setBulletSkeletonDividerHeight", "", "Lbr/com/xpinc/mobile/soma/cells/SomaXpBulletListView$BulletVO;", "value", "bulletsItems", "Ljava/util/List;", "getBulletsItems", "()Ljava/util/List;", "setBulletsItems", "(Ljava/util/List;)V", "bulletSkeletonCount", "getBulletSkeletonCount", "setBulletSkeletonCount", "Lkotlin/Function1;", "onLinkItemClicked", "Lkotlin/jvm/functions/Function1;", "getOnLinkItemClicked", "()Lkotlin/jvm/functions/Function1;", "setOnLinkItemClicked", "(Lkotlin/jvm/functions/Function1;)V", "ToggleMessageCompanion", "currentView", "Landroid/view/View;", "getCurrentView", "setCurrentView", "(Landroid/view/View;)V", "Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent$State;", "currentState", "Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent$State;", "getCurrentState", "()Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent$State;", "setCurrentState", "(Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent$State;)V", "BulletVO", "LinkVO"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpBulletListView extends LinearLayout implements StateComponent {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private float IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private int FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final int WakelockPlusApi;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Lazy ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private int Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private int ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private int ColorUtils;
    private int bulletDividerHeight;
    private int bulletSkeletonCount;
    private int bulletSkeletonDividerHeight;
    private List<BulletVO> bulletsItems;
    private StateComponent.State currentState;
    private View currentView;
    private Function1<? super LinkVO, Unit> onLinkItemClicked;

    public static /* synthetic */ Object IsEnabledMessage(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~((~i3) | i2 | i);
        int i8 = ~((~i2) | i3);
        int i9 = ~i;
        int i10 = i8 | (~(i9 | i3));
        int i11 = ~(i9 | i2);
        int i12 = i3 + i2 + i4 + ((-1568348280) * i6) + (1617068012 * i5);
        int i13 = i12 * i12;
        int i14 = (((-430874860) * i3) - 739508224) + (1544986862 * i2) + (i7 * 987930861) + ((-987930861) * i10) + (987930861 * i11) + (557056000 * i4) + ((-1885339648) * i6) + (1743781888 * i5) + (858456064 * i13);
        int i15 = (i3 * (-973781596)) + 539565670 + (i2 * (-973779706)) + (i7 * 945) + (i10 * (-945)) + (i11 * 945) + (i4 * (-973780651)) + (i6 * 424585256) + (i5 * 537576796) + (i13 * 1078394880);
        return i14 + ((i15 * i15) * 192741376) != 1 ? ColorUtilsCompanion(objArr) : IsEnabledMessage(objArr);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpBulletListView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = Messages_gKt + 101;
            WakelockPlusApiCompanioncodec2 = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            attributeSet = null;
        }
        if ((i3 & 4) != 0) {
            int i7 = Messages_gKt + 53;
            WakelockPlusApiCompanioncodec2 = i7 % 128;
            int i8 = i7 % 2;
            i = 0;
        }
        if ((i3 & 8) != 0) {
            int i9 = Messages_gKt + 117;
            WakelockPlusApiCompanioncodec2 = i9 % 128;
            int i10 = i9 % 2;
            int i11 = 2 % 2;
            i2 = 0;
        }
        this(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaXpBulletListView(final Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtilsCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.soma.cells.SomaXpBulletListView$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Drawable drawableIsEnabledMessage;
                int i3 = 2 % 2;
                int i4 = ColorUtilsCompanion + 95;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    drawableIsEnabledMessage = SomaXpBulletListView.IsEnabledMessage(context, this);
                    int i5 = 10 / 0;
                } else {
                    drawableIsEnabledMessage = SomaXpBulletListView.IsEnabledMessage(context, this);
                }
                int i6 = ColorUtilsCompanion + 51;
                FlutterError = i6 % 128;
                if (i6 % 2 != 0) {
                    return drawableIsEnabledMessage;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        this.IsEnabledMessageCompanion = 3;
        int i3 = (int) this.IsEnabledMessage;
        this.bulletDividerHeight = i3;
        this.bulletSkeletonDividerHeight = i3;
        this.bulletsItems = new ArrayList();
        this.bulletSkeletonCount = 3;
        this.currentView = this;
        this.currentState = StateComponent.State.Skeleton.INSTANCE;
        context.setTheme(ExtentionsKt.ColorUtilsCompanion(context, R.attr.ColorUtilsCompanion).resourceId);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.MediaSessionCompatRegistrationCallbackHandler, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        this.IsEnabledMessage = AttrExtensionKt.IsEnabledMessageCompanion(typedArrayObtainStyledAttributes, R.styleable.MediaSessionCompatResultReceiverWrapper1);
        this.ColorUtils = AttrExtensionKt.ColorUtilsCompanion(typedArrayObtainStyledAttributes, R.styleable.ParcelableVolumeInfo);
        this.FlutterError = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.MediaSessionCompatResultReceiverWrapper);
        this.Messages_gKt = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.PlaybackStateCompat);
        this.WakelockPlusApiCompanion = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.PlaybackStateCompatApi21Impl);
        this.ToggleMessage = typedArrayObtainStyledAttributes.getResourceId(R.styleable.ParcelableVolumeInfo1, 0);
        this.bulletDividerHeight = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompatRegistrationCallback, this.IsEnabledMessage);
        this.bulletSkeletonDividerHeight = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompatToken, this.bulletDividerHeight);
        this.WakelockPlusApi = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompatQueueItem1, this.ColorUtils);
        this.bulletSkeletonCount = typedArrayObtainStyledAttributes.getInteger(R.styleable.MediaSessionCompatToken1, 3);
        typedArrayObtainStyledAttributes.recycle();
        FlutterError();
        Messages_gKt();
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        SomaXpBulletListView somaXpBulletListView = (SomaXpBulletListView) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 47;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return (Drawable) somaXpBulletListView.ColorUtilsCompanion.getValue();
        }
        int i3 = 27 / 0;
        return (Drawable) somaXpBulletListView.ColorUtilsCompanion.getValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002d, code lost:
    
        if (r3 != null) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x002f, code lost:
    
        androidx.core.graphics.drawable.DrawableCompat.ColorUtils(r3, r4.FlutterError);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:?, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0026, code lost:
    
        if (r3 != null) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final android.graphics.drawable.Drawable ColorUtilsCompanion(android.content.Context r3, br.com.xpinc.mobile.soma.cells.SomaXpBulletListView r4) {
        /*
            java.lang.String r0 = ""
            r1 = 2
            int r2 = r1 % r1
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            int r0 = br.com.xpinc.mobile.soma.cells.R.drawable.FlutterError
            android.graphics.drawable.Drawable r3 = androidx.core.content.ContextCompat.getDrawable(r3, r0)
            if (r3 == 0) goto L35
            int r0 = br.com.xpinc.mobile.soma.cells.SomaXpBulletListView.Messages_gKt
            int r0 = r0 + 87
            int r2 = r0 % 128
            br.com.xpinc.mobile.soma.cells.SomaXpBulletListView.WakelockPlusApiCompanioncodec2 = r2
            int r0 = r0 % r1
            if (r0 != 0) goto L29
            android.graphics.drawable.Drawable r3 = androidx.core.graphics.drawable.DrawableCompat.WakelockPlusApi(r3)
            r0 = 16
            int r0 = r0 / 0
            if (r3 == 0) goto L35
            goto L2f
        L29:
            android.graphics.drawable.Drawable r3 = androidx.core.graphics.drawable.DrawableCompat.WakelockPlusApi(r3)
            if (r3 == 0) goto L35
        L2f:
            int r4 = r4.FlutterError
            androidx.core.graphics.drawable.DrawableCompat.ColorUtils(r3, r4)
            goto L3f
        L35:
            int r3 = br.com.xpinc.mobile.soma.cells.SomaXpBulletListView.WakelockPlusApiCompanioncodec2
            int r3 = r3 + 59
            int r4 = r3 % 128
            br.com.xpinc.mobile.soma.cells.SomaXpBulletListView.Messages_gKt = r4
            int r3 = r3 % r1
            r3 = 0
        L3f:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.cells.SomaXpBulletListView.ColorUtilsCompanion(android.content.Context, br.com.xpinc.mobile.soma.cells.SomaXpBulletListView):android.graphics.drawable.Drawable");
    }

    public final void setBulletsItems(List<BulletVO> list) {
        int i = 2 % 2;
        this.bulletsItems = list;
        if (list != null) {
            int i2 = WakelockPlusApiCompanioncodec2 + 101;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            if (!r4.isEmpty()) {
                setCurrentState(StateComponent.State.Normal.INSTANCE);
                int i4 = WakelockPlusApiCompanioncodec2 + 19;
                Messages_gKt = i4 % 128;
                int i5 = i4 % 2;
            }
        }
        int i6 = WakelockPlusApiCompanioncodec2 + 99;
        Messages_gKt = i6 % 128;
        int i7 = i6 % 2;
    }

    @Override // br.com.xpinc.mobile.soma.base.statecomponent.StateComponent
    public final void setCurrentState(StateComponent.State state) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 85;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(state, "");
            this.currentState = state;
            Messages_gKt();
        } else {
            Intrinsics.checkNotNullParameter(state, "");
            this.currentState = state;
            Messages_gKt();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private void Messages_gKt() {
        Drawable drawable;
        int i = 2 % 2;
        int i2 = Messages_gKt + 49;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError();
            Intrinsics.areEqual(getCurrentState(), StateComponent.State.Skeleton.INSTANCE);
            throw null;
        }
        FlutterError();
        StateComponent.State currentState = getCurrentState();
        if (!(!Intrinsics.areEqual(currentState, StateComponent.State.Skeleton.INSTANCE))) {
            int i3 = Messages_gKt + 79;
            WakelockPlusApiCompanioncodec2 = i3 % 128;
            int i4 = i3 % 2;
            ColorUtils();
            return;
        }
        if (!Intrinsics.areEqual(currentState, StateComponent.State.Normal.INSTANCE)) {
            Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
            return;
        }
        int i5 = WakelockPlusApiCompanioncodec2 + 109;
        Messages_gKt = i5 % 128;
        if (i5 % 2 != 0) {
            removeAllViews();
            throw null;
        }
        removeAllViews();
        List<BulletVO> list = this.bulletsItems;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                int i6 = Messages_gKt + 35;
                WakelockPlusApiCompanioncodec2 = i6 % 128;
                if (i6 % 2 == 0) {
                    ((BulletVO) it.next()).getDrawableRes();
                    throw null;
                }
                BulletVO bulletVO = (BulletVO) it.next();
                if (bulletVO.getDrawableRes() != null) {
                    drawable = AppCompatResources.ColorUtilsCompanion(getContext(), bulletVO.getDrawableRes().intValue());
                    if (drawable == null) {
                        int i7 = Messages_gKt + 71;
                        WakelockPlusApiCompanioncodec2 = i7 % 128;
                        int i8 = i7 % 2;
                        drawable = (Drawable) IsEnabledMessage(new Object[]{this}, LocalStorageInjector.ColorUtilsCompanion(), -575121541, 575121542, LocalStorageInjector.ColorUtilsCompanion(), LocalStorageInjector.ColorUtilsCompanion(), LocalStorageInjector.ColorUtilsCompanion());
                        int i9 = WakelockPlusApiCompanioncodec2 + 83;
                        Messages_gKt = i9 % 128;
                        if (i9 % 2 != 0) {
                            int i10 = 4 / 5;
                        }
                    }
                } else {
                    drawable = bulletVO.getDrawable();
                    if (drawable == null) {
                        drawable = (Drawable) IsEnabledMessage(new Object[]{this}, LocalStorageInjector.ColorUtilsCompanion(), -575121541, 575121542, LocalStorageInjector.ColorUtilsCompanion(), LocalStorageInjector.ColorUtilsCompanion(), LocalStorageInjector.ColorUtilsCompanion());
                    }
                }
                IsEnabledMessage(new Object[]{this, bulletVO.getLabel(), drawable, bulletVO.getLink()}, LocalStorageInjector.ColorUtilsCompanion(), -939121773, 939121773, LocalStorageInjector.ColorUtilsCompanion(), LocalStorageInjector.ColorUtilsCompanion(), LocalStorageInjector.ColorUtilsCompanion());
            }
        }
    }

    private static final void IsEnabledMessage(SomaXpBulletListView somaXpBulletListView, LinkVO linkVO) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 43;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaXpBulletListView, "");
        Function1<? super LinkVO, Unit> function1 = somaXpBulletListView.onLinkItemClicked;
        if (function1 != null) {
            int i4 = WakelockPlusApiCompanioncodec2 + 55;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            function1.invoke(linkVO);
            if (i5 != 0) {
                int i6 = 70 / 0;
            }
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        final SomaXpBulletListView somaXpBulletListView = (SomaXpBulletListView) objArr[0];
        String str = (String) objArr[1];
        Drawable drawable = (Drawable) objArr[2];
        final LinkVO linkVO = (LinkVO) objArr[3];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 69;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ViewSomaXpBulletBinding viewSomaXpBulletBindingFlutterError = ViewSomaXpBulletBinding.FlutterError(LayoutInflater.from(somaXpBulletListView.getContext()), somaXpBulletListView);
        Intrinsics.checkNotNullExpressionValue(viewSomaXpBulletBindingFlutterError, "");
        viewSomaXpBulletBindingFlutterError.FlutterError.setImageDrawable(drawable);
        viewSomaXpBulletBindingFlutterError.IsEnabledMessage.setText(str);
        TextViewCompat.FlutterError(viewSomaXpBulletBindingFlutterError.IsEnabledMessage, somaXpBulletListView.ToggleMessage);
        ConstraintLayout constraintLayoutColorUtils = viewSomaXpBulletBindingFlutterError.ColorUtils();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutColorUtils, "");
        int i4 = somaXpBulletListView.WakelockPlusApi;
        constraintLayoutColorUtils.setPadding(i4, i4, i4, i4);
        viewSomaXpBulletBindingFlutterError.ColorUtils().setBackgroundColor(somaXpBulletListView.WakelockPlusApiCompanion);
        if (linkVO != null) {
            int i5 = WakelockPlusApiCompanioncodec2 + 67;
            Messages_gKt = i5 % 128;
            if (i5 % 2 == 0 ? (!StringsKt.isBlank(linkVO.getLabel())) : StringsKt.isBlank(linkVO.getLabel())) {
                LinkText linkText = viewSomaXpBulletBindingFlutterError.ColorUtilsCompanion;
                linkText.setText(linkVO.getLabel());
                linkText.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.mobile.soma.cells.SomaXpBulletListView$$ExternalSyntheticLambda1
                    private static int ColorUtils = 0;
                    private static int IsEnabledMessage = 1;

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i6 = 2 % 2;
                        int i7 = IsEnabledMessage + 109;
                        ColorUtils = i7 % 128;
                        int i8 = i7 % 2;
                        SomaXpBulletListView.FlutterError(this.ColorUtilsCompanion, linkVO, view);
                        int i9 = ColorUtils + 123;
                        IsEnabledMessage = i9 % 128;
                        int i10 = i9 % 2;
                    }
                });
                Intrinsics.checkNotNull(linkText);
                ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{linkText}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            }
        }
        somaXpBulletListView.addView(viewSomaXpBulletBindingFlutterError.ColorUtils());
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void FlutterError() {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.soma.cells.SomaXpBulletListView.WakelockPlusApiCompanioncodec2
            int r1 = r1 + 93
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.cells.SomaXpBulletListView.Messages_gKt = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L1f
            r1 = 0
            r3.setOrientation(r1)
            br.com.xpinc.mobile.soma.base.statecomponent.StateComponent$State r1 = r3.getCurrentState()
            br.com.xpinc.mobile.soma.base.statecomponent.StateComponent$State$Skeleton r2 = br.com.xpinc.mobile.soma.base.statecomponent.StateComponent.State.Skeleton.INSTANCE
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 == 0) goto L34
            goto L2f
        L1f:
            r1 = 1
            r3.setOrientation(r1)
            br.com.xpinc.mobile.soma.base.statecomponent.StateComponent$State r1 = r3.getCurrentState()
            br.com.xpinc.mobile.soma.base.statecomponent.StateComponent$State$Skeleton r2 = br.com.xpinc.mobile.soma.base.statecomponent.StateComponent.State.Skeleton.INSTANCE
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 == 0) goto L34
        L2f:
            android.graphics.drawable.Drawable r1 = r3.ColorUtilsCompanion()
            goto L3a
        L34:
            android.graphics.drawable.LayerDrawable r1 = r3.IsEnabledMessageCompanion()
            android.graphics.drawable.Drawable r1 = (android.graphics.drawable.Drawable) r1
        L3a:
            r3.setDividerDrawable(r1)
            r3.setShowDividers(r0)
            int r1 = br.com.xpinc.mobile.soma.cells.SomaXpBulletListView.Messages_gKt
            int r1 = r1 + 83
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.cells.SomaXpBulletListView.WakelockPlusApiCompanioncodec2 = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L4c
            return
        L4c:
            r0 = 0
            r0.hashCode()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.cells.SomaXpBulletListView.FlutterError():void");
    }

    private final LayerDrawable IsEnabledMessageCompanion() {
        int i = 2 % 2;
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        shapeDrawable.setIntrinsicHeight(this.bulletDividerHeight);
        shapeDrawable.getPaint().setColor(this.Messages_gKt);
        shapeDrawable.setAlpha(255);
        LayerDrawable layerDrawable = new LayerDrawable(new ShapeDrawable[]{shapeDrawable});
        int i2 = this.WakelockPlusApi;
        layerDrawable.setLayerInset(0, i2, 0, i2, 0);
        int i3 = WakelockPlusApiCompanioncodec2 + 49;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            return layerDrawable;
        }
        throw null;
    }

    private final Drawable ColorUtilsCompanion() {
        int i = 2 % 2;
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        shapeDrawable.setIntrinsicHeight(this.bulletSkeletonDividerHeight);
        shapeDrawable.setAlpha(0);
        ShapeDrawable shapeDrawable2 = shapeDrawable;
        int i2 = Messages_gKt + 35;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            return shapeDrawable2;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final View ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 69;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        removeAllViews();
        int i4 = this.bulletSkeletonCount;
        int i5 = WakelockPlusApiCompanioncodec2 + 79;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        for (int i7 = 0; i7 < i4; i7++) {
            addView(LayoutInflater.from(getContext()).inflate(R.layout.IsEnabledMessage, (ViewGroup) this, false));
        }
        SomaXpBulletListView somaXpBulletListView = this;
        int i8 = WakelockPlusApiCompanioncodec2 + 1;
        Messages_gKt = i8 % 128;
        if (i8 % 2 != 0) {
            int i9 = 78 / 0;
        }
        return somaXpBulletListView;
    }

    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000f\b\u0002\u0010\u0006\u001a\t\u0018\u00010\u0004¢\u0006\u0002\b\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u000f\b\u0002\u0010\n\u001a\t\u0018\u00010\t¢\u0006\u0002\b\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\t\u0018\u00010\u0004¢\u0006\u0002\b\u0005HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\t\u0018\u00010\t¢\u0006\u0002\b\u0005HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018JT\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000f\b\u0002\u0010\u0006\u001a\t\u0018\u00010\u0004¢\u0006\u0002\b\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\u000f\b\u0002\u0010\n\u001a\t\u0018\u00010\t¢\u0006\u0002\b\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\"\u0010\u001cJ\u0010\u0010#\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b#\u0010\u0010J\u001d\u0010(\u001a\u00020'2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u0007¢\u0006\u0004\b(\u0010)R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010*\u001a\u0004\b+\u0010\u0010R!\u0010\u0006\u001a\t\u0018\u00010\u0004¢\u0006\u0002\b\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010,\u001a\u0004\b-\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010.\u001a\u0004\b/\u0010\u0014R!\u0010\n\u001a\t\u0018\u00010\t¢\u0006\u0002\b\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00100\u001a\u0004\b1\u0010\u0016R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00102\u001a\u0004\b3\u0010\u0018"}, d2 = {"Lbr/com/xpinc/mobile/soma/cells/SomaXpBulletListView$BulletVO;", "Landroid/os/Parcelable;", "", "label", "Landroid/graphics/drawable/Drawable;", "Lkotlinx/android/parcel/RawValue;", "drawable", "", "drawableRes", "Landroid/widget/LinearLayout$LayoutParams;", "layoutParams", "Lbr/com/xpinc/mobile/soma/cells/SomaXpBulletListView$LinkVO;", DynamicLink.Builder.KEY_LINK, "<init>", "(Ljava/lang/String;Landroid/graphics/drawable/Drawable;Ljava/lang/Integer;Landroid/widget/LinearLayout$LayoutParams;Lbr/com/xpinc/mobile/soma/cells/SomaXpBulletListView$LinkVO;)V", "component1", "()Ljava/lang/String;", "component2", "()Landroid/graphics/drawable/Drawable;", "component3", "()Ljava/lang/Integer;", "component4", "()Landroid/widget/LinearLayout$LayoutParams;", "component5", "()Lbr/com/xpinc/mobile/soma/cells/SomaXpBulletListView$LinkVO;", "copy", "(Ljava/lang/String;Landroid/graphics/drawable/Drawable;Ljava/lang/Integer;Landroid/widget/LinearLayout$LayoutParams;Lbr/com/xpinc/mobile/soma/cells/SomaXpBulletListView$LinkVO;)Lbr/com/xpinc/mobile/soma/cells/SomaXpBulletListView$BulletVO;", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getLabel", "Landroid/graphics/drawable/Drawable;", "getDrawable", "Ljava/lang/Integer;", "getDrawableRes", "Landroid/widget/LinearLayout$LayoutParams;", "getLayoutParams", "Lbr/com/xpinc/mobile/soma/cells/SomaXpBulletListView$LinkVO;", "getLink"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class BulletVO implements Parcelable {
        public static final Parcelable.Creator<BulletVO> CREATOR = new Creator();
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;
        private final Drawable drawable;
        private final Integer drawableRes;
        private final String label;
        private final LinearLayout.LayoutParams layoutParams;
        private final LinkVO link;

        public BulletVO(String str, Drawable drawable, Integer num, LinearLayout.LayoutParams layoutParams, LinkVO linkVO) {
            Intrinsics.checkNotNullParameter(str, "");
            this.label = str;
            this.drawable = drawable;
            this.drawableRes = num;
            this.layoutParams = layoutParams;
            this.link = linkVO;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ BulletVO(String str, Drawable drawable, Integer num, LinearLayout.LayoutParams layoutParams, LinkVO linkVO, int i, DefaultConstructorMarker defaultConstructorMarker) {
            Integer num2;
            LinearLayout.LayoutParams layoutParams2;
            LinkVO linkVO2;
            Drawable drawable2 = (i & 2) != 0 ? null : drawable;
            if ((i & 4) != 0) {
                int i2 = ColorUtilsCompanion + 71;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                num2 = null;
            } else {
                num2 = num;
            }
            if ((i & 8) != 0) {
                int i4 = ColorUtilsCompanion + 101;
                int i5 = i4 % 128;
                ColorUtils = i5;
                if (i4 % 2 != 0) {
                    int i6 = 93 / 0;
                }
                int i7 = i5 + 97;
                ColorUtilsCompanion = i7 % 128;
                if (i7 % 2 == 0) {
                    int i8 = 5 % 4;
                } else {
                    int i9 = 2 % 2;
                }
                layoutParams2 = null;
            } else {
                layoutParams2 = layoutParams;
            }
            if ((i & 16) != 0) {
                int i10 = ColorUtils + 15;
                ColorUtilsCompanion = i10 % 128;
                int i11 = i10 % 2;
                int i12 = 2 % 2;
                linkVO2 = null;
            } else {
                linkVO2 = linkVO;
            }
            this(str, drawable2, num2, layoutParams2, linkVO2);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 29;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(dest, "");
            if (i3 != 0) {
                dest.writeString(this.label);
                dest.writeValue(this.drawable);
                throw null;
            }
            dest.writeString(this.label);
            dest.writeValue(this.drawable);
            Integer num = this.drawableRes;
            if (num == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeInt(num.intValue());
                int i4 = ColorUtilsCompanion + 51;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
            }
            dest.writeValue(this.layoutParams);
            LinkVO linkVO = this.link;
            if (linkVO != null) {
                dest.writeInt(1);
                linkVO.writeToParcel(dest, flags);
                return;
            }
            int i6 = ColorUtils + 51;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                dest.writeInt(1);
            } else {
                dest.writeInt(0);
            }
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.label;
            Drawable drawable = this.drawable;
            Integer num = this.drawableRes;
            LinearLayout.LayoutParams layoutParams = this.layoutParams;
            LinkVO linkVO = this.link;
            StringBuilder sb = new StringBuilder("BulletVO(label=");
            sb.append(str);
            sb.append(", drawable=");
            sb.append(drawable);
            sb.append(", drawableRes=");
            sb.append(num);
            sb.append(", layoutParams=");
            sb.append(layoutParams);
            sb.append(", link=");
            sb.append(linkVO);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 125;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 16 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int iHashCode;
            int i = 2 % 2;
            int iHashCode2 = this.label.hashCode();
            Drawable drawable = this.drawable;
            int iHashCode3 = 0;
            int iHashCode4 = drawable == null ? 0 : drawable.hashCode();
            Integer num = this.drawableRes;
            int iHashCode5 = num == null ? 0 : num.hashCode();
            LinearLayout.LayoutParams layoutParams = this.layoutParams;
            if (layoutParams == null) {
                int i2 = ColorUtilsCompanion + 7;
                ColorUtils = i2 % 128;
                iHashCode = i2 % 2 != 0 ? 1 : 0;
            } else {
                iHashCode = layoutParams.hashCode();
            }
            LinkVO linkVO = this.link;
            if (linkVO != null) {
                int i3 = ColorUtilsCompanion + 15;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                iHashCode3 = linkVO.hashCode();
                int i5 = ColorUtils + 11;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
            return (((((((iHashCode2 * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode) * 31) + iHashCode3;
        }

        public final LinkVO getLink() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 79;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            LinkVO linkVO = this.link;
            int i5 = i2 + 79;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return linkVO;
        }

        public final LinearLayout.LayoutParams getLayoutParams() {
            int i = 2 % 2;
            int i2 = ColorUtils + 19;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            LinearLayout.LayoutParams layoutParams = this.layoutParams;
            if (i3 == 0) {
                int i4 = 3 / 0;
            }
            return layoutParams;
        }

        public final String getLabel() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 117;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            String str = this.label;
            if (i3 != 0) {
                int i4 = 91 / 0;
            }
            return str;
        }

        public final Integer getDrawableRes() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 109;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                return this.drawableRes;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final Drawable getDrawable() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 109;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                return this.drawable;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof BulletVO)) {
                int i2 = ColorUtils + 79;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            BulletVO bulletVO = (BulletVO) other;
            if (!Intrinsics.areEqual(this.label, bulletVO.label)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.drawable, bulletVO.drawable)) {
                int i4 = ColorUtilsCompanion + 25;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(this.drawableRes, bulletVO.drawableRes)) {
                int i6 = ColorUtilsCompanion + 125;
                ColorUtils = i6 % 128;
                return i6 % 2 != 0;
            }
            if (Intrinsics.areEqual(this.layoutParams, bulletVO.layoutParams)) {
                return Intrinsics.areEqual(this.link, bulletVO.link);
            }
            int i7 = ColorUtilsCompanion + 103;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 35;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 1;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return 0;
            }
            throw null;
        }

        public final BulletVO copy(String label, Drawable drawable, Integer drawableRes, LinearLayout.LayoutParams layoutParams, LinkVO link) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(label, "");
            BulletVO bulletVO = new BulletVO(label, drawable, drawableRes, layoutParams, link);
            int i2 = ColorUtils + 99;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return bulletVO;
        }

        public final LinkVO component5() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 27;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            LinkVO linkVO = this.link;
            int i5 = i2 + 95;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return linkVO;
            }
            throw null;
        }

        /* JADX INFO: loaded from: classes8.dex */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<BulletVO> {
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ BulletVO[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 83;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                BulletVO[] bulletVOArrColorUtilsCompanion = ColorUtilsCompanion(i);
                int i5 = FlutterError + 83;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return bulletVOArrColorUtilsCompanion;
            }

            private static BulletVO[] ColorUtilsCompanion(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion;
                int i4 = i3 + 51;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                BulletVO[] bulletVOArr = new BulletVO[i];
                int i6 = i3 + 83;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                return bulletVOArr;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ BulletVO createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = FlutterError + 67;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                BulletVO bulletVOIsEnabledMessage = IsEnabledMessage(parcel);
                int i4 = IsEnabledMessageCompanion + 123;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return bulletVOIsEnabledMessage;
            }

            private static BulletVO IsEnabledMessage(Parcel parcel) {
                int i = 2 % 2;
                int i2 = FlutterError + 111;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                if (i3 == 0) {
                    parcel.readString();
                    parcel.readInt();
                    throw null;
                }
                BulletVO bulletVO = new BulletVO(parcel.readString(), (Drawable) parcel.readValue(BulletVO.class.getClassLoader()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), (LinearLayout.LayoutParams) parcel.readValue(BulletVO.class.getClassLoader()), parcel.readInt() == 0 ? null : LinkVO.CREATOR.createFromParcel(parcel));
                int i4 = IsEnabledMessageCompanion + 1;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    return bulletVO;
                }
                throw null;
            }
        }

        public final LinearLayout.LayoutParams component4() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 123;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            LinearLayout.LayoutParams layoutParams = this.layoutParams;
            int i5 = i3 + 85;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return layoutParams;
            }
            throw null;
        }

        public final Integer component3() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 55;
            ColorUtilsCompanion = i3 % 128;
            Object obj = null;
            if (i3 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            Integer num = this.drawableRes;
            int i4 = i2 + 101;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return num;
            }
            obj.hashCode();
            throw null;
        }

        public final Drawable component2() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 111;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            Drawable drawable = this.drawable;
            int i5 = i2 + 35;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return drawable;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 51;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            String str = this.label;
            int i5 = i3 + 71;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public static /* synthetic */ BulletVO copy$default(BulletVO bulletVO, String str, Drawable drawable, Integer num, LinearLayout.LayoutParams layoutParams, LinkVO linkVO, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                int i3 = ColorUtils + 45;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                str = bulletVO.label;
            }
            String str2 = str;
            if ((i & 2) != 0) {
                int i5 = ColorUtilsCompanion + 57;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                drawable = bulletVO.drawable;
            }
            Drawable drawable2 = drawable;
            if ((i & 4) != 0) {
                num = bulletVO.drawableRes;
            }
            Integer num2 = num;
            if ((i & 8) != 0) {
                int i7 = ColorUtils;
                int i8 = i7 + 45;
                ColorUtilsCompanion = i8 % 128;
                int i9 = i8 % 2;
                layoutParams = bulletVO.layoutParams;
                int i10 = i7 + 1;
                ColorUtilsCompanion = i10 % 128;
                int i11 = i10 % 2;
            }
            LinearLayout.LayoutParams layoutParams2 = layoutParams;
            if ((i & 16) != 0) {
                linkVO = bulletVO.link;
            }
            return bulletVO.copy(str2, drawable2, num2, layoutParams2, linkVO);
        }

        static {
            int i = FlutterError + 41;
            IsEnabledMessage = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B \u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000f\b\u0002\u0010\u0006\u001a\t\u0018\u00010\u0004¢\u0006\u0002\b\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\t\u0018\u00010\u0004¢\u0006\u0002\b\u0005HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000f\b\u0002\u0010\u0006\u001a\t\u0018\u00010\u0004¢\u0006\u0002\b\u0005HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0011J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nJ\u001d\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u000f¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\nR!\u0010\u0006\u001a\t\u0018\u00010\u0004¢\u0006\u0002\b\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b!\u0010\f"}, d2 = {"Lbr/com/xpinc/mobile/soma/cells/SomaXpBulletListView$LinkVO;", "Landroid/os/Parcelable;", "", "label", "", "Lkotlinx/android/parcel/RawValue;", "tag", "<init>", "(Ljava/lang/String;Ljava/lang/Object;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Object;", "copy", "(Ljava/lang/String;Ljava/lang/Object;)Lbr/com/xpinc/mobile/soma/cells/SomaXpBulletListView$LinkVO;", "", "describeContents", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getLabel", "Ljava/lang/Object;", "getTag"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class LinkVO implements Parcelable {
        public static final Parcelable.Creator<LinkVO> CREATOR = new Creator();
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion = 1;
        private final String label;
        private final Object tag;

        public LinkVO(String str, Object obj) {
            Intrinsics.checkNotNullParameter(str, "");
            this.label = str;
            this.tag = obj;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ LinkVO(String str, Object obj, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 2) != 0) {
                int i2 = IsEnabledMessageCompanion;
                int i3 = i2 + 55;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    throw null;
                }
                int i4 = i2 + 5;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                int i6 = 2 % 2;
                obj = null;
            }
            this(str, obj);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            int i = 2 % 2;
            int i2 = ColorUtils + 9;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(dest, "");
            dest.writeString(this.label);
            dest.writeValue(this.tag);
            int i4 = ColorUtils + 35;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.label;
            Object obj = this.tag;
            StringBuilder sb = new StringBuilder("LinkVO(label=");
            sb.append(str);
            sb.append(", tag=");
            sb.append(obj);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 59;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }

        public final int hashCode() {
            int iHashCode;
            int i = 2 % 2;
            int i2 = ColorUtils + 11;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode2 = this.label.hashCode();
            Object obj = this.tag;
            if (obj == null) {
                int i4 = IsEnabledMessageCompanion + 9;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                iHashCode = 0;
            } else {
                iHashCode = obj.hashCode();
            }
            return (iHashCode2 * 31) + iHashCode;
        }

        public final Object getTag() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 49;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            Object obj = this.tag;
            int i5 = i2 + 35;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return obj;
        }

        public final String getLabel() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 79;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.label;
            int i5 = i2 + 51;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
        
            if ((r6 instanceof br.com.xpinc.mobile.soma.cells.SomaXpBulletListView.LinkVO) != false) goto L12;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x001e, code lost:
        
            r6 = (br.com.xpinc.mobile.soma.cells.SomaXpBulletListView.LinkVO) r6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0028, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r5.label, r6.label) != false) goto L15;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x002a, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0033, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r5.tag, r6.tag) != false) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0035, code lost:
        
            r6 = br.com.xpinc.mobile.soma.cells.SomaXpBulletListView.LinkVO.IsEnabledMessageCompanion + 3;
            br.com.xpinc.mobile.soma.cells.SomaXpBulletListView.LinkVO.ColorUtils = r6 % 128;
            r6 = r6 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x003e, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x003f, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
        
            if (r5 == r6) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
        
            if (r5 == r6) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
        
            return true;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean equals(java.lang.Object r6) {
            /*
                r5 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.mobile.soma.cells.SomaXpBulletListView.LinkVO.IsEnabledMessageCompanion
                int r1 = r1 + 111
                int r2 = r1 % 128
                br.com.xpinc.mobile.soma.cells.SomaXpBulletListView.LinkVO.ColorUtils = r2
                int r1 = r1 % r0
                r2 = 1
                r3 = 0
                if (r1 == 0) goto L16
                r1 = 8
                int r1 = r1 / r3
                if (r5 != r6) goto L19
                goto L18
            L16:
                if (r5 != r6) goto L19
            L18:
                return r2
            L19:
                boolean r1 = r6 instanceof br.com.xpinc.mobile.soma.cells.SomaXpBulletListView.LinkVO
                if (r1 != 0) goto L1e
                return r3
            L1e:
                br.com.xpinc.mobile.soma.cells.SomaXpBulletListView$LinkVO r6 = (br.com.xpinc.mobile.soma.cells.SomaXpBulletListView.LinkVO) r6
                java.lang.String r1 = r5.label
                java.lang.String r4 = r6.label
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
                if (r1 != 0) goto L2b
                return r3
            L2b:
                java.lang.Object r1 = r5.tag
                java.lang.Object r6 = r6.tag
                boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
                if (r6 != 0) goto L3f
                int r6 = br.com.xpinc.mobile.soma.cells.SomaXpBulletListView.LinkVO.IsEnabledMessageCompanion
                int r6 = r6 + 3
                int r1 = r6 % 128
                br.com.xpinc.mobile.soma.cells.SomaXpBulletListView.LinkVO.ColorUtils = r1
                int r6 = r6 % r0
                return r3
            L3f:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.cells.SomaXpBulletListView.LinkVO.equals(java.lang.Object):boolean");
        }

        /* JADX INFO: loaded from: classes8.dex */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<LinkVO> {
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ LinkVO[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 29;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    return FlutterError(i);
                }
                FlutterError(i);
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            private static LinkVO[] FlutterError(int i) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 75;
                IsEnabledMessageCompanion = i3 % 128;
                LinkVO[] linkVOArr = new LinkVO[i];
                if (i3 % 2 == 0) {
                    return linkVOArr;
                }
                throw null;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ LinkVO createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 115;
                FlutterError = i2 % 128;
                if (i2 % 2 != 0) {
                    return IsEnabledMessage(parcel);
                }
                IsEnabledMessage(parcel);
                throw null;
            }

            private static LinkVO IsEnabledMessage(Parcel parcel) {
                int i = 2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                LinkVO linkVO = new LinkVO(parcel.readString(), parcel.readValue(LinkVO.class.getClassLoader()));
                int i2 = IsEnabledMessageCompanion + 41;
                FlutterError = i2 % 128;
                if (i2 % 2 != 0) {
                    return linkVO;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 37;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 11;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return 0;
        }

        public final LinkVO copy(String label, Object tag) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(label, "");
            LinkVO linkVO = new LinkVO(label, tag);
            int i2 = ColorUtils + 27;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return linkVO;
        }

        public final Object component2() {
            int i = 2 % 2;
            int i2 = ColorUtils + 67;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            if (i2 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Object obj2 = this.tag;
            int i4 = i3 + 1;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 97 / 0;
            }
            return obj2;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = ColorUtils + 83;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            String str = this.label;
            int i5 = i3 + 9;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public static /* synthetic */ LinkVO copy$default(LinkVO linkVO, String str, Object obj, int i, Object obj2) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion;
            int i4 = i3 + 85;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0 ? (i & 1) != 0 : (i & 1) != 0) {
                str = linkVO.label;
                int i5 = i3 + 31;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
            if ((i & 2) != 0) {
                obj = linkVO.tag;
            }
            return linkVO.copy(str, obj);
        }

        static {
            int i = IsEnabledMessage + 27;
            ColorUtilsCompanion = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
    }

    public final void setOnLinkItemClicked(Function1<? super LinkVO, Unit> function1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 29;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        this.onLinkItemClicked = function1;
        if (i4 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i3 + 115;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 35 / 0;
        }
    }

    public final void setCurrentView(View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 57;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        this.currentView = view;
        if (i3 != 0) {
            int i4 = 23 / 0;
        }
    }

    public final void setBulletSkeletonDividerHeight(int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanioncodec2 + 57;
        int i4 = i3 % 128;
        Messages_gKt = i4;
        int i5 = i3 % 2;
        this.bulletSkeletonDividerHeight = i;
        int i6 = i4 + 1;
        WakelockPlusApiCompanioncodec2 = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 37 / 0;
        }
    }

    public final void setBulletSkeletonCount(int i) {
        int i2 = 2 % 2;
        int i3 = Messages_gKt + 65;
        int i4 = i3 % 128;
        WakelockPlusApiCompanioncodec2 = i4;
        int i5 = i3 % 2;
        this.bulletSkeletonCount = i;
        int i6 = i4 + 125;
        Messages_gKt = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 0 / 0;
        }
    }

    public final void setBulletDividerHeight(int i) {
        int i2 = 2 % 2;
        int i3 = Messages_gKt + 93;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        this.bulletDividerHeight = i;
        if (i4 == 0) {
            int i5 = 86 / 0;
        }
    }

    public final Function1<LinkVO, Unit> getOnLinkItemClicked() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 67;
        int i3 = i2 % 128;
        WakelockPlusApiCompanioncodec2 = i3;
        int i4 = i2 % 2;
        Function1 function1 = this.onLinkItemClicked;
        int i5 = i3 + 83;
        Messages_gKt = i5 % 128;
        if (i5 % 2 == 0) {
            return function1;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final View getCurrentView() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2;
        int i3 = i2 + 11;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        View view = this.currentView;
        int i5 = i2 + 43;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return view;
    }

    public final StateComponent.State getCurrentState() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 41;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return this.currentState;
        }
        throw null;
    }

    public final List<BulletVO> getBulletsItems() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2;
        int i3 = i2 + 85;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        List<BulletVO> list = this.bulletsItems;
        int i5 = i2 + 27;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final int getBulletSkeletonDividerHeight() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2;
        int i3 = i2 + 125;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.bulletSkeletonDividerHeight;
        int i6 = i2 + 37;
        Messages_gKt = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getBulletSkeletonCount() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 107;
        int i3 = i2 % 128;
        WakelockPlusApiCompanioncodec2 = i3;
        int i4 = i2 % 2;
        int i5 = this.bulletSkeletonCount;
        int i6 = i3 + 13;
        Messages_gKt = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        throw null;
    }

    public final int getBulletDividerHeight() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 93;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        int i5 = this.bulletDividerHeight;
        int i6 = i3 + 7;
        WakelockPlusApiCompanioncodec2 = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    private static /* synthetic */ void ColorUtilsCompanion(SomaXpBulletListView somaXpBulletListView, LinkVO linkVO, View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 113;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                IsEnabledMessage(somaXpBulletListView, linkVO);
            } else {
                IsEnabledMessage(somaXpBulletListView, linkVO);
                Callback.onClick_exit();
                throw null;
            }
        } finally {
            Callback.onClick_exit();
        }
    }

    private final Drawable IsEnabledMessage() {
        return (Drawable) IsEnabledMessage(new Object[]{this}, LocalStorageInjector.ColorUtilsCompanion(), -575121541, 575121542, LocalStorageInjector.ColorUtilsCompanion(), LocalStorageInjector.ColorUtilsCompanion(), LocalStorageInjector.ColorUtilsCompanion());
    }

    private final void IsEnabledMessageCompanion(String p0, Drawable p1, LinkVO p2) {
        IsEnabledMessage(new Object[]{this, p0, p1, p2}, LocalStorageInjector.ColorUtilsCompanion(), -939121773, 939121773, LocalStorageInjector.ColorUtilsCompanion(), LocalStorageInjector.ColorUtilsCompanion(), LocalStorageInjector.ColorUtilsCompanion());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpBulletListView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpBulletListView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpBulletListView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    public static /* synthetic */ Drawable IsEnabledMessage(Context context, SomaXpBulletListView somaXpBulletListView) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 125;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Drawable drawableColorUtilsCompanion = ColorUtilsCompanion(context, somaXpBulletListView);
        if (i3 == 0) {
            int i4 = 54 / 0;
        }
        int i5 = Messages_gKt + 25;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        int i6 = i5 % 2;
        return drawableColorUtilsCompanion;
    }

    public static /* synthetic */ void FlutterError(SomaXpBulletListView somaXpBulletListView, LinkVO linkVO, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 73;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(somaXpBulletListView, linkVO, view);
        if (i3 != 0) {
            int i4 = 48 / 0;
        }
        int i5 = WakelockPlusApiCompanioncodec2 + 27;
        Messages_gKt = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }
}
