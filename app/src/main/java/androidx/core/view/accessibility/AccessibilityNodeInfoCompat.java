package androidx.core.view.accessibility;

import android.R;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class AccessibilityNodeInfoCompat {
    private static int FlutterError;
    private final AccessibilityNodeInfo IsEnabledMessage;
    public int ColorUtilsCompanion = -1;
    private int ColorUtils = -1;

    /* JADX INFO: loaded from: classes6.dex */
    public static final class TouchDelegateInfoCompat {
    }

    @Deprecated
    public void IPostMessageServiceStubProxy() {
    }

    public static class AccessibilityActionCompat {
        public static final AccessibilityActionCompat ICustomTabsCallbackDefault;
        public static final AccessibilityActionCompat ICustomTabsCallbackStub;
        public static final AccessibilityActionCompat ICustomTabsCallback_Parcel;
        public static final AccessibilityActionCompat ICustomTabsService;
        public static final AccessibilityActionCompat ICustomTabsServiceDefault;
        public static final AccessibilityActionCompat IEngagementSignalsCallbackDefault;
        public static final AccessibilityActionCompat IEngagementSignalsCallback_Parcel;
        public static final AccessibilityActionCompat IPostMessageServiceStubProxy;
        public static final AccessibilityActionCompat ITrustedWebActivityCallbackStubProxy;
        public static final AccessibilityActionCompat ITrustedWebActivityService;
        public static final AccessibilityActionCompat WakelockPlusApi;
        public static final AccessibilityActionCompat WakelockPlusApiCodec;
        public static final AccessibilityActionCompat WakelockPlusApiCompanionExternalSyntheticLambda1;
        public static final AccessibilityActionCompat WakelockPlusApiCompanioncodec2;
        public static final AccessibilityActionCompat _BOUNDARY;
        public static final AccessibilityActionCompat _CREATION;
        private final Class<? extends AccessibilityViewCommand.CommandArguments> INotificationSideChannel;
        final Object ITrustedWebActivityCallback_Parcel;
        private final int ITrustedWebActivityServiceStub;
        protected final AccessibilityViewCommand ITrustedWebActivityService_Parcel;
        public static final AccessibilityActionCompat ArtificialStackFrames = new AccessibilityActionCompat(1, null);
        public static final AccessibilityActionCompat IsEnabledMessageCompanion = new AccessibilityActionCompat(2, null);
        public static final AccessibilityActionCompat IPostMessageServiceStub = new AccessibilityActionCompat(4, null);
        public static final AccessibilityActionCompat FlutterError = new AccessibilityActionCompat(8, null);
        public static final AccessibilityActionCompat IsEnabledMessage = new AccessibilityActionCompat(16, null);
        public static final AccessibilityActionCompat CoroutineDebuggingKt = new AccessibilityActionCompat(32, null);
        public static final AccessibilityActionCompat ColorUtilsCompanion = new AccessibilityActionCompat(64, null);
        public static final AccessibilityActionCompat ColorUtils = new AccessibilityActionCompat(128, null);
        public static final AccessibilityActionCompat ICustomTabsCallback = new AccessibilityActionCompat(256, (CharSequence) null, (Class<? extends AccessibilityViewCommand.CommandArguments>) AccessibilityViewCommand.MoveAtGranularityArguments.class);
        public static final AccessibilityActionCompat ICustomTabsServiceStub = new AccessibilityActionCompat(512, (CharSequence) null, (Class<? extends AccessibilityViewCommand.CommandArguments>) AccessibilityViewCommand.MoveAtGranularityArguments.class);
        public static final AccessibilityActionCompat ICustomTabsCallbackStubProxy = new AccessibilityActionCompat(1024, (CharSequence) null, (Class<? extends AccessibilityViewCommand.CommandArguments>) AccessibilityViewCommand.MoveHtmlArguments.class);
        public static final AccessibilityActionCompat ICustomTabsService_Parcel = new AccessibilityActionCompat(2048, (CharSequence) null, (Class<? extends AccessibilityViewCommand.CommandArguments>) AccessibilityViewCommand.MoveHtmlArguments.class);
        public static final AccessibilityActionCompat IEngagementSignalsCallbackStubProxy = new AccessibilityActionCompat(4096, null);
        public static final AccessibilityActionCompat IEngagementSignalsCallback = new AccessibilityActionCompat(8192, null);
        public static final AccessibilityActionCompat Messages_gKt = new AccessibilityActionCompat(16384, null);
        public static final AccessibilityActionCompat ICustomTabsServiceStubProxy = new AccessibilityActionCompat(32768, null);
        public static final AccessibilityActionCompat WakelockPlusApiCompanion = new AccessibilityActionCompat(C.DEFAULT_BUFFER_SEGMENT_SIZE, null);
        public static final AccessibilityActionCompat IPostMessageService_Parcel = new AccessibilityActionCompat(131072, (CharSequence) null, (Class<? extends AccessibilityViewCommand.CommandArguments>) AccessibilityViewCommand.SetSelectionArguments.class);
        public static final AccessibilityActionCompat WakelockPlusApiCompanionExternalSyntheticLambda0 = new AccessibilityActionCompat(262144, null);
        public static final AccessibilityActionCompat ToggleMessageCompanion = new AccessibilityActionCompat(524288, null);
        public static final AccessibilityActionCompat ToggleMessage = new AccessibilityActionCompat(1048576, null);
        public static final AccessibilityActionCompat ITrustedWebActivityCallbackStub = new AccessibilityActionCompat(2097152, (CharSequence) null, (Class<? extends AccessibilityViewCommand.CommandArguments>) AccessibilityViewCommand.SetTextArguments.class);
        public static final AccessibilityActionCompat ITrustedWebActivityServiceDefault = new AccessibilityActionCompat(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, R.id.accessibilityActionShowOnScreen, null, null, null);
        public static final AccessibilityActionCompat ITrustedWebActivityCallbackDefault = new AccessibilityActionCompat(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, R.id.accessibilityActionScrollToPosition, null, null, AccessibilityViewCommand.ScrollToPositionArguments.class);
        public static final AccessibilityActionCompat ITrustedWebActivityCallback = new AccessibilityActionCompat(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, R.id.accessibilityActionScrollUp, null, null, null);
        public static final AccessibilityActionCompat IPostMessageServiceDefault = new AccessibilityActionCompat(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, R.id.accessibilityActionScrollLeft, null, null, null);
        public static final AccessibilityActionCompat IPostMessageService = new AccessibilityActionCompat(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, R.id.accessibilityActionScrollDown, null, null, null);
        public static final AccessibilityActionCompat IEngagementSignalsCallbackStub = new AccessibilityActionCompat(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, R.id.accessibilityActionScrollRight, null, null, null);

        static {
            ICustomTabsServiceDefault = new AccessibilityActionCompat(Build.VERSION.SDK_INT >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP : null, R.id.accessibilityActionPageUp, null, null, null);
            ICustomTabsCallbackStub = new AccessibilityActionCompat(Build.VERSION.SDK_INT >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN : null, R.id.accessibilityActionPageDown, null, null, null);
            ICustomTabsService = new AccessibilityActionCompat(Build.VERSION.SDK_INT >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT : null, R.id.accessibilityActionPageLeft, null, null, null);
            ICustomTabsCallback_Parcel = new AccessibilityActionCompat(Build.VERSION.SDK_INT >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT : null, R.id.accessibilityActionPageRight, null, null, null);
            WakelockPlusApi = new AccessibilityActionCompat(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, R.id.accessibilityActionContextClick, null, null, null);
            IPostMessageServiceStubProxy = new AccessibilityActionCompat(Build.VERSION.SDK_INT >= 24 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS : null, R.id.accessibilityActionSetProgress, null, null, AccessibilityViewCommand.SetProgressArguments.class);
            _CREATION = new AccessibilityActionCompat(Build.VERSION.SDK_INT >= 26 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW : null, R.id.accessibilityActionMoveWindow, null, null, AccessibilityViewCommand.MoveWindowArguments.class);
            ITrustedWebActivityCallbackStubProxy = new AccessibilityActionCompat(Build.VERSION.SDK_INT >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP : null, R.id.accessibilityActionShowTooltip, null, null, null);
            ICustomTabsCallbackDefault = new AccessibilityActionCompat(Build.VERSION.SDK_INT >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP : null, R.id.accessibilityActionHideTooltip, null, null, null);
            IEngagementSignalsCallbackDefault = new AccessibilityActionCompat(Build.VERSION.SDK_INT >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD : null, R.id.accessibilityActionPressAndHold, null, null, null);
            _BOUNDARY = new AccessibilityActionCompat(Build.VERSION.SDK_INT >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER : null, R.id.accessibilityActionImeEnter, null, null, null);
            WakelockPlusApiCompanioncodec2 = new AccessibilityActionCompat(Build.VERSION.SDK_INT >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START : null, R.id.accessibilityActionDragStart, null, null, null);
            WakelockPlusApiCodec = new AccessibilityActionCompat(Build.VERSION.SDK_INT >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP : null, R.id.accessibilityActionDragDrop, null, null, null);
            WakelockPlusApiCompanionExternalSyntheticLambda1 = new AccessibilityActionCompat(Build.VERSION.SDK_INT >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL : null, R.id.accessibilityActionDragCancel, null, null, null);
            ITrustedWebActivityService = new AccessibilityActionCompat(Build.VERSION.SDK_INT >= 33 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS : null, R.id.accessibilityActionShowTextSuggestions, null, null, null);
            IEngagementSignalsCallback_Parcel = new AccessibilityActionCompat(Build.VERSION.SDK_INT >= 34 ? Api34Impl.IsEnabledMessage() : null, R.id.accessibilityActionScrollInDirection, null, null, null);
        }

        public AccessibilityActionCompat(int i, CharSequence charSequence) {
            this(null, i, charSequence, null, null);
        }

        public AccessibilityActionCompat(int i, CharSequence charSequence, AccessibilityViewCommand accessibilityViewCommand) {
            this(null, i, charSequence, accessibilityViewCommand, null);
        }

        AccessibilityActionCompat(Object obj) {
            this(obj, 0, null, null, null);
        }

        private AccessibilityActionCompat(int i, CharSequence charSequence, Class<? extends AccessibilityViewCommand.CommandArguments> cls) {
            this(null, i, charSequence, null, cls);
        }

        AccessibilityActionCompat(Object obj, int i, CharSequence charSequence, AccessibilityViewCommand accessibilityViewCommand, Class<? extends AccessibilityViewCommand.CommandArguments> cls) {
            this.ITrustedWebActivityServiceStub = i;
            this.ITrustedWebActivityService_Parcel = accessibilityViewCommand;
            this.ITrustedWebActivityCallback_Parcel = obj == null ? new AccessibilityNodeInfo.AccessibilityAction(i, charSequence) : obj;
            this.INotificationSideChannel = cls;
        }

        public int FlutterError() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.ITrustedWebActivityCallback_Parcel).getId();
        }

        public CharSequence ColorUtils() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.ITrustedWebActivityCallback_Parcel).getLabel();
        }

        public boolean IsEnabledMessageCompanion(View view, Bundle bundle) {
            if (this.ITrustedWebActivityService_Parcel == null) {
                return false;
            }
            Class<? extends AccessibilityViewCommand.CommandArguments> cls = this.INotificationSideChannel;
            AccessibilityViewCommand.CommandArguments commandArguments = null;
            if (cls != null) {
                try {
                    AccessibilityViewCommand.CommandArguments commandArgumentsNewInstance = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                    try {
                        commandArgumentsNewInstance.IsEnabledMessageCompanion = bundle;
                    } catch (Exception unused) {
                    }
                    commandArguments = commandArgumentsNewInstance;
                } catch (Exception unused2) {
                }
            }
            return this.ITrustedWebActivityService_Parcel.perform(view, commandArguments);
        }

        public AccessibilityActionCompat IsEnabledMessage(CharSequence charSequence, AccessibilityViewCommand accessibilityViewCommand) {
            return new AccessibilityActionCompat(null, this.ITrustedWebActivityServiceStub, charSequence, accessibilityViewCommand, this.INotificationSideChannel);
        }

        public int hashCode() {
            Object obj = this.ITrustedWebActivityCallback_Parcel;
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }

        public boolean equals(Object obj) {
            if (obj == null || !(obj instanceof AccessibilityActionCompat)) {
                return false;
            }
            AccessibilityActionCompat accessibilityActionCompat = (AccessibilityActionCompat) obj;
            Object obj2 = this.ITrustedWebActivityCallback_Parcel;
            return obj2 == null ? accessibilityActionCompat.ITrustedWebActivityCallback_Parcel == null : obj2.equals(accessibilityActionCompat.ITrustedWebActivityCallback_Parcel);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("AccessibilityActionCompat: ");
            String strColorUtilsCompanion = AccessibilityNodeInfoCompat.ColorUtilsCompanion(this.ITrustedWebActivityServiceStub);
            if (strColorUtilsCompanion.equals("ACTION_UNKNOWN") && ColorUtils() != null) {
                strColorUtilsCompanion = ColorUtils().toString();
            }
            sb.append(strColorUtilsCompanion);
            return sb.toString();
        }
    }

    public static class CollectionInfoCompat {
        final Object IsEnabledMessage;

        public static CollectionInfoCompat IsEnabledMessage(int i, int i2, boolean z, int i3) {
            return new CollectionInfoCompat(AccessibilityNodeInfo.CollectionInfo.obtain(i, i2, z, i3));
        }

        public static CollectionInfoCompat IsEnabledMessageCompanion(int i, int i2, boolean z) {
            return new CollectionInfoCompat(AccessibilityNodeInfo.CollectionInfo.obtain(i, i2, z));
        }

        CollectionInfoCompat(Object obj) {
            this.IsEnabledMessage = obj;
        }
    }

    public static class CollectionItemInfoCompat {
        final Object FlutterError;

        /* JADX INFO: loaded from: classes6.dex */
        public static final class Builder {
        }

        public static CollectionItemInfoCompat IsEnabledMessageCompanion(int i, int i2, int i3, int i4, boolean z, boolean z2) {
            return new CollectionItemInfoCompat(AccessibilityNodeInfo.CollectionItemInfo.obtain(i, i2, i3, i4, z, z2));
        }

        CollectionItemInfoCompat(Object obj) {
            this.FlutterError = obj;
        }
    }

    public static class RangeInfoCompat {
        final Object IsEnabledMessage;

        public static RangeInfoCompat IsEnabledMessageCompanion(int i, float f, float f2, float f3) {
            return new RangeInfoCompat(AccessibilityNodeInfo.RangeInfo.obtain(i, f, f2, f3));
        }

        RangeInfoCompat(Object obj) {
            this.IsEnabledMessage = obj;
        }
    }

    private AccessibilityNodeInfoCompat(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.IsEnabledMessage = accessibilityNodeInfo;
    }

    public static AccessibilityNodeInfoCompat ColorUtils(AccessibilityNodeInfo accessibilityNodeInfo) {
        return new AccessibilityNodeInfoCompat(accessibilityNodeInfo);
    }

    public static AccessibilityNodeInfoCompat IsEnabledMessage(View view) {
        return ColorUtils(AccessibilityNodeInfo.obtain(view));
    }

    public static AccessibilityNodeInfoCompat ColorUtilsCompanion() {
        return ColorUtils(AccessibilityNodeInfo.obtain());
    }

    public static AccessibilityNodeInfoCompat ColorUtils(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        return ColorUtils(AccessibilityNodeInfo.obtain(accessibilityNodeInfoCompat.IsEnabledMessage));
    }

    public void ColorUtils(View view) {
        this.ColorUtils = -1;
        this.IsEnabledMessage.setSource(view);
    }

    public void ColorUtilsCompanion(View view, int i) {
        this.ColorUtils = i;
        this.IsEnabledMessage.setSource(view, i);
    }

    public int IsEnabledMessageCompanion() {
        return this.IsEnabledMessage.getChildCount();
    }

    public void IsEnabledMessageCompanion(View view) {
        this.IsEnabledMessage.addChild(view);
    }

    public void IsEnabledMessage(View view, int i) {
        this.IsEnabledMessage.addChild(view, i);
    }

    @Deprecated
    public int ColorUtils() {
        return this.IsEnabledMessage.getActions();
    }

    public void ColorUtils(int i) {
        this.IsEnabledMessage.addAction(i);
    }

    private List<Integer> ColorUtilsCompanion(String str) {
        ArrayList<Integer> integerArrayList = this.IsEnabledMessage.getExtras().getIntegerArrayList(str);
        if (integerArrayList != null) {
            return integerArrayList;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        this.IsEnabledMessage.getExtras().putIntegerArrayList(str, arrayList);
        return arrayList;
    }

    public void ColorUtilsCompanion(AccessibilityActionCompat accessibilityActionCompat) {
        this.IsEnabledMessage.addAction((AccessibilityNodeInfo.AccessibilityAction) accessibilityActionCompat.ITrustedWebActivityCallback_Parcel);
    }

    public boolean IsEnabledMessageCompanion(AccessibilityActionCompat accessibilityActionCompat) {
        return this.IsEnabledMessage.removeAction((AccessibilityNodeInfo.AccessibilityAction) accessibilityActionCompat.ITrustedWebActivityCallback_Parcel);
    }

    public boolean IsEnabledMessageCompanion(int i, Bundle bundle) {
        return this.IsEnabledMessage.performAction(i, bundle);
    }

    public void FlutterError(int i) {
        this.IsEnabledMessage.setMovementGranularities(i);
    }

    public int ArtificialStackFrames() {
        return this.IsEnabledMessage.getMovementGranularities();
    }

    public void FlutterError(View view) {
        this.ColorUtilsCompanion = -1;
        this.IsEnabledMessage.setParent(view);
    }

    public void FlutterError(View view, int i) {
        this.ColorUtilsCompanion = i;
        this.IsEnabledMessage.setParent(view, i);
    }

    @Deprecated
    public void IsEnabledMessageCompanion(Rect rect) {
        this.IsEnabledMessage.getBoundsInParent(rect);
    }

    @Deprecated
    public void ColorUtils(Rect rect) {
        this.IsEnabledMessage.setBoundsInParent(rect);
    }

    public void FlutterError(Rect rect) {
        this.IsEnabledMessage.getBoundsInScreen(rect);
    }

    public void IsEnabledMessage(Rect rect) {
        this.IsEnabledMessage.setBoundsInScreen(rect);
    }

    public void ColorUtilsCompanion(Rect rect) {
        if (Build.VERSION.SDK_INT >= 34) {
            Api34Impl.IsEnabledMessage(this.IsEnabledMessage, rect);
            return;
        }
        Rect rect2 = (Rect) this.IsEnabledMessage.getExtras().getParcelable("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOUNDS_IN_WINDOW_KEY");
        if (rect2 != null) {
            rect.set(rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
    }

    public boolean CoroutineDebuggingKt() {
        return this.IsEnabledMessage.isCheckable();
    }

    public void ColorUtilsCompanion(boolean z) {
        this.IsEnabledMessage.setCheckable(z);
    }

    public boolean ICustomTabsServiceDefault() {
        return this.IsEnabledMessage.isChecked();
    }

    public void FlutterError(boolean z) {
        this.IsEnabledMessage.setChecked(z);
    }

    public boolean ICustomTabsCallback_Parcel() {
        return this.IsEnabledMessage.isFocusable();
    }

    public void ToggleMessageCompanion(boolean z) {
        this.IsEnabledMessage.setFocusable(z);
    }

    public boolean ICustomTabsServiceStub() {
        return this.IsEnabledMessage.isFocused();
    }

    public void WakelockPlusApiCompanionExternalSyntheticLambda0(boolean z) {
        this.IsEnabledMessage.setFocused(z);
    }

    public boolean IEngagementSignalsCallbackStub() {
        return this.IsEnabledMessage.isVisibleToUser();
    }

    public void ICustomTabsCallback(boolean z) {
        this.IsEnabledMessage.setVisibleToUser(z);
    }

    public boolean ICustomTabsCallback() {
        return this.IsEnabledMessage.isAccessibilityFocused();
    }

    public void IsEnabledMessage(boolean z) {
        this.IsEnabledMessage.setAccessibilityFocused(z);
    }

    public boolean IPostMessageServiceDefault() {
        return this.IsEnabledMessage.isSelected();
    }

    public void ICustomTabsCallbackDefault(boolean z) {
        this.IsEnabledMessage.setSelected(z);
    }

    public boolean ICustomTabsService() {
        return this.IsEnabledMessage.isClickable();
    }

    public void IsEnabledMessageCompanion(boolean z) {
        this.IsEnabledMessage.setClickable(z);
    }

    public boolean IEngagementSignalsCallback() {
        return this.IsEnabledMessage.isLongClickable();
    }

    public void WakelockPlusApiCodec(boolean z) {
        this.IsEnabledMessage.setLongClickable(z);
    }

    public boolean ICustomTabsCallbackStub() {
        return this.IsEnabledMessage.isEnabled();
    }

    public void ToggleMessage(boolean z) {
        this.IsEnabledMessage.setEnabled(z);
    }

    public boolean ICustomTabsServiceStubProxy() {
        return this.IsEnabledMessage.isPassword();
    }

    public void ArtificialStackFrames(boolean z) {
        this.IsEnabledMessage.setPassword(z);
    }

    public boolean IEngagementSignalsCallbackStubProxy() {
        return this.IsEnabledMessage.isScrollable();
    }

    public void _CREATION(boolean z) {
        this.IsEnabledMessage.setScrollable(z);
    }

    public boolean IEngagementSignalsCallbackDefault() {
        return WakelockPlusApiCompanion(67108864);
    }

    public boolean IPostMessageService() {
        if (Build.VERSION.SDK_INT >= 33) {
            return Api33Impl.IsEnabledMessage(this.IsEnabledMessage);
        }
        return WakelockPlusApiCompanion(8388608);
    }

    public boolean ICustomTabsService_Parcel() {
        if (Build.VERSION.SDK_INT >= 24) {
            return this.IsEnabledMessage.isImportantForAccessibility();
        }
        return true;
    }

    public void WakelockPlusApiCompanionExternalSyntheticLambda1(boolean z) {
        if (Build.VERSION.SDK_INT >= 24) {
            this.IsEnabledMessage.setImportantForAccessibility(z);
        }
    }

    public boolean _BOUNDARY() {
        if (Build.VERSION.SDK_INT >= 34) {
            return Api34Impl.IsEnabledMessage(this.IsEnabledMessage);
        }
        return WakelockPlusApiCompanion(64);
    }

    public CharSequence WakelockPlusApiCompanionExternalSyntheticLambda0() {
        return this.IsEnabledMessage.getPackageName();
    }

    public void ToggleMessageCompanion(CharSequence charSequence) {
        this.IsEnabledMessage.setPackageName(charSequence);
    }

    public CharSequence FlutterError() {
        return this.IsEnabledMessage.getClassName();
    }

    public void IsEnabledMessage(CharSequence charSequence) {
        this.IsEnabledMessage.setClassName(charSequence);
    }

    public CharSequence WakelockPlusApiCompanioncodec2() {
        if (ITrustedWebActivityCallbackDefault()) {
            List<Integer> listColorUtilsCompanion = ColorUtilsCompanion("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
            List<Integer> listColorUtilsCompanion2 = ColorUtilsCompanion("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
            List<Integer> listColorUtilsCompanion3 = ColorUtilsCompanion("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
            List<Integer> listColorUtilsCompanion4 = ColorUtilsCompanion("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
            SpannableString spannableString = new SpannableString(TextUtils.substring(this.IsEnabledMessage.getText(), 0, this.IsEnabledMessage.getText().length()));
            for (int i = 0; i < listColorUtilsCompanion.size(); i++) {
                spannableString.setSpan(new AccessibilityClickableSpanCompat(listColorUtilsCompanion4.get(i).intValue(), this, WakelockPlusApiCompanion().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY")), listColorUtilsCompanion.get(i).intValue(), listColorUtilsCompanion2.get(i).intValue(), listColorUtilsCompanion3.get(i).intValue());
            }
            return spannableString;
        }
        return this.IsEnabledMessage.getText();
    }

    public void ToggleMessage(CharSequence charSequence) {
        this.IsEnabledMessage.setText(charSequence);
    }

    public void FlutterError(CharSequence charSequence, View view) {
        if (Build.VERSION.SDK_INT < 26) {
            ITrustedWebActivityCallback();
            Messages_gKt(view);
            ClickableSpan[] clickableSpanArrColorUtils = ColorUtils(charSequence);
            if (clickableSpanArrColorUtils == null || clickableSpanArrColorUtils.length <= 0) {
                return;
            }
            WakelockPlusApiCompanion().putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY", androidx.core.R.id.FlutterError);
            SparseArray<WeakReference<ClickableSpan>> sparseArrayWakelockPlusApiCompanion = WakelockPlusApiCompanion(view);
            for (int i = 0; clickableSpanArrColorUtils != null && i < clickableSpanArrColorUtils.length; i++) {
                int iIsEnabledMessageCompanion = IsEnabledMessageCompanion(clickableSpanArrColorUtils[i], sparseArrayWakelockPlusApiCompanion);
                sparseArrayWakelockPlusApiCompanion.put(iIsEnabledMessageCompanion, new WeakReference<>(clickableSpanArrColorUtils[i]));
                IsEnabledMessage(clickableSpanArrColorUtils[i], (Spanned) charSequence, iIsEnabledMessageCompanion);
            }
        }
    }

    private SparseArray<WeakReference<ClickableSpan>> WakelockPlusApiCompanion(View view) {
        SparseArray<WeakReference<ClickableSpan>> sparseArrayToggleMessage = ToggleMessage(view);
        if (sparseArrayToggleMessage != null) {
            return sparseArrayToggleMessage;
        }
        SparseArray<WeakReference<ClickableSpan>> sparseArray = new SparseArray<>();
        view.setTag(androidx.core.R.id.ITrustedWebActivityServiceStubProxy, sparseArray);
        return sparseArray;
    }

    private SparseArray<WeakReference<ClickableSpan>> ToggleMessage(View view) {
        return (SparseArray) view.getTag(androidx.core.R.id.ITrustedWebActivityServiceStubProxy);
    }

    public static ClickableSpan[] ColorUtils(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            return (ClickableSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ClickableSpan.class);
        }
        return null;
    }

    private int IsEnabledMessageCompanion(ClickableSpan clickableSpan, SparseArray<WeakReference<ClickableSpan>> sparseArray) {
        if (sparseArray != null) {
            for (int i = 0; i < sparseArray.size(); i++) {
                if (clickableSpan.equals(sparseArray.valueAt(i).get())) {
                    return sparseArray.keyAt(i);
                }
            }
        }
        int i2 = FlutterError;
        FlutterError = i2 + 1;
        return i2;
    }

    private boolean ITrustedWebActivityCallbackDefault() {
        return !ColorUtilsCompanion("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").isEmpty();
    }

    private void ITrustedWebActivityCallback() {
        this.IsEnabledMessage.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        this.IsEnabledMessage.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        this.IsEnabledMessage.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        this.IsEnabledMessage.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
    }

    private void IsEnabledMessage(ClickableSpan clickableSpan, Spanned spanned, int i) {
        ColorUtilsCompanion("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").add(Integer.valueOf(spanned.getSpanStart(clickableSpan)));
        ColorUtilsCompanion("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY").add(Integer.valueOf(spanned.getSpanEnd(clickableSpan)));
        ColorUtilsCompanion("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY").add(Integer.valueOf(spanned.getSpanFlags(clickableSpan)));
        ColorUtilsCompanion("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY").add(Integer.valueOf(i));
    }

    private void Messages_gKt(View view) {
        SparseArray<WeakReference<ClickableSpan>> sparseArrayToggleMessage = ToggleMessage(view);
        if (sparseArrayToggleMessage != null) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < sparseArrayToggleMessage.size(); i++) {
                if (sparseArrayToggleMessage.valueAt(i).get() == null) {
                    arrayList.add(Integer.valueOf(i));
                }
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                sparseArrayToggleMessage.remove(((Integer) arrayList.get(i2)).intValue());
            }
        }
    }

    public CharSequence ToggleMessage() {
        return this.IsEnabledMessage.getContentDescription();
    }

    public CharSequence WakelockPlusApiCompanionExternalSyntheticLambda1() {
        if (Build.VERSION.SDK_INT >= 30) {
            return Api30Impl.IsEnabledMessage(this.IsEnabledMessage);
        }
        return this.IsEnabledMessage.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY");
    }

    public void ColorUtilsCompanion(CharSequence charSequence) {
        this.IsEnabledMessage.setContentDescription(charSequence);
    }

    public void Messages_gKt(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 30) {
            Api30Impl.IsEnabledMessageCompanion(this.IsEnabledMessage, charSequence);
        } else {
            this.IsEnabledMessage.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", charSequence);
        }
    }

    public String _CREATION() {
        if (Build.VERSION.SDK_INT >= 33) {
            return Api33Impl.IsEnabledMessageCompanion(this.IsEnabledMessage);
        }
        return this.IsEnabledMessage.getExtras().getString("androidx.view.accessibility.AccessibilityNodeInfoCompat.UNIQUE_ID_KEY");
    }

    public CharSequence Messages_gKt() {
        if (Build.VERSION.SDK_INT >= 34) {
            return Api34Impl.ColorUtils(this.IsEnabledMessage);
        }
        return this.IsEnabledMessage.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.CONTAINER_TITLE_KEY");
    }

    public void FlutterError(String str) {
        this.IsEnabledMessage.setViewIdResourceName(str);
    }

    public String ICustomTabsCallbackDefault() {
        return this.IsEnabledMessage.getViewIdResourceName();
    }

    public void IsEnabledMessage(int i) {
        this.IsEnabledMessage.setLiveRegion(i);
    }

    public void ColorUtils(Object obj) {
        this.IsEnabledMessage.setCollectionInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionInfo) ((CollectionInfoCompat) obj).IsEnabledMessage);
    }

    public void FlutterError(Object obj) {
        this.IsEnabledMessage.setCollectionItemInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionItemInfo) ((CollectionItemInfoCompat) obj).FlutterError);
    }

    public void IsEnabledMessage(RangeInfoCompat rangeInfoCompat) {
        this.IsEnabledMessage.setRangeInfo((AccessibilityNodeInfo.RangeInfo) rangeInfoCompat.IsEnabledMessage);
    }

    public List<AccessibilityActionCompat> IsEnabledMessage() {
        List<AccessibilityNodeInfo.AccessibilityAction> actionList = this.IsEnabledMessage.getActionList();
        if (actionList != null) {
            ArrayList arrayList = new ArrayList();
            int size = actionList.size();
            for (int i = 0; i < size; i++) {
                arrayList.add(new AccessibilityActionCompat(actionList.get(i)));
            }
            return arrayList;
        }
        return Collections.emptyList();
    }

    public void WakelockPlusApiCompanion(boolean z) {
        this.IsEnabledMessage.setContentInvalid(z);
    }

    public boolean ICustomTabsCallbackStubProxy() {
        return this.IsEnabledMessage.isContextClickable();
    }

    public void IsEnabledMessageCompanion(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT < 26) {
            this.IsEnabledMessage.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.HINT_TEXT_KEY", charSequence);
        } else {
            this.IsEnabledMessage.setHintText(charSequence);
        }
    }

    public void FlutterError(CharSequence charSequence) {
        this.IsEnabledMessage.setError(charSequence);
    }

    public CharSequence ToggleMessageCompanion() {
        return this.IsEnabledMessage.getError();
    }

    public void ColorUtils(boolean z) {
        this.IsEnabledMessage.setCanOpenPopup(z);
    }

    public Bundle WakelockPlusApiCompanion() {
        return this.IsEnabledMessage.getExtras();
    }

    public void IsEnabledMessageCompanion(int i) {
        this.IsEnabledMessage.setMaxTextLength(i);
    }

    public int WakelockPlusApi() {
        return this.IsEnabledMessage.getMaxTextLength();
    }

    public void IsEnabledMessage(int i, int i2) {
        this.IsEnabledMessage.setTextSelection(i, i2);
    }

    public void ToggleMessageCompanion(View view) {
        this.IsEnabledMessage.setTraversalBefore(view);
    }

    public void IsEnabledMessageCompanion(View view, int i) {
        this.IsEnabledMessage.setTraversalBefore(view, i);
    }

    public void ColorUtilsCompanion(View view) {
        this.IsEnabledMessage.setTraversalAfter(view);
    }

    public void ColorUtils(View view, int i) {
        this.IsEnabledMessage.setTraversalAfter(view, i);
    }

    public void WakelockPlusApi(boolean z) {
        this.IsEnabledMessage.setDismissable(z);
    }

    public void Messages_gKt(boolean z) {
        this.IsEnabledMessage.setEditable(z);
    }

    public CharSequence WakelockPlusApiCodec() {
        if (Build.VERSION.SDK_INT < 28) {
            return this.IsEnabledMessage.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.TOOLTIP_TEXT_KEY");
        }
        return this.IsEnabledMessage.getTooltipText();
    }

    public void WakelockPlusApi(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT < 28) {
            this.IsEnabledMessage.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequence);
        } else {
            this.IsEnabledMessage.setPaneTitle(charSequence);
        }
    }

    public void _BOUNDARY(boolean z) {
        if (Build.VERSION.SDK_INT < 28) {
            IsEnabledMessageCompanion(1, z);
        } else {
            this.IsEnabledMessage.setScreenReaderFocusable(z);
        }
    }

    public boolean IEngagementSignalsCallback_Parcel() {
        if (Build.VERSION.SDK_INT < 26) {
            return WakelockPlusApiCompanion(4);
        }
        return this.IsEnabledMessage.isShowingHintText();
    }

    public void CoroutineDebuggingKt(boolean z) {
        if (Build.VERSION.SDK_INT < 26) {
            IsEnabledMessageCompanion(4, z);
        } else {
            this.IsEnabledMessage.setShowingHintText(z);
        }
    }

    public void WakelockPlusApiCompanioncodec2(boolean z) {
        if (Build.VERSION.SDK_INT < 28) {
            IsEnabledMessageCompanion(2, z);
        } else {
            this.IsEnabledMessage.setHeading(z);
        }
    }

    public void WakelockPlusApiCompanion(CharSequence charSequence) {
        this.IsEnabledMessage.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", charSequence);
    }

    public int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.IsEnabledMessage;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof AccessibilityNodeInfoCompat)) {
            return false;
        }
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = (AccessibilityNodeInfoCompat) obj;
        AccessibilityNodeInfo accessibilityNodeInfo = this.IsEnabledMessage;
        if (accessibilityNodeInfo == null) {
            if (accessibilityNodeInfoCompat.IsEnabledMessage != null) {
                return false;
            }
        } else if (!accessibilityNodeInfo.equals(accessibilityNodeInfoCompat.IsEnabledMessage)) {
            return false;
        }
        return this.ColorUtils == accessibilityNodeInfoCompat.ColorUtils && this.ColorUtilsCompanion == accessibilityNodeInfoCompat.ColorUtilsCompanion;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        Rect rect = new Rect();
        IsEnabledMessageCompanion(rect);
        StringBuilder sb2 = new StringBuilder("; boundsInParent: ");
        sb2.append(rect);
        sb.append(sb2.toString());
        FlutterError(rect);
        StringBuilder sb3 = new StringBuilder("; boundsInScreen: ");
        sb3.append(rect);
        sb.append(sb3.toString());
        ColorUtilsCompanion(rect);
        StringBuilder sb4 = new StringBuilder("; boundsInWindow: ");
        sb4.append(rect);
        sb.append(sb4.toString());
        sb.append("; packageName: ");
        sb.append(WakelockPlusApiCompanionExternalSyntheticLambda0());
        sb.append("; className: ");
        sb.append(FlutterError());
        sb.append("; text: ");
        sb.append(WakelockPlusApiCompanioncodec2());
        sb.append("; error: ");
        sb.append(ToggleMessageCompanion());
        sb.append("; maxTextLength: ");
        sb.append(WakelockPlusApi());
        sb.append("; stateDescription: ");
        sb.append(WakelockPlusApiCompanionExternalSyntheticLambda1());
        sb.append("; contentDescription: ");
        sb.append(ToggleMessage());
        sb.append("; tooltipText: ");
        sb.append(WakelockPlusApiCodec());
        sb.append("; viewIdResName: ");
        sb.append(ICustomTabsCallbackDefault());
        sb.append("; uniqueId: ");
        sb.append(_CREATION());
        sb.append("; checkable: ");
        sb.append(CoroutineDebuggingKt());
        sb.append("; checked: ");
        sb.append(ICustomTabsServiceDefault());
        sb.append("; focusable: ");
        sb.append(ICustomTabsCallback_Parcel());
        sb.append("; focused: ");
        sb.append(ICustomTabsServiceStub());
        sb.append("; selected: ");
        sb.append(IPostMessageServiceDefault());
        sb.append("; clickable: ");
        sb.append(ICustomTabsService());
        sb.append("; longClickable: ");
        sb.append(IEngagementSignalsCallback());
        sb.append("; contextClickable: ");
        sb.append(ICustomTabsCallbackStubProxy());
        sb.append("; enabled: ");
        sb.append(ICustomTabsCallbackStub());
        sb.append("; password: ");
        sb.append(ICustomTabsServiceStubProxy());
        StringBuilder sb5 = new StringBuilder("; scrollable: ");
        sb5.append(IEngagementSignalsCallbackStubProxy());
        sb.append(sb5.toString());
        sb.append("; containerTitle: ");
        sb.append(Messages_gKt());
        sb.append("; granularScrollingSupported: ");
        sb.append(IEngagementSignalsCallbackDefault());
        sb.append("; importantForAccessibility: ");
        sb.append(ICustomTabsService_Parcel());
        sb.append("; visible: ");
        sb.append(IEngagementSignalsCallbackStub());
        sb.append("; isTextSelectable: ");
        sb.append(IPostMessageService());
        sb.append("; accessibilityDataSensitive: ");
        sb.append(_BOUNDARY());
        sb.append("; [");
        List<AccessibilityActionCompat> listIsEnabledMessage = IsEnabledMessage();
        for (int i = 0; i < listIsEnabledMessage.size(); i++) {
            AccessibilityActionCompat accessibilityActionCompat = listIsEnabledMessage.get(i);
            String strColorUtilsCompanion = ColorUtilsCompanion(accessibilityActionCompat.FlutterError());
            if (strColorUtilsCompanion.equals("ACTION_UNKNOWN") && accessibilityActionCompat.ColorUtils() != null) {
                strColorUtilsCompanion = accessibilityActionCompat.ColorUtils().toString();
            }
            sb.append(strColorUtilsCompanion);
            if (i != listIsEnabledMessage.size() - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    private void IsEnabledMessageCompanion(int i, boolean z) {
        Bundle bundleWakelockPlusApiCompanion = WakelockPlusApiCompanion();
        if (bundleWakelockPlusApiCompanion != null) {
            bundleWakelockPlusApiCompanion.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", ((~i) & bundleWakelockPlusApiCompanion.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0)) | (z ? i : 0));
        }
    }

    private boolean WakelockPlusApiCompanion(int i) {
        Bundle bundleWakelockPlusApiCompanion = WakelockPlusApiCompanion();
        return bundleWakelockPlusApiCompanion != null && (bundleWakelockPlusApiCompanion.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & i) == i;
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class Api21Impl {
        private Api21Impl() {
        }
    }

    static class Api30Impl {
        private Api30Impl() {
        }

        public static void IsEnabledMessageCompanion(AccessibilityNodeInfo accessibilityNodeInfo, CharSequence charSequence) {
            accessibilityNodeInfo.setStateDescription(charSequence);
        }

        public static CharSequence IsEnabledMessage(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getStateDescription();
        }
    }

    static class Api33Impl {
        private Api33Impl() {
        }

        public static boolean IsEnabledMessage(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.isTextSelectable();
        }

        public static String IsEnabledMessageCompanion(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getUniqueId();
        }
    }

    static class Api34Impl {
        private Api34Impl() {
        }

        public static boolean IsEnabledMessage(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.isAccessibilityDataSensitive();
        }

        public static CharSequence ColorUtils(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getContainerTitle();
        }

        public static void IsEnabledMessage(AccessibilityNodeInfo accessibilityNodeInfo, Rect rect) {
            accessibilityNodeInfo.getBoundsInWindow(rect);
        }

        public static AccessibilityNodeInfo.AccessibilityAction IsEnabledMessage() {
            return AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_IN_DIRECTION;
        }
    }

    public AccessibilityNodeInfo IPostMessageServiceStub() {
        return this.IsEnabledMessage;
    }

    static String ColorUtilsCompanion(int i) {
        if (i == 1) {
            return "ACTION_FOCUS";
        }
        if (i == 2) {
            return "ACTION_CLEAR_FOCUS";
        }
        switch (i) {
            case 4:
                return "ACTION_SELECT";
            case 8:
                return "ACTION_CLEAR_SELECTION";
            case 16:
                return "ACTION_CLICK";
            case 32:
                return "ACTION_LONG_CLICK";
            case 64:
                return "ACTION_ACCESSIBILITY_FOCUS";
            case 128:
                return "ACTION_CLEAR_ACCESSIBILITY_FOCUS";
            case 256:
                return "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
            case 512:
                return "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
            case 1024:
                return "ACTION_NEXT_HTML_ELEMENT";
            case 2048:
                return "ACTION_PREVIOUS_HTML_ELEMENT";
            case 4096:
                return "ACTION_SCROLL_FORWARD";
            case 8192:
                return "ACTION_SCROLL_BACKWARD";
            case 16384:
                return "ACTION_COPY";
            case 32768:
                return "ACTION_PASTE";
            case C.DEFAULT_BUFFER_SEGMENT_SIZE /* 65536 */:
                return "ACTION_CUT";
            case 131072:
                return "ACTION_SET_SELECTION";
            case 262144:
                return "ACTION_EXPAND";
            case 524288:
                return "ACTION_COLLAPSE";
            case 2097152:
                return "ACTION_SET_TEXT";
            case R.id.accessibilityActionMoveWindow:
                return "ACTION_MOVE_WINDOW";
            case R.id.accessibilityActionScrollInDirection:
                return "ACTION_SCROLL_IN_DIRECTION";
            default:
                switch (i) {
                    case R.id.accessibilityActionShowOnScreen:
                        return "ACTION_SHOW_ON_SCREEN";
                    case R.id.accessibilityActionScrollToPosition:
                        return "ACTION_SCROLL_TO_POSITION";
                    case R.id.accessibilityActionScrollUp:
                        return "ACTION_SCROLL_UP";
                    case R.id.accessibilityActionScrollLeft:
                        return "ACTION_SCROLL_LEFT";
                    case R.id.accessibilityActionScrollDown:
                        return "ACTION_SCROLL_DOWN";
                    case R.id.accessibilityActionScrollRight:
                        return "ACTION_SCROLL_RIGHT";
                    case R.id.accessibilityActionContextClick:
                        return "ACTION_CONTEXT_CLICK";
                    case R.id.accessibilityActionSetProgress:
                        return "ACTION_SET_PROGRESS";
                    default:
                        switch (i) {
                            case R.id.accessibilityActionShowTooltip:
                                return "ACTION_SHOW_TOOLTIP";
                            case R.id.accessibilityActionHideTooltip:
                                return "ACTION_HIDE_TOOLTIP";
                            case R.id.accessibilityActionPageUp:
                                return "ACTION_PAGE_UP";
                            case R.id.accessibilityActionPageDown:
                                return "ACTION_PAGE_DOWN";
                            case R.id.accessibilityActionPageLeft:
                                return "ACTION_PAGE_LEFT";
                            case R.id.accessibilityActionPageRight:
                                return "ACTION_PAGE_RIGHT";
                            case R.id.accessibilityActionPressAndHold:
                                return "ACTION_PRESS_AND_HOLD";
                            default:
                                switch (i) {
                                    case R.id.accessibilityActionImeEnter:
                                        return "ACTION_IME_ENTER";
                                    case R.id.accessibilityActionDragStart:
                                        return "ACTION_DRAG_START";
                                    case R.id.accessibilityActionDragDrop:
                                        return "ACTION_DRAG_DROP";
                                    case R.id.accessibilityActionDragCancel:
                                        return "ACTION_DRAG_CANCEL";
                                    default:
                                        return "ACTION_UNKNOWN";
                                }
                        }
                }
        }
    }
}
