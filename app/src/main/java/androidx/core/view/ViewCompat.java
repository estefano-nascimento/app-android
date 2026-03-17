package androidx.core.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContentInfo;
import android.view.Display;
import android.view.KeyEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.core.R;
import androidx.core.util.HalfKt$$ExternalSyntheticApiModelOutline0;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.WindowInsetsAnimationCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class ViewCompat {
    private static boolean ColorUtilsCompanion = false;
    private static Field IsEnabledMessageCompanion;
    private static WeakHashMap<View, ViewPropertyAnimatorCompat> WakelockPlusApi;
    private static final int[] FlutterError = {R.id.IsEnabledMessage, R.id.IsEnabledMessageCompanion, R.id.WakelockPlusApiCodec, R.id.ICustomTabsServiceDefault, R.id.ICustomTabsService_Parcel, R.id.IEngagementSignalsCallbackDefault, R.id.ICustomTabsServiceStubProxy, R.id.IEngagementSignalsCallback_Parcel, R.id.IPostMessageServiceDefault, R.id.IEngagementSignalsCallbackStubProxy, R.id.ColorUtils, R.id.ColorUtilsCompanion, R.id.ToggleMessage, R.id.WakelockPlusApiCompanion, R.id.ToggleMessageCompanion, R.id.WakelockPlusApi, R.id.Messages_gKt, R.id.ArtificialStackFrames, R.id.WakelockPlusApiCompanionExternalSyntheticLambda1, R.id.WakelockPlusApiCompanionExternalSyntheticLambda0, R.id.WakelockPlusApiCompanioncodec2, R.id.ICustomTabsCallbackDefault, R.id.CoroutineDebuggingKt, R.id._BOUNDARY, R.id.ICustomTabsCallback, R.id._CREATION, R.id.ICustomTabsService, R.id.ICustomTabsCallback_Parcel, R.id.ICustomTabsCallbackStubProxy, R.id.ICustomTabsCallbackStub, R.id.IEngagementSignalsCallback, R.id.ICustomTabsServiceStub};
    private static final OnReceiveContentViewBehavior IsEnabledMessage = new OnReceiveContentViewBehavior() { // from class: androidx.core.view.ViewCompat$$ExternalSyntheticLambda1
        @Override // androidx.core.view.OnReceiveContentViewBehavior
        public final ContentInfoCompat onReceiveContent(ContentInfoCompat contentInfoCompat) {
            return ViewCompat.FlutterError(contentInfoCompat);
        }
    };
    private static final AccessibilityPaneVisibilityManager ColorUtils = new AccessibilityPaneVisibilityManager();

    /* JADX INFO: loaded from: classes2.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface FocusDirection {
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface FocusRealDirection {
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface FocusRelativeDirection {
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface NestedScrollType {
    }

    /* JADX INFO: loaded from: classes2.dex */
    public interface OnUnhandledKeyEventListenerCompat {
        boolean FlutterError(View view, KeyEvent keyEvent);
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface ScrollAxis {
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface ScrollIndicators {
    }

    static /* synthetic */ ContentInfoCompat FlutterError(ContentInfoCompat contentInfoCompat) {
        return contentInfoCompat;
    }

    public static void IsEnabledMessage(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i, int i2) {
        if (Build.VERSION.SDK_INT >= 29) {
            Api29Impl.ColorUtils(view, context, iArr, attributeSet, typedArray, i, i2);
        }
    }

    @Deprecated
    public static boolean IsEnabledMessageCompanion(View view, int i) {
        return view.canScrollVertically(i);
    }

    @Deprecated
    public static int _CREATION(View view) {
        return view.getOverScrollMode();
    }

    @Deprecated
    public static void IsEnabledMessageCompanion(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        view.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoCompat.IPostMessageServiceStub());
    }

    public static void ColorUtils(View view, AccessibilityDelegateCompat accessibilityDelegateCompat) {
        if (accessibilityDelegateCompat == null && (IPostMessageService_Parcel(view) instanceof AccessibilityDelegateCompat.AccessibilityDelegateAdapter)) {
            accessibilityDelegateCompat = new AccessibilityDelegateCompat();
        }
        ITrustedWebActivityCallbackStubProxy(view);
        view.setAccessibilityDelegate(accessibilityDelegateCompat == null ? null : accessibilityDelegateCompat.getBridge());
    }

    public static int WakelockPlusApiCompanionExternalSyntheticLambda0(View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return Api26Impl.FlutterError(view);
        }
        return 0;
    }

    public static void ToggleMessage(View view, int i) {
        if (Build.VERSION.SDK_INT >= 26) {
            Api26Impl.ColorUtils(view, i);
        }
    }

    public static AccessibilityDelegateCompat FlutterError(View view) {
        View.AccessibilityDelegate accessibilityDelegateIPostMessageService_Parcel = IPostMessageService_Parcel(view);
        if (accessibilityDelegateIPostMessageService_Parcel == null) {
            return null;
        }
        if (accessibilityDelegateIPostMessageService_Parcel instanceof AccessibilityDelegateCompat.AccessibilityDelegateAdapter) {
            return ((AccessibilityDelegateCompat.AccessibilityDelegateAdapter) accessibilityDelegateIPostMessageService_Parcel).FlutterError;
        }
        return new AccessibilityDelegateCompat(accessibilityDelegateIPostMessageService_Parcel);
    }

    static void IsEnabledMessage(View view) {
        AccessibilityDelegateCompat accessibilityDelegateCompatFlutterError = FlutterError(view);
        if (accessibilityDelegateCompatFlutterError == null) {
            accessibilityDelegateCompatFlutterError = new AccessibilityDelegateCompat();
        }
        ColorUtils(view, accessibilityDelegateCompatFlutterError);
    }

    private static View.AccessibilityDelegate IPostMessageService_Parcel(View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return Api29Impl.IsEnabledMessage(view);
        }
        return IPostMessageServiceStub(view);
    }

    private static View.AccessibilityDelegate IPostMessageServiceStub(View view) {
        if (ColorUtilsCompanion) {
            return null;
        }
        if (IsEnabledMessageCompanion == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                IsEnabledMessageCompanion = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                ColorUtilsCompanion = true;
                return null;
            }
        }
        try {
            Object obj = IsEnabledMessageCompanion.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            ColorUtilsCompanion = true;
            return null;
        }
    }

    @Deprecated
    public static boolean IEngagementSignalsCallbackDefault(View view) {
        return view.hasTransientState();
    }

    @Deprecated
    public static void IsEnabledMessageCompanion(View view, boolean z) {
        view.setHasTransientState(z);
    }

    @Deprecated
    public static void IPostMessageServiceStubProxy(View view) {
        view.postInvalidateOnAnimation();
    }

    @Deprecated
    public static void ColorUtils(View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }

    @Deprecated
    public static void IsEnabledMessage(View view, Runnable runnable, long j) {
        view.postOnAnimationDelayed(runnable, j);
    }

    @Deprecated
    public static int ArtificialStackFrames(View view) {
        return view.getImportantForAccessibility();
    }

    @Deprecated
    public static void WakelockPlusApi(View view, int i) {
        view.setImportantForAccessibility(i);
    }

    @Deprecated
    public static boolean FlutterError(View view, int i, Bundle bundle) {
        return view.performAccessibilityAction(i, bundle);
    }

    public static int IsEnabledMessageCompanion(View view, CharSequence charSequence, AccessibilityViewCommand accessibilityViewCommand) {
        int iColorUtilsCompanion = ColorUtilsCompanion(view, charSequence);
        if (iColorUtilsCompanion != -1) {
            IsEnabledMessageCompanion(view, new AccessibilityNodeInfoCompat.AccessibilityActionCompat(iColorUtilsCompanion, charSequence, accessibilityViewCommand));
        }
        return iColorUtilsCompanion;
    }

    private static int ColorUtilsCompanion(View view, CharSequence charSequence) {
        List<AccessibilityNodeInfoCompat.AccessibilityActionCompat> listITrustedWebActivityService = ITrustedWebActivityService(view);
        for (int i = 0; i < listITrustedWebActivityService.size(); i++) {
            if (TextUtils.equals(charSequence, listITrustedWebActivityService.get(i).ColorUtils())) {
                return listITrustedWebActivityService.get(i).FlutterError();
            }
        }
        int i2 = -1;
        int i3 = 0;
        while (true) {
            int[] iArr = FlutterError;
            if (i3 >= iArr.length || i2 != -1) {
                break;
            }
            int i4 = iArr[i3];
            boolean z = true;
            for (int i5 = 0; i5 < listITrustedWebActivityService.size(); i5++) {
                z &= listITrustedWebActivityService.get(i5).FlutterError() != i4;
            }
            if (z) {
                i2 = i4;
            }
            i3++;
        }
        return i2;
    }

    public static void ColorUtilsCompanion(View view, AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat, CharSequence charSequence, AccessibilityViewCommand accessibilityViewCommand) {
        if (accessibilityViewCommand == null && charSequence == null) {
            ColorUtilsCompanion(view, accessibilityActionCompat.FlutterError());
        } else {
            IsEnabledMessageCompanion(view, accessibilityActionCompat.IsEnabledMessage(charSequence, accessibilityViewCommand));
        }
    }

    private static void IsEnabledMessageCompanion(View view, AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat) {
        IsEnabledMessage(view);
        ColorUtils(accessibilityActionCompat.FlutterError(), view);
        ITrustedWebActivityService(view).add(accessibilityActionCompat);
        IsEnabledMessage(view, 0);
    }

    public static void ColorUtilsCompanion(View view, int i) {
        ColorUtils(i, view);
        IsEnabledMessage(view, 0);
    }

    private static void ColorUtils(int i, View view) {
        List<AccessibilityNodeInfoCompat.AccessibilityActionCompat> listITrustedWebActivityService = ITrustedWebActivityService(view);
        for (int i2 = 0; i2 < listITrustedWebActivityService.size(); i2++) {
            if (listITrustedWebActivityService.get(i2).FlutterError() == i) {
                listITrustedWebActivityService.remove(i2);
                return;
            }
        }
    }

    private static List<AccessibilityNodeInfoCompat.AccessibilityActionCompat> ITrustedWebActivityService(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(R.id.ITrustedWebActivityService_Parcel);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(R.id.ITrustedWebActivityService_Parcel, arrayList2);
        return arrayList2;
    }

    public static void FlutterError(View view, CharSequence charSequence) {
        ColorUtilsCompanion().IsEnabledMessage(view, charSequence);
    }

    public static CharSequence ICustomTabsService(View view) {
        return ColorUtilsCompanion().ColorUtilsCompanion(view);
    }

    @Deprecated
    public static void IsEnabledMessageCompanion(View view, int i, Paint paint) {
        view.setLayerType(i, paint);
    }

    @Deprecated
    public static void IsEnabledMessage(View view, Paint paint) {
        view.setLayerPaint(paint);
    }

    @Deprecated
    public static int WakelockPlusApiCompanioncodec2(View view) {
        return view.getLayoutDirection();
    }

    @Deprecated
    public static ViewParent CoroutineDebuggingKt(View view) {
        return view.getParentForAccessibility();
    }

    @Deprecated
    public static void ToggleMessageCompanion(View view, int i) {
        view.setAccessibilityLiveRegion(i);
    }

    @Deprecated
    public static int _BOUNDARY(View view) {
        return view.getPaddingStart();
    }

    @Deprecated
    public static int ICustomTabsCallbackDefault(View view) {
        return view.getPaddingEnd();
    }

    @Deprecated
    public static void IsEnabledMessage(View view, int i, int i2, int i3, int i4) {
        view.setPaddingRelative(i, i2, i3, i4);
    }

    @Deprecated
    public static int WakelockPlusApiCompanionExternalSyntheticLambda1(View view) {
        return view.getMinimumWidth();
    }

    @Deprecated
    public static int WakelockPlusApiCodec(View view) {
        return view.getMinimumHeight();
    }

    @Deprecated
    public static ViewPropertyAnimatorCompat ColorUtilsCompanion(View view) {
        if (WakelockPlusApi == null) {
            WakelockPlusApi = new WeakHashMap<>();
        }
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompat = WakelockPlusApi.get(view);
        if (viewPropertyAnimatorCompat != null) {
            return viewPropertyAnimatorCompat;
        }
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompat2 = new ViewPropertyAnimatorCompat(view);
        WakelockPlusApi.put(view, viewPropertyAnimatorCompat2);
        return viewPropertyAnimatorCompat2;
    }

    public static void ColorUtils(View view, float f) {
        Api21Impl.ColorUtils(view, f);
    }

    public static float WakelockPlusApi(View view) {
        return Api21Impl.FlutterError(view);
    }

    public static void IsEnabledMessageCompanion(View view, float f) {
        Api21Impl.IsEnabledMessageCompanion(view, f);
    }

    public static float ICustomTabsCallbackStub(View view) {
        return Api21Impl.ColorUtils(view);
    }

    public static void FlutterError(View view, String str) {
        Api21Impl.ColorUtilsCompanion(view, str);
    }

    public static String ICustomTabsCallback_Parcel(View view) {
        return Api21Impl.IsEnabledMessageCompanion(view);
    }

    @Deprecated
    public static int ICustomTabsServiceDefault(View view) {
        return view.getWindowSystemUiVisibility();
    }

    public static void ITrustedWebActivityCallbackDefault(View view) {
        Api20Impl.ColorUtilsCompanion(view);
    }

    @Deprecated
    public static boolean ToggleMessageCompanion(View view) {
        return view.getFitsSystemWindows();
    }

    @Deprecated
    public static void FlutterError(View view, boolean z) {
        view.setFitsSystemWindows(z);
    }

    public static void ColorUtilsCompanion(View view, OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
        Api21Impl.ColorUtilsCompanion(view, onApplyWindowInsetsListener);
    }

    public static WindowInsetsCompat IsEnabledMessageCompanion(View view, WindowInsetsCompat windowInsetsCompat) {
        WindowInsets windowInsetsArtificialStackFrames = windowInsetsCompat.ArtificialStackFrames();
        if (windowInsetsArtificialStackFrames != null) {
            WindowInsets windowInsetsIsEnabledMessageCompanion = Api20Impl.IsEnabledMessageCompanion(view, windowInsetsArtificialStackFrames);
            if (!windowInsetsIsEnabledMessageCompanion.equals(windowInsetsArtificialStackFrames)) {
                return WindowInsetsCompat.ColorUtilsCompanion(windowInsetsIsEnabledMessageCompanion, view);
            }
        }
        return windowInsetsCompat;
    }

    public static WindowInsetsCompat ColorUtils(View view, WindowInsetsCompat windowInsetsCompat) {
        WindowInsets windowInsetsArtificialStackFrames = windowInsetsCompat.ArtificialStackFrames();
        if (windowInsetsArtificialStackFrames != null) {
            WindowInsets windowInsetsFlutterError = Api20Impl.FlutterError(view, windowInsetsArtificialStackFrames);
            if (!windowInsetsFlutterError.equals(windowInsetsArtificialStackFrames)) {
                return WindowInsetsCompat.ColorUtilsCompanion(windowInsetsFlutterError, view);
            }
        }
        return windowInsetsCompat;
    }

    public static WindowInsetsCompat ICustomTabsCallbackStubProxy(View view) {
        return Api23Impl.FlutterError(view);
    }

    public static WindowInsetsCompat FlutterError(View view, WindowInsetsCompat windowInsetsCompat, Rect rect) {
        return Api21Impl.FlutterError(view, windowInsetsCompat, rect);
    }

    public static void ColorUtilsCompanion(View view, WindowInsetsAnimationCompat.Callback callback) {
        WindowInsetsAnimationCompat.ColorUtils(view, callback);
    }

    public static String[] ICustomTabsCallback(View view) {
        if (Build.VERSION.SDK_INT >= 31) {
            return Api31Impl.ColorUtilsCompanion(view);
        }
        return (String[]) view.getTag(R.id.RemoteActionCompatParcelizer);
    }

    public static ContentInfoCompat ColorUtilsCompanion(View view, ContentInfoCompat contentInfoCompat) {
        if (Log.isLoggable("ViewCompat", 3)) {
            view.getId();
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return Api31Impl.FlutterError(view, contentInfoCompat);
        }
        OnReceiveContentListener onReceiveContentListener = (OnReceiveContentListener) view.getTag(R.id.INotificationSideChannelStubProxy);
        if (onReceiveContentListener != null) {
            ContentInfoCompat contentInfoCompatColorUtilsCompanion = onReceiveContentListener.ColorUtilsCompanion(view, contentInfoCompat);
            if (contentInfoCompatColorUtilsCompanion == null) {
                return null;
            }
            return ITrustedWebActivityCallbackStub(view).onReceiveContent(contentInfoCompatColorUtilsCompanion);
        }
        return ITrustedWebActivityCallbackStub(view).onReceiveContent(contentInfoCompat);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static OnReceiveContentViewBehavior ITrustedWebActivityCallbackStub(View view) {
        return view instanceof OnReceiveContentViewBehavior ? (OnReceiveContentViewBehavior) view : IsEnabledMessage;
    }

    /* JADX INFO: loaded from: classes2.dex */
    static final class Api31Impl {
        private Api31Impl() {
        }

        public static String[] ColorUtilsCompanion(View view) {
            return view.getReceiveContentMimeTypes();
        }

        public static ContentInfoCompat FlutterError(View view, ContentInfoCompat contentInfoCompat) {
            ContentInfo contentInfoJX_ = contentInfoCompat.jX_();
            ContentInfo contentInfoPerformReceiveContent = view.performReceiveContent(contentInfoJX_);
            if (contentInfoPerformReceiveContent == null) {
                return null;
            }
            return contentInfoPerformReceiveContent == contentInfoJX_ ? contentInfoCompat : ContentInfoCompat.jW_(contentInfoPerformReceiveContent);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static final class OnReceiveContentListenerAdapter implements android.view.OnReceiveContentListener {
        private final OnReceiveContentListener ColorUtilsCompanion;

        public final ContentInfo onReceiveContent(View view, ContentInfo contentInfo) {
            ContentInfoCompat contentInfoCompatJW_ = ContentInfoCompat.jW_(contentInfo);
            ContentInfoCompat contentInfoCompatColorUtilsCompanion = this.ColorUtilsCompanion.ColorUtilsCompanion(view, contentInfoCompatJW_);
            if (contentInfoCompatColorUtilsCompanion == null) {
                return null;
            }
            return contentInfoCompatColorUtilsCompanion == contentInfoCompatJW_ ? contentInfo : contentInfoCompatColorUtilsCompanion.jX_();
        }
    }

    @Deprecated
    public static boolean ICustomTabsServiceStubProxy(View view) {
        return view.hasOverlappingRendering();
    }

    @Deprecated
    public static boolean IPostMessageServiceDefault(View view) {
        return view.isPaddingRelative();
    }

    @Deprecated
    public static void ColorUtilsCompanion(View view, Drawable drawable) {
        view.setBackground(drawable);
    }

    public static ColorStateList ColorUtils(View view) {
        return Api21Impl.ColorUtilsCompanion(view);
    }

    public static void FlutterError(View view, ColorStateList colorStateList) {
        Api21Impl.IsEnabledMessageCompanion(view, colorStateList);
    }

    public static PorterDuff.Mode ToggleMessage(View view) {
        return Api21Impl.IsEnabledMessage(view);
    }

    public static void ColorUtilsCompanion(View view, PorterDuff.Mode mode) {
        Api21Impl.FlutterError(view, mode);
    }

    public static boolean IPostMessageService(View view) {
        return Api21Impl.ToggleMessageCompanion(view);
    }

    public static void ITrustedWebActivityCallback(View view) {
        Api21Impl.ToggleMessage(view);
    }

    @Deprecated
    public static boolean IEngagementSignalsCallback_Parcel(View view) {
        return view.isLaidOut();
    }

    public static float ICustomTabsService_Parcel(View view) {
        return Api21Impl.WakelockPlusApi(view);
    }

    public static void FlutterError(View view, float f) {
        Api21Impl.FlutterError(view, f);
    }

    public static void FlutterError(View view, int i) {
        view.offsetTopAndBottom(i);
    }

    public static void ColorUtils(View view, int i) {
        view.offsetLeftAndRight(i);
    }

    @Deprecated
    public static void IsEnabledMessage(View view, Rect rect) {
        view.setClipBounds(rect);
    }

    @Deprecated
    public static Rect WakelockPlusApiCompanion(View view) {
        return view.getClipBounds();
    }

    @Deprecated
    public static boolean IEngagementSignalsCallbackStubProxy(View view) {
        return view.isAttachedToWindow();
    }

    @Deprecated
    public static boolean ICustomTabsServiceStub(View view) {
        return view.hasOnClickListeners();
    }

    public static void ColorUtils(View view, int i, int i2) {
        Api23Impl.ColorUtils(view, i, i2);
    }

    public static void FlutterError(View view, PointerIconCompat pointerIconCompat) {
        if (Build.VERSION.SDK_INT >= 24) {
            Api24Impl.kj_(view, HalfKt$$ExternalSyntheticApiModelOutline0.jn_(pointerIconCompat != null ? pointerIconCompat.IsEnabledMessageCompanion() : null));
        }
    }

    @Deprecated
    public static Display Messages_gKt(View view) {
        return view.getDisplay();
    }

    @Deprecated
    public static int ColorUtils() {
        return View.generateViewId();
    }

    @Deprecated
    protected ViewCompat() {
    }

    static boolean FlutterError(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return UnhandledKeyEventManager.IsEnabledMessage(view).FlutterError(keyEvent);
    }

    static boolean IsEnabledMessageCompanion(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return UnhandledKeyEventManager.IsEnabledMessage(view).IsEnabledMessage(view, keyEvent);
    }

    public static void ColorUtils(View view, boolean z) {
        IsEnabledMessage().IsEnabledMessage(view, Boolean.valueOf(z));
    }

    public static boolean IEngagementSignalsCallbackStub(View view) {
        Boolean boolColorUtilsCompanion = IsEnabledMessage().ColorUtilsCompanion(view);
        return boolColorUtilsCompanion != null && boolColorUtilsCompanion.booleanValue();
    }

    private static AccessibilityViewProperty<Boolean> IsEnabledMessage() {
        return new AccessibilityViewProperty<Boolean>(R.id.INotificationSideChannel_Parcel, Boolean.class, 28) { // from class: androidx.core.view.ViewCompat.1
            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // androidx.core.view.ViewCompat.AccessibilityViewProperty
            /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
            public Boolean IsEnabledMessageCompanion(View view) {
                return Boolean.valueOf(Api28Impl.ColorUtils(view));
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // androidx.core.view.ViewCompat.AccessibilityViewProperty
            /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
            public void IsEnabledMessageCompanion(View view, Boolean bool) {
                Api28Impl.IsEnabledMessageCompanion(view, bool.booleanValue());
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // androidx.core.view.ViewCompat.AccessibilityViewProperty
            /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
            public boolean FlutterError(Boolean bool, Boolean bool2) {
                return !FlutterError(bool, bool2);
            }
        };
    }

    public static void IsEnabledMessageCompanion(View view, CharSequence charSequence) {
        FlutterError().IsEnabledMessage(view, charSequence);
        if (charSequence != null) {
            ColorUtils.ColorUtilsCompanion(view);
        } else {
            ColorUtils.FlutterError(view);
        }
    }

    public static CharSequence IsEnabledMessageCompanion(View view) {
        return FlutterError().ColorUtilsCompanion(view);
    }

    private static AccessibilityViewProperty<CharSequence> FlutterError() {
        return new AccessibilityViewProperty<CharSequence>(R.id.INotificationSideChannelStub, CharSequence.class, 8, 28) { // from class: androidx.core.view.ViewCompat.2
            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // androidx.core.view.ViewCompat.AccessibilityViewProperty
            /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
            public CharSequence IsEnabledMessageCompanion(View view) {
                return Api28Impl.FlutterError(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // androidx.core.view.ViewCompat.AccessibilityViewProperty
            /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
            public void IsEnabledMessageCompanion(View view, CharSequence charSequence) {
                Api28Impl.ColorUtils(view, charSequence);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // androidx.core.view.ViewCompat.AccessibilityViewProperty
            /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
            public boolean FlutterError(CharSequence charSequence, CharSequence charSequence2) {
                return !TextUtils.equals(charSequence, charSequence2);
            }
        };
    }

    private static AccessibilityViewProperty<CharSequence> ColorUtilsCompanion() {
        return new AccessibilityViewProperty<CharSequence>(R.id.IconCompatParcelizer, CharSequence.class, 64, 30) { // from class: androidx.core.view.ViewCompat.3
            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // androidx.core.view.ViewCompat.AccessibilityViewProperty
            /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
            public CharSequence IsEnabledMessageCompanion(View view) {
                return Api30Impl.ColorUtilsCompanion(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // androidx.core.view.ViewCompat.AccessibilityViewProperty
            /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
            public void IsEnabledMessageCompanion(View view, CharSequence charSequence) {
                Api30Impl.FlutterError(view, charSequence);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // androidx.core.view.ViewCompat.AccessibilityViewProperty
            /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
            public boolean FlutterError(CharSequence charSequence, CharSequence charSequence2) {
                return !TextUtils.equals(charSequence, charSequence2);
            }
        };
    }

    public static boolean IEngagementSignalsCallback(View view) {
        Boolean boolColorUtilsCompanion = IsEnabledMessageCompanion().ColorUtilsCompanion(view);
        return boolColorUtilsCompanion != null && boolColorUtilsCompanion.booleanValue();
    }

    public static void ColorUtilsCompanion(View view, boolean z) {
        IsEnabledMessageCompanion().IsEnabledMessage(view, Boolean.valueOf(z));
    }

    private static AccessibilityViewProperty<Boolean> IsEnabledMessageCompanion() {
        return new AccessibilityViewProperty<Boolean>(R.id.ITrustedWebActivityServiceStub, Boolean.class, 28) { // from class: androidx.core.view.ViewCompat.4
            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // androidx.core.view.ViewCompat.AccessibilityViewProperty
            /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
            public Boolean IsEnabledMessageCompanion(View view) {
                return Boolean.valueOf(Api28Impl.IsEnabledMessageCompanion(view));
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // androidx.core.view.ViewCompat.AccessibilityViewProperty
            /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
            public void IsEnabledMessageCompanion(View view, Boolean bool) {
                Api28Impl.IsEnabledMessage(view, bool.booleanValue());
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // androidx.core.view.ViewCompat.AccessibilityViewProperty
            /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
            public boolean FlutterError(Boolean bool, Boolean bool2) {
                return !FlutterError(bool, bool2);
            }
        };
    }

    /* JADX INFO: loaded from: classes2.dex */
    static abstract class AccessibilityViewProperty<T> {
        private final Class<T> ColorUtils;
        private final int FlutterError;
        private final int IsEnabledMessage;
        private final int IsEnabledMessageCompanion;

        abstract T IsEnabledMessageCompanion(View view);

        abstract void IsEnabledMessageCompanion(View view, T t);

        AccessibilityViewProperty(int i, Class<T> cls, int i2) {
            this(i, cls, 0, i2);
        }

        AccessibilityViewProperty(int i, Class<T> cls, int i2, int i3) {
            this.FlutterError = i;
            this.ColorUtils = cls;
            this.IsEnabledMessageCompanion = i2;
            this.IsEnabledMessage = i3;
        }

        void IsEnabledMessage(View view, T t) {
            if (IsEnabledMessageCompanion()) {
                IsEnabledMessageCompanion(view, t);
            } else if (FlutterError(ColorUtilsCompanion(view), t)) {
                ViewCompat.IsEnabledMessage(view);
                view.setTag(this.FlutterError, t);
                ViewCompat.IsEnabledMessage(view, this.IsEnabledMessageCompanion);
            }
        }

        T ColorUtilsCompanion(View view) {
            if (IsEnabledMessageCompanion()) {
                return IsEnabledMessageCompanion(view);
            }
            T t = (T) view.getTag(this.FlutterError);
            if (this.ColorUtils.isInstance(t)) {
                return t;
            }
            return null;
        }

        boolean FlutterError(T t, T t2) {
            return !t2.equals(t);
        }

        boolean FlutterError(Boolean bool, Boolean bool2) {
            return (bool != null && bool.booleanValue()) == (bool2 != null && bool2.booleanValue());
        }

        private boolean IsEnabledMessageCompanion() {
            return Build.VERSION.SDK_INT >= this.IsEnabledMessage;
        }
    }

    static void IsEnabledMessage(View view, int i) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z = IsEnabledMessageCompanion(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(z ? 32 : 2048);
                accessibilityEventObtain.setContentChangeTypes(i);
                if (z) {
                    accessibilityEventObtain.getText().add(IsEnabledMessageCompanion(view));
                    ITrustedWebActivityCallbackStubProxy(view);
                }
                view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
                return;
            }
            if (i == 32) {
                AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain();
                view.onInitializeAccessibilityEvent(accessibilityEventObtain2);
                accessibilityEventObtain2.setEventType(32);
                accessibilityEventObtain2.setContentChangeTypes(i);
                accessibilityEventObtain2.setSource(view);
                view.onPopulateAccessibilityEvent(accessibilityEventObtain2);
                accessibilityEventObtain2.getText().add(IsEnabledMessageCompanion(view));
                accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain2);
                return;
            }
            if (view.getParent() != null) {
                try {
                    view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i);
                } catch (AbstractMethodError unused) {
                    view.getParent();
                }
            }
        }
    }

    private static void ITrustedWebActivityCallbackStubProxy(View view) {
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class AccessibilityPaneVisibilityManager implements ViewTreeObserver.OnGlobalLayoutListener, View.OnAttachStateChangeListener {
        private final WeakHashMap<View, Boolean> ColorUtilsCompanion = new WeakHashMap<>();

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }

        AccessibilityPaneVisibilityManager() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (Build.VERSION.SDK_INT < 28) {
                Iterator<Map.Entry<View, Boolean>> it = this.ColorUtilsCompanion.entrySet().iterator();
                while (it.hasNext()) {
                    ColorUtilsCompanion(it.next());
                }
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            IsEnabledMessage(view);
        }

        void ColorUtilsCompanion(View view) {
            this.ColorUtilsCompanion.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(this);
            if (view.isAttachedToWindow()) {
                IsEnabledMessage(view);
            }
        }

        void FlutterError(View view) {
            this.ColorUtilsCompanion.remove(view);
            view.removeOnAttachStateChangeListener(this);
            ColorUtils(view);
        }

        private void ColorUtilsCompanion(Map.Entry<View, Boolean> entry) {
            View key = entry.getKey();
            boolean zBooleanValue = entry.getValue().booleanValue();
            boolean z = key.isShown() && key.getWindowVisibility() == 0;
            if (zBooleanValue != z) {
                ViewCompat.IsEnabledMessage(key, z ? 16 : 32);
                entry.setValue(Boolean.valueOf(z));
            }
        }

        private void IsEnabledMessage(View view) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(this);
        }

        private void ColorUtils(View view) {
            view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class UnhandledKeyEventManager {
        private static final ArrayList<WeakReference<View>> IsEnabledMessageCompanion = new ArrayList<>();
        private WeakHashMap<View, Boolean> IsEnabledMessage = null;
        private SparseArray<WeakReference<View>> ColorUtils = null;
        private WeakReference<KeyEvent> FlutterError = null;

        UnhandledKeyEventManager() {
        }

        private SparseArray<WeakReference<View>> IsEnabledMessageCompanion() {
            if (this.ColorUtils == null) {
                this.ColorUtils = new SparseArray<>();
            }
            return this.ColorUtils;
        }

        static UnhandledKeyEventManager IsEnabledMessage(View view) {
            UnhandledKeyEventManager unhandledKeyEventManager = (UnhandledKeyEventManager) view.getTag(R.id.AudioAttributesCompatParcelizer);
            if (unhandledKeyEventManager != null) {
                return unhandledKeyEventManager;
            }
            UnhandledKeyEventManager unhandledKeyEventManager2 = new UnhandledKeyEventManager();
            view.setTag(R.id.AudioAttributesCompatParcelizer, unhandledKeyEventManager2);
            return unhandledKeyEventManager2;
        }

        boolean IsEnabledMessage(View view, KeyEvent keyEvent) {
            if (keyEvent.getAction() == 0) {
                FlutterError();
            }
            View viewIsEnabledMessageCompanion = IsEnabledMessageCompanion(view, keyEvent);
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (viewIsEnabledMessageCompanion != null && !KeyEvent.isModifierKey(keyCode)) {
                    IsEnabledMessageCompanion().put(keyCode, new WeakReference<>(viewIsEnabledMessageCompanion));
                }
            }
            return viewIsEnabledMessageCompanion != null;
        }

        private View IsEnabledMessageCompanion(View view, KeyEvent keyEvent) {
            WeakHashMap<View, Boolean> weakHashMap = this.IsEnabledMessage;
            if (weakHashMap == null || !weakHashMap.containsKey(view)) {
                return null;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                    View viewIsEnabledMessageCompanion = IsEnabledMessageCompanion(viewGroup.getChildAt(childCount), keyEvent);
                    if (viewIsEnabledMessageCompanion != null) {
                        return viewIsEnabledMessageCompanion;
                    }
                }
            }
            if (ColorUtils(view, keyEvent)) {
                return view;
            }
            return null;
        }

        boolean FlutterError(KeyEvent keyEvent) {
            WeakReference<View> weakReferenceValueAt;
            int iIndexOfKey;
            WeakReference<KeyEvent> weakReference = this.FlutterError;
            if (weakReference != null && weakReference.get() == keyEvent) {
                return false;
            }
            this.FlutterError = new WeakReference<>(keyEvent);
            SparseArray<WeakReference<View>> sparseArrayIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            if (keyEvent.getAction() != 1 || (iIndexOfKey = sparseArrayIsEnabledMessageCompanion.indexOfKey(keyEvent.getKeyCode())) < 0) {
                weakReferenceValueAt = null;
            } else {
                weakReferenceValueAt = sparseArrayIsEnabledMessageCompanion.valueAt(iIndexOfKey);
                sparseArrayIsEnabledMessageCompanion.removeAt(iIndexOfKey);
            }
            if (weakReferenceValueAt == null) {
                weakReferenceValueAt = sparseArrayIsEnabledMessageCompanion.get(keyEvent.getKeyCode());
            }
            if (weakReferenceValueAt == null) {
                return false;
            }
            View view = weakReferenceValueAt.get();
            if (view != null && view.isAttachedToWindow()) {
                ColorUtils(view, keyEvent);
            }
            return true;
        }

        private boolean ColorUtils(View view, KeyEvent keyEvent) {
            ArrayList arrayList = (ArrayList) view.getTag(R.id.write);
            if (arrayList == null) {
                return false;
            }
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (((OnUnhandledKeyEventListenerCompat) arrayList.get(size)).FlutterError(view, keyEvent)) {
                    return true;
                }
            }
            return false;
        }

        private void FlutterError() {
            WeakHashMap<View, Boolean> weakHashMap = this.IsEnabledMessage;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList<WeakReference<View>> arrayList = IsEnabledMessageCompanion;
            if (arrayList.isEmpty()) {
                return;
            }
            synchronized (arrayList) {
                if (this.IsEnabledMessage == null) {
                    this.IsEnabledMessage = new WeakHashMap<>();
                }
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ArrayList<WeakReference<View>> arrayList2 = IsEnabledMessageCompanion;
                    View view = arrayList2.get(size).get();
                    if (view == null) {
                        arrayList2.remove(size);
                    } else {
                        this.IsEnabledMessage.put(view, Boolean.TRUE);
                        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                            this.IsEnabledMessage.put((View) parent, Boolean.TRUE);
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class Api21Impl {
        private Api21Impl() {
        }

        static WindowInsetsCompat FlutterError(View view, WindowInsetsCompat windowInsetsCompat, Rect rect) {
            WindowInsets windowInsetsArtificialStackFrames = windowInsetsCompat.ArtificialStackFrames();
            if (windowInsetsArtificialStackFrames != null) {
                return WindowInsetsCompat.ColorUtilsCompanion(view.computeSystemWindowInsets(windowInsetsArtificialStackFrames, rect), view);
            }
            rect.setEmpty();
            return windowInsetsCompat;
        }

        static void ColorUtilsCompanion(final View view, final OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
            if (Build.VERSION.SDK_INT < 30) {
                view.setTag(R.id.read, onApplyWindowInsetsListener);
            }
            if (onApplyWindowInsetsListener == null) {
                view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(R.id.AudioAttributesImplApi26Parcelizer));
            } else {
                view.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: androidx.core.view.ViewCompat.Api21Impl.1
                    WindowInsetsCompat FlutterError = null;

                    @Override // android.view.View.OnApplyWindowInsetsListener
                    public WindowInsets onApplyWindowInsets(View view2, WindowInsets windowInsets) {
                        WindowInsetsCompat windowInsetsCompatColorUtilsCompanion = WindowInsetsCompat.ColorUtilsCompanion(windowInsets, view2);
                        if (Build.VERSION.SDK_INT < 30) {
                            Api21Impl.IsEnabledMessageCompanion(windowInsets, view);
                            if (windowInsetsCompatColorUtilsCompanion.equals(this.FlutterError)) {
                                return onApplyWindowInsetsListener.onApplyWindowInsets(view2, windowInsetsCompatColorUtilsCompanion).ArtificialStackFrames();
                            }
                        }
                        this.FlutterError = windowInsetsCompatColorUtilsCompanion;
                        WindowInsetsCompat windowInsetsCompatOnApplyWindowInsets = onApplyWindowInsetsListener.onApplyWindowInsets(view2, windowInsetsCompatColorUtilsCompanion);
                        if (Build.VERSION.SDK_INT >= 30) {
                            return windowInsetsCompatOnApplyWindowInsets.ArtificialStackFrames();
                        }
                        ViewCompat.ITrustedWebActivityCallbackDefault(view2);
                        return windowInsetsCompatOnApplyWindowInsets.ArtificialStackFrames();
                    }
                });
            }
        }

        static void IsEnabledMessageCompanion(WindowInsets windowInsets, View view) {
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(R.id.AudioAttributesImplApi26Parcelizer);
            if (onApplyWindowInsetsListener != null) {
                onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
            }
        }

        static float WakelockPlusApi(View view) {
            return view.getZ();
        }

        static void FlutterError(View view, float f) {
            view.setZ(f);
        }

        static void ColorUtils(View view, float f) {
            view.setElevation(f);
        }

        static void IsEnabledMessageCompanion(View view, float f) {
            view.setTranslationZ(f);
        }

        static float ColorUtils(View view) {
            return view.getTranslationZ();
        }

        static void ColorUtilsCompanion(View view, String str) {
            view.setTransitionName(str);
        }

        static float FlutterError(View view) {
            return view.getElevation();
        }

        static String IsEnabledMessageCompanion(View view) {
            return view.getTransitionName();
        }

        static void IsEnabledMessageCompanion(View view, ColorStateList colorStateList) {
            view.setBackgroundTintList(colorStateList);
        }

        static ColorStateList ColorUtilsCompanion(View view) {
            return view.getBackgroundTintList();
        }

        static PorterDuff.Mode IsEnabledMessage(View view) {
            return view.getBackgroundTintMode();
        }

        static void FlutterError(View view, PorterDuff.Mode mode) {
            view.setBackgroundTintMode(mode);
        }

        static boolean ToggleMessageCompanion(View view) {
            return view.isNestedScrollingEnabled();
        }

        static void ToggleMessage(View view) {
            view.stopNestedScroll();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class Api23Impl {
        private Api23Impl() {
        }

        public static WindowInsetsCompat FlutterError(View view) {
            WindowInsets rootWindowInsets = view.getRootWindowInsets();
            if (rootWindowInsets == null) {
                return null;
            }
            WindowInsetsCompat windowInsetsCompatColorUtilsCompanion = WindowInsetsCompat.ColorUtilsCompanion(rootWindowInsets);
            windowInsetsCompatColorUtilsCompanion.FlutterError(windowInsetsCompatColorUtilsCompanion);
            windowInsetsCompatColorUtilsCompanion.IsEnabledMessageCompanion(view.getRootView());
            return windowInsetsCompatColorUtilsCompanion;
        }

        static void ColorUtils(View view, int i, int i2) {
            view.setScrollIndicators(i, i2);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class Api29Impl {
        private Api29Impl() {
        }

        static void ColorUtils(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i, int i2) {
            view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i, i2);
        }

        static View.AccessibilityDelegate IsEnabledMessage(View view) {
            return view.getAccessibilityDelegate();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class Api30Impl {
        private Api30Impl() {
        }

        static void FlutterError(View view, CharSequence charSequence) {
            view.setStateDescription(charSequence);
        }

        static CharSequence ColorUtilsCompanion(View view) {
            return view.getStateDescription();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class Api26Impl {
        private Api26Impl() {
        }

        static int FlutterError(View view) {
            return view.getImportantForAutofill();
        }

        static void ColorUtils(View view, int i) {
            view.setImportantForAutofill(i);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class Api24Impl {
        private Api24Impl() {
        }

        static void kj_(View view, PointerIcon pointerIcon) {
            view.setPointerIcon(pointerIcon);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class Api28Impl {
        private Api28Impl() {
        }

        static CharSequence FlutterError(View view) {
            return view.getAccessibilityPaneTitle();
        }

        static void ColorUtils(View view, CharSequence charSequence) {
            view.setAccessibilityPaneTitle(charSequence);
        }

        static void IsEnabledMessage(View view, boolean z) {
            view.setAccessibilityHeading(z);
        }

        static boolean IsEnabledMessageCompanion(View view) {
            return view.isAccessibilityHeading();
        }

        static boolean ColorUtils(View view) {
            return view.isScreenReaderFocusable();
        }

        static void IsEnabledMessageCompanion(View view, boolean z) {
            view.setScreenReaderFocusable(z);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class Api20Impl {
        private Api20Impl() {
        }

        static void ColorUtilsCompanion(View view) {
            view.requestApplyInsets();
        }

        static WindowInsets IsEnabledMessageCompanion(View view, WindowInsets windowInsets) {
            return view.onApplyWindowInsets(windowInsets);
        }

        static WindowInsets FlutterError(View view, WindowInsets windowInsets) {
            return view.dispatchApplyWindowInsets(windowInsets);
        }
    }
}
