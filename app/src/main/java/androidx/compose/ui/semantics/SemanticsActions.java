package androidx.compose.ui.semantics;

import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextLayoutResult;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R)\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00050\u00048\u0007¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR,\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\t\u001a\u0004\b\f\u0010\u000bR,\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\t\u001a\u0004\b\b\u0010\u000bR&\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\t\u001a\u0004\b\r\u0010\u000bR,\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\t\u001a\u0004\b\u0011\u0010\u000bR,\u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\t\u001a\u0004\b\u0013\u0010\u000bR,\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\t\u001a\u0004\b\u0014\u0010\u000bR8\u0010\u0015\u001a \u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0012\u0004\u0012\u00020\u00070\u00160\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\t\u001a\u0004\b\u0012\u0010\u000bR2\u0010\u0010\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00070\u00160\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\t\u001a\u0004\b\u0015\u0010\u000bR,\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\t\u001a\u0004\b\u0010\u0010\u000bR,\u0010\u001b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\t\u001a\u0004\b\u001d\u0010\u000bR,\u0010\u001d\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\t\u001a\u0004\b\u001c\u0010\u000bR,\u0010\u001c\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\t\u001a\u0004\b\u001e\u0010\u000bR,\u0010\u001a\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010\t\u001a\u0004\b\u001a\u0010\u000bR,\u0010\u001e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b \u0010\t\u001a\u0004\b\u001b\u0010\u000bR,\u0010!\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\t\u001a\u0004\b\"\u0010\u000bR,\u0010\"\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010\t\u001a\u0004\b \u0010\u000bR,\u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010\t\u001a\u0004\b\u001f\u0010\u000bRB\u0010 \u001a*\u0012&\u0012$\u0012 \u0012\u001e\u0012\t\u0012\u00070%¢\u0006\u0002\b&\u0012\t\u0012\u00070%¢\u0006\u0002\b&\u0012\u0004\u0012\u00020\u00070$0\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010\t\u001a\u0004\b!\u0010\u000bR2\u0010\u001f\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u00070\u00160\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010\t\u001a\u0004\b#\u0010\u000bR7\u0010+\u001a\u001f\u0012\u001b\u0012\u0019\u0012\u0015\u0012\u0013\u0012\t\u0012\u00070%¢\u0006\u0002\b&\u0012\u0004\u0012\u00020\u00070\u00160\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b*\u0010\t\u001a\u0004\b)\u0010\u000bR>\u0010)\u001a&\u0012\"\u0012 \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070,0\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b-\u0010\t\u001a\u0004\b-\u0010\u000bR2\u0010-\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00070\u00160\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010\t\u001a\u0004\b'\u0010\u000bR2\u0010'\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00070\u00160\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b.\u0010\t\u001a\u0004\b*\u0010\u000bR2\u0010*\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00160\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b/\u0010\t\u001a\u0004\b+\u0010\u000b"}, d2 = {"Landroidx/compose/ui/semantics/SemanticsActions;", "", "<init>", "()V", "Landroidx/compose/ui/semantics/SemanticsPropertyKey;", "Landroidx/compose/ui/semantics/AccessibilityAction;", "Lkotlin/Function0;", "", "ColorUtils", "Landroidx/compose/ui/semantics/SemanticsPropertyKey;", "ColorUtilsCompanion", "()Landroidx/compose/ui/semantics/SemanticsPropertyKey;", "IsEnabledMessageCompanion", "FlutterError", "", "Landroidx/compose/ui/semantics/CustomAccessibilityAction;", "ToggleMessageCompanion", "IsEnabledMessage", "WakelockPlusApi", "ToggleMessage", "WakelockPlusApiCompanion", "Messages_gKt", "Lkotlin/Function1;", "", "Landroidx/compose/ui/text/TextLayoutResult;", "Landroidx/compose/ui/text/AnnotatedString;", "WakelockPlusApiCodec", "WakelockPlusApiCompanionExternalSyntheticLambda1", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCompanioncodec2", "ArtificialStackFrames", "ICustomTabsCallbackDefault", "_BOUNDARY", "CoroutineDebuggingKt", "ICustomTabsCallback", "_CREATION", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "ICustomTabsCallback_Parcel", "", "ICustomTabsServiceDefault", "ICustomTabsService", "ICustomTabsCallbackStub", "Lkotlin/Function3;", "ICustomTabsCallbackStubProxy", "ICustomTabsServiceStub", "IEngagementSignalsCallbackDefault"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SemanticsActions {
    public static final SemanticsActions INSTANCE = new SemanticsActions();

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private static final SemanticsPropertyKey<AccessibilityAction<Function1<List<TextLayoutResult>, Boolean>>> Messages_gKt = SemanticsPropertiesKt.IsEnabledMessage("GetTextLayoutResult", new Function2<AccessibilityAction<T>, AccessibilityAction<T>, AccessibilityAction<T>>() { // from class: androidx.compose.ui.semantics.SemanticsPropertiesKt$ActionPropertyKey$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
        public final AccessibilityAction<T> invoke(AccessibilityAction<T> accessibilityAction, AccessibilityAction<T> accessibilityAction2) {
            String isEnabledMessageCompanion;
            Function functionColorUtils;
            if (accessibilityAction == null || (isEnabledMessageCompanion = accessibilityAction.getIsEnabledMessageCompanion()) == null) {
                isEnabledMessageCompanion = accessibilityAction2.getIsEnabledMessageCompanion();
            }
            if (accessibilityAction == null || (functionColorUtils = accessibilityAction.ColorUtils()) == null) {
                functionColorUtils = accessibilityAction2.ColorUtils();
            }
            return new AccessibilityAction<>(isEnabledMessageCompanion, functionColorUtils);
        }
    });

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private static final SemanticsPropertyKey<AccessibilityAction<Function0<Boolean>>> WakelockPlusApi = SemanticsPropertiesKt.IsEnabledMessage("OnClick", new Function2<AccessibilityAction<T>, AccessibilityAction<T>, AccessibilityAction<T>>() { // from class: androidx.compose.ui.semantics.SemanticsPropertiesKt$ActionPropertyKey$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
        public final AccessibilityAction<T> invoke(AccessibilityAction<T> accessibilityAction, AccessibilityAction<T> accessibilityAction2) {
            String isEnabledMessageCompanion;
            Function functionColorUtils;
            if (accessibilityAction == null || (isEnabledMessageCompanion = accessibilityAction.getIsEnabledMessageCompanion()) == null) {
                isEnabledMessageCompanion = accessibilityAction2.getIsEnabledMessageCompanion();
            }
            if (accessibilityAction == null || (functionColorUtils = accessibilityAction.ColorUtils()) == null) {
                functionColorUtils = accessibilityAction2.ColorUtils();
            }
            return new AccessibilityAction<>(isEnabledMessageCompanion, functionColorUtils);
        }
    });
    private static final SemanticsPropertyKey<AccessibilityAction<Function0<Boolean>>> WakelockPlusApiCompanioncodec2 = SemanticsPropertiesKt.IsEnabledMessage("OnLongClick", new Function2<AccessibilityAction<T>, AccessibilityAction<T>, AccessibilityAction<T>>() { // from class: androidx.compose.ui.semantics.SemanticsPropertiesKt$ActionPropertyKey$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
        public final AccessibilityAction<T> invoke(AccessibilityAction<T> accessibilityAction, AccessibilityAction<T> accessibilityAction2) {
            String isEnabledMessageCompanion;
            Function functionColorUtils;
            if (accessibilityAction == null || (isEnabledMessageCompanion = accessibilityAction.getIsEnabledMessageCompanion()) == null) {
                isEnabledMessageCompanion = accessibilityAction2.getIsEnabledMessageCompanion();
            }
            if (accessibilityAction == null || (functionColorUtils = accessibilityAction.ColorUtils()) == null) {
                functionColorUtils = accessibilityAction2.ColorUtils();
            }
            return new AccessibilityAction<>(isEnabledMessageCompanion, functionColorUtils);
        }
    });

    /* JADX INFO: renamed from: ICustomTabsCallback_Parcel, reason: from kotlin metadata */
    private static final SemanticsPropertyKey<AccessibilityAction<Function2<Float, Float, Boolean>>> _BOUNDARY = SemanticsPropertiesKt.IsEnabledMessage("ScrollBy", new Function2<AccessibilityAction<T>, AccessibilityAction<T>, AccessibilityAction<T>>() { // from class: androidx.compose.ui.semantics.SemanticsPropertiesKt$ActionPropertyKey$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
        public final AccessibilityAction<T> invoke(AccessibilityAction<T> accessibilityAction, AccessibilityAction<T> accessibilityAction2) {
            String isEnabledMessageCompanion;
            Function functionColorUtils;
            if (accessibilityAction == null || (isEnabledMessageCompanion = accessibilityAction.getIsEnabledMessageCompanion()) == null) {
                isEnabledMessageCompanion = accessibilityAction2.getIsEnabledMessageCompanion();
            }
            if (accessibilityAction == null || (functionColorUtils = accessibilityAction.ColorUtils()) == null) {
                functionColorUtils = accessibilityAction2.ColorUtils();
            }
            return new AccessibilityAction<>(isEnabledMessageCompanion, functionColorUtils);
        }
    });

    /* JADX INFO: renamed from: ICustomTabsServiceDefault, reason: from kotlin metadata */
    private static final SemanticsPropertyKey<AccessibilityAction<Function1<Integer, Boolean>>> ICustomTabsCallbackDefault = SemanticsPropertiesKt.IsEnabledMessage("ScrollToIndex", new Function2<AccessibilityAction<T>, AccessibilityAction<T>, AccessibilityAction<T>>() { // from class: androidx.compose.ui.semantics.SemanticsPropertiesKt$ActionPropertyKey$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
        public final AccessibilityAction<T> invoke(AccessibilityAction<T> accessibilityAction, AccessibilityAction<T> accessibilityAction2) {
            String isEnabledMessageCompanion;
            Function functionColorUtils;
            if (accessibilityAction == null || (isEnabledMessageCompanion = accessibilityAction.getIsEnabledMessageCompanion()) == null) {
                isEnabledMessageCompanion = accessibilityAction2.getIsEnabledMessageCompanion();
            }
            if (accessibilityAction == null || (functionColorUtils = accessibilityAction.ColorUtils()) == null) {
                functionColorUtils = accessibilityAction2.ColorUtils();
            }
            return new AccessibilityAction<>(isEnabledMessageCompanion, functionColorUtils);
        }
    });

    /* JADX INFO: renamed from: ICustomTabsService, reason: from kotlin metadata */
    private static final SemanticsPropertyKey<AccessibilityAction<Function1<Float, Boolean>>> ICustomTabsCallbackStub = SemanticsPropertiesKt.IsEnabledMessage("SetProgress", new Function2<AccessibilityAction<T>, AccessibilityAction<T>, AccessibilityAction<T>>() { // from class: androidx.compose.ui.semantics.SemanticsPropertiesKt$ActionPropertyKey$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
        public final AccessibilityAction<T> invoke(AccessibilityAction<T> accessibilityAction, AccessibilityAction<T> accessibilityAction2) {
            String isEnabledMessageCompanion;
            Function functionColorUtils;
            if (accessibilityAction == null || (isEnabledMessageCompanion = accessibilityAction.getIsEnabledMessageCompanion()) == null) {
                isEnabledMessageCompanion = accessibilityAction2.getIsEnabledMessageCompanion();
            }
            if (accessibilityAction == null || (functionColorUtils = accessibilityAction.ColorUtils()) == null) {
                functionColorUtils = accessibilityAction2.ColorUtils();
            }
            return new AccessibilityAction<>(isEnabledMessageCompanion, functionColorUtils);
        }
    });

    /* JADX INFO: renamed from: ICustomTabsCallbackStubProxy, reason: from kotlin metadata */
    private static final SemanticsPropertyKey<AccessibilityAction<Function3<Integer, Integer, Boolean, Boolean>>> ICustomTabsServiceDefault = SemanticsPropertiesKt.IsEnabledMessage("SetSelection", new Function2<AccessibilityAction<T>, AccessibilityAction<T>, AccessibilityAction<T>>() { // from class: androidx.compose.ui.semantics.SemanticsPropertiesKt$ActionPropertyKey$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
        public final AccessibilityAction<T> invoke(AccessibilityAction<T> accessibilityAction, AccessibilityAction<T> accessibilityAction2) {
            String isEnabledMessageCompanion;
            Function functionColorUtils;
            if (accessibilityAction == null || (isEnabledMessageCompanion = accessibilityAction.getIsEnabledMessageCompanion()) == null) {
                isEnabledMessageCompanion = accessibilityAction2.getIsEnabledMessageCompanion();
            }
            if (accessibilityAction == null || (functionColorUtils = accessibilityAction.ColorUtils()) == null) {
                functionColorUtils = accessibilityAction2.ColorUtils();
            }
            return new AccessibilityAction<>(isEnabledMessageCompanion, functionColorUtils);
        }
    });

    /* JADX INFO: renamed from: ICustomTabsCallbackStub, reason: from kotlin metadata */
    private static final SemanticsPropertyKey<AccessibilityAction<Function1<AnnotatedString, Boolean>>> ICustomTabsCallbackStubProxy = SemanticsPropertiesKt.IsEnabledMessage("SetText", new Function2<AccessibilityAction<T>, AccessibilityAction<T>, AccessibilityAction<T>>() { // from class: androidx.compose.ui.semantics.SemanticsPropertiesKt$ActionPropertyKey$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
        public final AccessibilityAction<T> invoke(AccessibilityAction<T> accessibilityAction, AccessibilityAction<T> accessibilityAction2) {
            String isEnabledMessageCompanion;
            Function functionColorUtils;
            if (accessibilityAction == null || (isEnabledMessageCompanion = accessibilityAction.getIsEnabledMessageCompanion()) == null) {
                isEnabledMessageCompanion = accessibilityAction2.getIsEnabledMessageCompanion();
            }
            if (accessibilityAction == null || (functionColorUtils = accessibilityAction.ColorUtils()) == null) {
                functionColorUtils = accessibilityAction2.ColorUtils();
            }
            return new AccessibilityAction<>(isEnabledMessageCompanion, functionColorUtils);
        }
    });

    /* JADX INFO: renamed from: ICustomTabsServiceStub, reason: from kotlin metadata */
    private static final SemanticsPropertyKey<AccessibilityAction<Function1<AnnotatedString, Boolean>>> ICustomTabsCallback_Parcel = SemanticsPropertiesKt.IsEnabledMessage("SetTextSubstitution", new Function2<AccessibilityAction<T>, AccessibilityAction<T>, AccessibilityAction<T>>() { // from class: androidx.compose.ui.semantics.SemanticsPropertiesKt$ActionPropertyKey$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
        public final AccessibilityAction<T> invoke(AccessibilityAction<T> accessibilityAction, AccessibilityAction<T> accessibilityAction2) {
            String isEnabledMessageCompanion;
            Function functionColorUtils;
            if (accessibilityAction == null || (isEnabledMessageCompanion = accessibilityAction.getIsEnabledMessageCompanion()) == null) {
                isEnabledMessageCompanion = accessibilityAction2.getIsEnabledMessageCompanion();
            }
            if (accessibilityAction == null || (functionColorUtils = accessibilityAction.ColorUtils()) == null) {
                functionColorUtils = accessibilityAction2.ColorUtils();
            }
            return new AccessibilityAction<>(isEnabledMessageCompanion, functionColorUtils);
        }
    });

    /* JADX INFO: renamed from: IEngagementSignalsCallbackDefault, reason: from kotlin metadata */
    private static final SemanticsPropertyKey<AccessibilityAction<Function1<Boolean, Boolean>>> ICustomTabsService = SemanticsPropertiesKt.IsEnabledMessage("ShowTextSubstitution", new Function2<AccessibilityAction<T>, AccessibilityAction<T>, AccessibilityAction<T>>() { // from class: androidx.compose.ui.semantics.SemanticsPropertiesKt$ActionPropertyKey$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
        public final AccessibilityAction<T> invoke(AccessibilityAction<T> accessibilityAction, AccessibilityAction<T> accessibilityAction2) {
            String isEnabledMessageCompanion;
            Function functionColorUtils;
            if (accessibilityAction == null || (isEnabledMessageCompanion = accessibilityAction.getIsEnabledMessageCompanion()) == null) {
                isEnabledMessageCompanion = accessibilityAction2.getIsEnabledMessageCompanion();
            }
            if (accessibilityAction == null || (functionColorUtils = accessibilityAction.ColorUtils()) == null) {
                functionColorUtils = accessibilityAction2.ColorUtils();
            }
            return new AccessibilityAction<>(isEnabledMessageCompanion, functionColorUtils);
        }
    });
    private static final SemanticsPropertyKey<AccessibilityAction<Function0<Boolean>>> ColorUtils = SemanticsPropertiesKt.IsEnabledMessage("ClearTextSubstitution", new Function2<AccessibilityAction<T>, AccessibilityAction<T>, AccessibilityAction<T>>() { // from class: androidx.compose.ui.semantics.SemanticsPropertiesKt$ActionPropertyKey$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
        public final AccessibilityAction<T> invoke(AccessibilityAction<T> accessibilityAction, AccessibilityAction<T> accessibilityAction2) {
            String isEnabledMessageCompanion;
            Function functionColorUtils;
            if (accessibilityAction == null || (isEnabledMessageCompanion = accessibilityAction.getIsEnabledMessageCompanion()) == null) {
                isEnabledMessageCompanion = accessibilityAction2.getIsEnabledMessageCompanion();
            }
            if (accessibilityAction == null || (functionColorUtils = accessibilityAction.ColorUtils()) == null) {
                functionColorUtils = accessibilityAction2.ColorUtils();
            }
            return new AccessibilityAction<>(isEnabledMessageCompanion, functionColorUtils);
        }
    });

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private static final SemanticsPropertyKey<AccessibilityAction<Function1<AnnotatedString, Boolean>>> ToggleMessageCompanion = SemanticsPropertiesKt.IsEnabledMessage("InsertTextAtCursor", new Function2<AccessibilityAction<T>, AccessibilityAction<T>, AccessibilityAction<T>>() { // from class: androidx.compose.ui.semantics.SemanticsPropertiesKt$ActionPropertyKey$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
        public final AccessibilityAction<T> invoke(AccessibilityAction<T> accessibilityAction, AccessibilityAction<T> accessibilityAction2) {
            String isEnabledMessageCompanion;
            Function functionColorUtils;
            if (accessibilityAction == null || (isEnabledMessageCompanion = accessibilityAction.getIsEnabledMessageCompanion()) == null) {
                isEnabledMessageCompanion = accessibilityAction2.getIsEnabledMessageCompanion();
            }
            if (accessibilityAction == null || (functionColorUtils = accessibilityAction.ColorUtils()) == null) {
                functionColorUtils = accessibilityAction2.ColorUtils();
            }
            return new AccessibilityAction<>(isEnabledMessageCompanion, functionColorUtils);
        }
    });

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private static final SemanticsPropertyKey<AccessibilityAction<Function0<Boolean>>> WakelockPlusApiCompanionExternalSyntheticLambda1 = SemanticsPropertiesKt.IsEnabledMessage("PerformImeAction", new Function2<AccessibilityAction<T>, AccessibilityAction<T>, AccessibilityAction<T>>() { // from class: androidx.compose.ui.semantics.SemanticsPropertiesKt$ActionPropertyKey$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
        public final AccessibilityAction<T> invoke(AccessibilityAction<T> accessibilityAction, AccessibilityAction<T> accessibilityAction2) {
            String isEnabledMessageCompanion;
            Function functionColorUtils;
            if (accessibilityAction == null || (isEnabledMessageCompanion = accessibilityAction.getIsEnabledMessageCompanion()) == null) {
                isEnabledMessageCompanion = accessibilityAction2.getIsEnabledMessageCompanion();
            }
            if (accessibilityAction == null || (functionColorUtils = accessibilityAction.ColorUtils()) == null) {
                functionColorUtils = accessibilityAction2.ColorUtils();
            }
            return new AccessibilityAction<>(isEnabledMessageCompanion, functionColorUtils);
        }
    });
    private static final SemanticsPropertyKey<AccessibilityAction<Function0<Boolean>>> FlutterError = SemanticsPropertiesKt.IsEnabledMessage("CopyText", new Function2<AccessibilityAction<T>, AccessibilityAction<T>, AccessibilityAction<T>>() { // from class: androidx.compose.ui.semantics.SemanticsPropertiesKt$ActionPropertyKey$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
        public final AccessibilityAction<T> invoke(AccessibilityAction<T> accessibilityAction, AccessibilityAction<T> accessibilityAction2) {
            String isEnabledMessageCompanion;
            Function functionColorUtils;
            if (accessibilityAction == null || (isEnabledMessageCompanion = accessibilityAction.getIsEnabledMessageCompanion()) == null) {
                isEnabledMessageCompanion = accessibilityAction2.getIsEnabledMessageCompanion();
            }
            if (accessibilityAction == null || (functionColorUtils = accessibilityAction.ColorUtils()) == null) {
                functionColorUtils = accessibilityAction2.ColorUtils();
            }
            return new AccessibilityAction<>(isEnabledMessageCompanion, functionColorUtils);
        }
    });

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private static final SemanticsPropertyKey<AccessibilityAction<Function0<Boolean>>> IsEnabledMessageCompanion = SemanticsPropertiesKt.IsEnabledMessage("CutText", new Function2<AccessibilityAction<T>, AccessibilityAction<T>, AccessibilityAction<T>>() { // from class: androidx.compose.ui.semantics.SemanticsPropertiesKt$ActionPropertyKey$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
        public final AccessibilityAction<T> invoke(AccessibilityAction<T> accessibilityAction, AccessibilityAction<T> accessibilityAction2) {
            String isEnabledMessageCompanion;
            Function functionColorUtils;
            if (accessibilityAction == null || (isEnabledMessageCompanion = accessibilityAction.getIsEnabledMessageCompanion()) == null) {
                isEnabledMessageCompanion = accessibilityAction2.getIsEnabledMessageCompanion();
            }
            if (accessibilityAction == null || (functionColorUtils = accessibilityAction.ColorUtils()) == null) {
                functionColorUtils = accessibilityAction2.ColorUtils();
            }
            return new AccessibilityAction<>(isEnabledMessageCompanion, functionColorUtils);
        }
    });

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    private static final SemanticsPropertyKey<AccessibilityAction<Function0<Boolean>>> ICustomTabsCallback = SemanticsPropertiesKt.IsEnabledMessage("PasteText", new Function2<AccessibilityAction<T>, AccessibilityAction<T>, AccessibilityAction<T>>() { // from class: androidx.compose.ui.semantics.SemanticsPropertiesKt$ActionPropertyKey$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
        public final AccessibilityAction<T> invoke(AccessibilityAction<T> accessibilityAction, AccessibilityAction<T> accessibilityAction2) {
            String isEnabledMessageCompanion;
            Function functionColorUtils;
            if (accessibilityAction == null || (isEnabledMessageCompanion = accessibilityAction.getIsEnabledMessageCompanion()) == null) {
                isEnabledMessageCompanion = accessibilityAction2.getIsEnabledMessageCompanion();
            }
            if (accessibilityAction == null || (functionColorUtils = accessibilityAction.ColorUtils()) == null) {
                functionColorUtils = accessibilityAction2.ColorUtils();
            }
            return new AccessibilityAction<>(isEnabledMessageCompanion, functionColorUtils);
        }
    });

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private static final SemanticsPropertyKey<AccessibilityAction<Function0<Boolean>>> ToggleMessage = SemanticsPropertiesKt.IsEnabledMessage("Expand", new Function2<AccessibilityAction<T>, AccessibilityAction<T>, AccessibilityAction<T>>() { // from class: androidx.compose.ui.semantics.SemanticsPropertiesKt$ActionPropertyKey$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
        public final AccessibilityAction<T> invoke(AccessibilityAction<T> accessibilityAction, AccessibilityAction<T> accessibilityAction2) {
            String isEnabledMessageCompanion;
            Function functionColorUtils;
            if (accessibilityAction == null || (isEnabledMessageCompanion = accessibilityAction.getIsEnabledMessageCompanion()) == null) {
                isEnabledMessageCompanion = accessibilityAction2.getIsEnabledMessageCompanion();
            }
            if (accessibilityAction == null || (functionColorUtils = accessibilityAction.ColorUtils()) == null) {
                functionColorUtils = accessibilityAction2.ColorUtils();
            }
            return new AccessibilityAction<>(isEnabledMessageCompanion, functionColorUtils);
        }
    });
    private static final SemanticsPropertyKey<AccessibilityAction<Function0<Boolean>>> ColorUtilsCompanion = SemanticsPropertiesKt.IsEnabledMessage("Collapse", new Function2<AccessibilityAction<T>, AccessibilityAction<T>, AccessibilityAction<T>>() { // from class: androidx.compose.ui.semantics.SemanticsPropertiesKt$ActionPropertyKey$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
        public final AccessibilityAction<T> invoke(AccessibilityAction<T> accessibilityAction, AccessibilityAction<T> accessibilityAction2) {
            String isEnabledMessageCompanion;
            Function functionColorUtils;
            if (accessibilityAction == null || (isEnabledMessageCompanion = accessibilityAction.getIsEnabledMessageCompanion()) == null) {
                isEnabledMessageCompanion = accessibilityAction2.getIsEnabledMessageCompanion();
            }
            if (accessibilityAction == null || (functionColorUtils = accessibilityAction.ColorUtils()) == null) {
                functionColorUtils = accessibilityAction2.ColorUtils();
            }
            return new AccessibilityAction<>(isEnabledMessageCompanion, functionColorUtils);
        }
    });

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private static final SemanticsPropertyKey<AccessibilityAction<Function0<Boolean>>> WakelockPlusApiCompanion = SemanticsPropertiesKt.IsEnabledMessage("Dismiss", new Function2<AccessibilityAction<T>, AccessibilityAction<T>, AccessibilityAction<T>>() { // from class: androidx.compose.ui.semantics.SemanticsPropertiesKt$ActionPropertyKey$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
        public final AccessibilityAction<T> invoke(AccessibilityAction<T> accessibilityAction, AccessibilityAction<T> accessibilityAction2) {
            String isEnabledMessageCompanion;
            Function functionColorUtils;
            if (accessibilityAction == null || (isEnabledMessageCompanion = accessibilityAction.getIsEnabledMessageCompanion()) == null) {
                isEnabledMessageCompanion = accessibilityAction2.getIsEnabledMessageCompanion();
            }
            if (accessibilityAction == null || (functionColorUtils = accessibilityAction.ColorUtils()) == null) {
                functionColorUtils = accessibilityAction2.ColorUtils();
            }
            return new AccessibilityAction<>(isEnabledMessageCompanion, functionColorUtils);
        }
    });

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private static final SemanticsPropertyKey<AccessibilityAction<Function0<Boolean>>> _CREATION = SemanticsPropertiesKt.IsEnabledMessage("RequestFocus", new Function2<AccessibilityAction<T>, AccessibilityAction<T>, AccessibilityAction<T>>() { // from class: androidx.compose.ui.semantics.SemanticsPropertiesKt$ActionPropertyKey$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
        public final AccessibilityAction<T> invoke(AccessibilityAction<T> accessibilityAction, AccessibilityAction<T> accessibilityAction2) {
            String isEnabledMessageCompanion;
            Function functionColorUtils;
            if (accessibilityAction == null || (isEnabledMessageCompanion = accessibilityAction.getIsEnabledMessageCompanion()) == null) {
                isEnabledMessageCompanion = accessibilityAction2.getIsEnabledMessageCompanion();
            }
            if (accessibilityAction == null || (functionColorUtils = accessibilityAction.ColorUtils()) == null) {
                functionColorUtils = accessibilityAction2.ColorUtils();
            }
            return new AccessibilityAction<>(isEnabledMessageCompanion, functionColorUtils);
        }
    });

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private static final SemanticsPropertyKey<List<CustomAccessibilityAction>> IsEnabledMessage = SemanticsPropertiesKt.IsEnabledMessageCompanion("CustomActions");
    private static final SemanticsPropertyKey<AccessibilityAction<Function0<Boolean>>> CoroutineDebuggingKt = SemanticsPropertiesKt.IsEnabledMessage("PageUp", new Function2<AccessibilityAction<T>, AccessibilityAction<T>, AccessibilityAction<T>>() { // from class: androidx.compose.ui.semantics.SemanticsPropertiesKt$ActionPropertyKey$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
        public final AccessibilityAction<T> invoke(AccessibilityAction<T> accessibilityAction, AccessibilityAction<T> accessibilityAction2) {
            String isEnabledMessageCompanion;
            Function functionColorUtils;
            if (accessibilityAction == null || (isEnabledMessageCompanion = accessibilityAction.getIsEnabledMessageCompanion()) == null) {
                isEnabledMessageCompanion = accessibilityAction2.getIsEnabledMessageCompanion();
            }
            if (accessibilityAction == null || (functionColorUtils = accessibilityAction.ColorUtils()) == null) {
                functionColorUtils = accessibilityAction2.ColorUtils();
            }
            return new AccessibilityAction<>(isEnabledMessageCompanion, functionColorUtils);
        }
    });

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private static final SemanticsPropertyKey<AccessibilityAction<Function0<Boolean>>> WakelockPlusApiCodec = SemanticsPropertiesKt.IsEnabledMessage("PageLeft", new Function2<AccessibilityAction<T>, AccessibilityAction<T>, AccessibilityAction<T>>() { // from class: androidx.compose.ui.semantics.SemanticsPropertiesKt$ActionPropertyKey$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
        public final AccessibilityAction<T> invoke(AccessibilityAction<T> accessibilityAction, AccessibilityAction<T> accessibilityAction2) {
            String isEnabledMessageCompanion;
            Function functionColorUtils;
            if (accessibilityAction == null || (isEnabledMessageCompanion = accessibilityAction.getIsEnabledMessageCompanion()) == null) {
                isEnabledMessageCompanion = accessibilityAction2.getIsEnabledMessageCompanion();
            }
            if (accessibilityAction == null || (functionColorUtils = accessibilityAction.ColorUtils()) == null) {
                functionColorUtils = accessibilityAction2.ColorUtils();
            }
            return new AccessibilityAction<>(isEnabledMessageCompanion, functionColorUtils);
        }
    });

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private static final SemanticsPropertyKey<AccessibilityAction<Function0<Boolean>>> WakelockPlusApiCompanionExternalSyntheticLambda0 = SemanticsPropertiesKt.IsEnabledMessage("PageDown", new Function2<AccessibilityAction<T>, AccessibilityAction<T>, AccessibilityAction<T>>() { // from class: androidx.compose.ui.semantics.SemanticsPropertiesKt$ActionPropertyKey$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
        public final AccessibilityAction<T> invoke(AccessibilityAction<T> accessibilityAction, AccessibilityAction<T> accessibilityAction2) {
            String isEnabledMessageCompanion;
            Function functionColorUtils;
            if (accessibilityAction == null || (isEnabledMessageCompanion = accessibilityAction.getIsEnabledMessageCompanion()) == null) {
                isEnabledMessageCompanion = accessibilityAction2.getIsEnabledMessageCompanion();
            }
            if (accessibilityAction == null || (functionColorUtils = accessibilityAction.ColorUtils()) == null) {
                functionColorUtils = accessibilityAction2.ColorUtils();
            }
            return new AccessibilityAction<>(isEnabledMessageCompanion, functionColorUtils);
        }
    });

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private static final SemanticsPropertyKey<AccessibilityAction<Function0<Boolean>>> ArtificialStackFrames = SemanticsPropertiesKt.IsEnabledMessage("PageRight", new Function2<AccessibilityAction<T>, AccessibilityAction<T>, AccessibilityAction<T>>() { // from class: androidx.compose.ui.semantics.SemanticsPropertiesKt$ActionPropertyKey$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
        public final AccessibilityAction<T> invoke(AccessibilityAction<T> accessibilityAction, AccessibilityAction<T> accessibilityAction2) {
            String isEnabledMessageCompanion;
            Function functionColorUtils;
            if (accessibilityAction == null || (isEnabledMessageCompanion = accessibilityAction.getIsEnabledMessageCompanion()) == null) {
                isEnabledMessageCompanion = accessibilityAction2.getIsEnabledMessageCompanion();
            }
            if (accessibilityAction == null || (functionColorUtils = accessibilityAction.ColorUtils()) == null) {
                functionColorUtils = accessibilityAction2.ColorUtils();
            }
            return new AccessibilityAction<>(isEnabledMessageCompanion, functionColorUtils);
        }
    });
    public static final int IsEnabledMessage = 8;

    private SemanticsActions() {
    }

    public static SemanticsPropertyKey<AccessibilityAction<Function1<Boolean, Boolean>>> ICustomTabsCallbackStub() {
        return ICustomTabsService;
    }

    public static SemanticsPropertyKey<AccessibilityAction<Function1<AnnotatedString, Boolean>>> ICustomTabsService() {
        return ICustomTabsCallback_Parcel;
    }

    public static SemanticsPropertyKey<AccessibilityAction<Function1<AnnotatedString, Boolean>>> ICustomTabsCallback_Parcel() {
        return ICustomTabsCallbackStubProxy;
    }

    public static SemanticsPropertyKey<AccessibilityAction<Function3<Integer, Integer, Boolean, Boolean>>> ICustomTabsCallbackStubProxy() {
        return ICustomTabsServiceDefault;
    }

    public static SemanticsPropertyKey<AccessibilityAction<Function1<Float, Boolean>>> ICustomTabsServiceDefault() {
        return ICustomTabsCallbackStub;
    }

    public static SemanticsPropertyKey<AccessibilityAction<Function1<Integer, Boolean>>> _CREATION() {
        return ICustomTabsCallbackDefault;
    }

    public static SemanticsPropertyKey<AccessibilityAction<Function2<Float, Float, Boolean>>> CoroutineDebuggingKt() {
        return _BOUNDARY;
    }

    public static SemanticsPropertyKey<AccessibilityAction<Function0<Boolean>>> ICustomTabsCallbackDefault() {
        return _CREATION;
    }

    public static SemanticsPropertyKey<AccessibilityAction<Function0<Boolean>>> _BOUNDARY() {
        return ICustomTabsCallback;
    }

    public static SemanticsPropertyKey<AccessibilityAction<Function0<Boolean>>> ICustomTabsCallback() {
        return CoroutineDebuggingKt;
    }

    public static SemanticsPropertyKey<AccessibilityAction<Function0<Boolean>>> WakelockPlusApiCompanionExternalSyntheticLambda1() {
        return ArtificialStackFrames;
    }

    public static SemanticsPropertyKey<AccessibilityAction<Function0<Boolean>>> WakelockPlusApiCodec() {
        return WakelockPlusApiCodec;
    }

    public static SemanticsPropertyKey<AccessibilityAction<Function0<Boolean>>> ArtificialStackFrames() {
        return WakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    public static SemanticsPropertyKey<AccessibilityAction<Function0<Boolean>>> WakelockPlusApiCompanionExternalSyntheticLambda0() {
        return WakelockPlusApiCompanioncodec2;
    }

    public static SemanticsPropertyKey<AccessibilityAction<Function0<Boolean>>> WakelockPlusApiCompanioncodec2() {
        return WakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    public static SemanticsPropertyKey<AccessibilityAction<Function0<Boolean>>> ToggleMessageCompanion() {
        return WakelockPlusApi;
    }

    public static SemanticsPropertyKey<AccessibilityAction<Function1<AnnotatedString, Boolean>>> Messages_gKt() {
        return ToggleMessageCompanion;
    }

    public static SemanticsPropertyKey<AccessibilityAction<Function1<List<TextLayoutResult>, Boolean>>> WakelockPlusApi() {
        return Messages_gKt;
    }

    public static SemanticsPropertyKey<AccessibilityAction<Function0<Boolean>>> WakelockPlusApiCompanion() {
        return ToggleMessage;
    }

    public static SemanticsPropertyKey<AccessibilityAction<Function0<Boolean>>> ToggleMessage() {
        return WakelockPlusApiCompanion;
    }

    public static SemanticsPropertyKey<AccessibilityAction<Function0<Boolean>>> IsEnabledMessage() {
        return IsEnabledMessageCompanion;
    }

    public static SemanticsPropertyKey<List<CustomAccessibilityAction>> FlutterError() {
        return IsEnabledMessage;
    }

    public static SemanticsPropertyKey<AccessibilityAction<Function0<Boolean>>> ColorUtils() {
        return FlutterError;
    }

    public static SemanticsPropertyKey<AccessibilityAction<Function0<Boolean>>> IsEnabledMessageCompanion() {
        return ColorUtilsCompanion;
    }

    public static SemanticsPropertyKey<AccessibilityAction<Function0<Boolean>>> ColorUtilsCompanion() {
        return ColorUtils;
    }
}
