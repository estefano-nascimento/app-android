package androidx.compose.ui.semantics;

import androidx.compose.ui.state.ToggleableState;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.ImeAction;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0007\u001a\u0004\b\r\u0010\tR&\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u0010\u0010\tR \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0007\u001a\u0004\b\n\u0010\tR \u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00140\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0007\u001a\u0004\b\u0011\u0010\tR \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0007\u001a\u0004\b\u0006\u0010\tR \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00170\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0007\u001a\u0004\b\u0015\u0010\tR \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00120\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0007\u001a\u0004\b\u0016\u0010\tR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0007\u001a\u0004\b\f\u0010\tR \u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0007\u001a\u0004\b\u0013\u0010\tR,\u0010 \u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u001f0\u001e0\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b \u0010\u0007\u001a\u0004\b\u001d\u0010\tR \u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00120\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\u0007\u001a\u0004\b\u0019\u0010\tR \u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00120\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010\u0007\u001a\u0004\b\u001b\u0010\tR \u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00120\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010\u0007\u001a\u0004\b\u0018\u0010\tR \u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00170\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010\u0007\u001a\u0004\b \u0010\tR \u0010$\u001a\b\u0012\u0004\u0012\u00020\u00170\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010\u0007\u001a\u0004\b#\u0010\tR \u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010\u0007\u001a\u0004\b\"\u0010\tR \u0010!\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b(\u0010\u0007\u001a\u0004\b%\u0010\tR \u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00120\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010\u0007\u001a\u0004\b!\u0010\tR \u0010#\u001a\b\u0012\u0004\u0012\u00020*0\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010\u0007\u001a\u0004\b$\u0010\tR \u0010)\u001a\b\u0012\u0004\u0012\u00020,0\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b'\u0010\tR \u0010'\u001a\b\u0012\u0004\u0012\u00020\u00120\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b-\u0010\u0007\u001a\u0004\b(\u0010\tR \u0010-\u001a\b\u0012\u0004\u0012\u00020\u00170\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b.\u0010\u0007\u001a\u0004\b)\u0010\tR \u0010+\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b/\u0010\u0007\u001a\u0004\b+\u0010\tR \u0010(\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b0\u0010\u0007\u001a\u0004\b-\u0010\tR&\u00101\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u000e0\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0007\u001a\u0004\b.\u0010\tR \u00103\u001a\b\u0012\u0004\u0012\u0002020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b1\u0010\u0007\u001a\u0004\b1\u0010\tR \u0010/\u001a\b\u0012\u0004\u0012\u00020\u00140\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b3\u0010\u0007\u001a\u0004\b/\u0010\tR \u0010.\u001a\b\u0012\u0004\u0012\u0002040\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b5\u0010\u0007\u001a\u0004\b3\u0010\tR \u00100\u001a\b\u0012\u0004\u0012\u0002060\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b7\u0010\u0007\u001a\u0004\b0\u0010\tR \u00105\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b8\u0010\u0007\u001a\u0004\b9\u0010\t"}, d2 = {"Landroidx/compose/ui/semantics/SemanticsProperties;", "", "<init>", "()V", "Landroidx/compose/ui/semantics/SemanticsPropertyKey;", "Landroidx/compose/ui/semantics/CollectionInfo;", "Messages_gKt", "Landroidx/compose/ui/semantics/SemanticsPropertyKey;", "IsEnabledMessage", "()Landroidx/compose/ui/semantics/SemanticsPropertyKey;", "FlutterError", "Landroidx/compose/ui/semantics/CollectionItemInfo;", "WakelockPlusApiCompanion", "ColorUtilsCompanion", "", "", "IsEnabledMessageCompanion", "ColorUtils", "", "ToggleMessageCompanion", "Landroidx/compose/ui/text/AnnotatedString;", "ToggleMessage", "WakelockPlusApi", "", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCompanioncodec2", "Landroidx/compose/ui/semantics/ScrollAxisRange;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Landroidx/compose/ui/text/input/ImeAction;", "WakelockPlusApiCodec", "Lkotlin/Function1;", "", "ArtificialStackFrames", "ICustomTabsCallbackDefault", "_BOUNDARY", "CoroutineDebuggingKt", "_CREATION", "ICustomTabsCallback", "Landroidx/compose/ui/semantics/LiveRegionMode;", "ICustomTabsCallback_Parcel", "ICustomTabsCallbackStub", "ICustomTabsCallbackStubProxy", "Landroidx/compose/ui/semantics/ProgressBarRangeInfo;", "ICustomTabsServiceDefault", "Landroidx/compose/ui/semantics/Role;", "ICustomTabsService", "IEngagementSignalsCallback", "ICustomTabsServiceStub", "ICustomTabsServiceStubProxy", "ICustomTabsService_Parcel", "Landroidx/compose/ui/text/TextRange;", "IEngagementSignalsCallbackDefault", "Landroidx/compose/ui/state/ToggleableState;", "IPostMessageServiceDefault", "", "IPostMessageService", "IEngagementSignalsCallbackStubProxy", "IEngagementSignalsCallbackStub"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SemanticsProperties {
    public static final SemanticsProperties INSTANCE = new SemanticsProperties();

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public static final SemanticsPropertyKey<List<String>> ColorUtils = SemanticsPropertiesKt.IsEnabledMessage("ContentDescription", new Function2<List<? extends String>, List<? extends String>, List<? extends String>>() { // from class: androidx.compose.ui.semantics.SemanticsProperties$ContentDescription$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
        public final List<String> invoke(List<String> list, List<String> list2) {
            List<String> mutableList;
            if (list == null || (mutableList = CollectionsKt.toMutableList((Collection) list)) == null) {
                return list2;
            }
            mutableList.addAll(list2);
            return mutableList;
        }
    });

    /* JADX INFO: renamed from: ICustomTabsServiceStub, reason: from kotlin metadata */
    private static final SemanticsPropertyKey<String> ICustomTabsServiceDefault = SemanticsPropertiesKt.IsEnabledMessageCompanion("StateDescription");

    /* JADX INFO: renamed from: ICustomTabsServiceDefault, reason: from kotlin metadata */
    private static final SemanticsPropertyKey<ProgressBarRangeInfo> CoroutineDebuggingKt = SemanticsPropertiesKt.IsEnabledMessageCompanion("ProgressBarRangeInfo");

    /* JADX INFO: renamed from: ICustomTabsCallbackStub, reason: from kotlin metadata */
    private static final SemanticsPropertyKey<String> ICustomTabsCallbackDefault = SemanticsPropertiesKt.IsEnabledMessage("PaneTitle", new Function2<String, String, String>() { // from class: androidx.compose.ui.semantics.SemanticsProperties$PaneTitle$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
        public final String invoke(String str, String str2) {
            throw new IllegalStateException("merge function called on unmergeable property PaneTitle.");
        }
    });

    /* JADX INFO: renamed from: ICustomTabsService, reason: from kotlin metadata */
    private static final SemanticsPropertyKey<Unit> ICustomTabsCallback_Parcel = SemanticsPropertiesKt.IsEnabledMessageCompanion("SelectableGroup");

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private static final SemanticsPropertyKey<CollectionInfo> FlutterError = SemanticsPropertiesKt.IsEnabledMessageCompanion("CollectionInfo");

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private static final SemanticsPropertyKey<CollectionItemInfo> IsEnabledMessage = SemanticsPropertiesKt.IsEnabledMessageCompanion("CollectionItemInfo");

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private static final SemanticsPropertyKey<Unit> WakelockPlusApiCompanion = SemanticsPropertiesKt.IsEnabledMessageCompanion("Heading");

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private static final SemanticsPropertyKey<Unit> IsEnabledMessageCompanion = SemanticsPropertiesKt.IsEnabledMessageCompanion("Disabled");

    /* JADX INFO: renamed from: ICustomTabsCallback_Parcel, reason: from kotlin metadata */
    private static final SemanticsPropertyKey<LiveRegionMode> ICustomTabsCallback = SemanticsPropertiesKt.IsEnabledMessageCompanion("LiveRegion");

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private static final SemanticsPropertyKey<Boolean> ToggleMessageCompanion = SemanticsPropertiesKt.IsEnabledMessageCompanion("Focused");

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private static final SemanticsPropertyKey<Boolean> _CREATION = SemanticsPropertiesKt.IsEnabledMessageCompanion("IsTraversalGroup");

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private static final SemanticsPropertyKey<Unit> WakelockPlusApiCodec = new SemanticsPropertyKey<>("InvisibleToUser", new Function2<Unit, Unit, Unit>() { // from class: androidx.compose.ui.semantics.SemanticsProperties$InvisibleToUser$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
        public final Unit invoke(Unit unit, Unit unit2) {
            return unit;
        }
    });

    /* JADX INFO: renamed from: IPostMessageService, reason: from kotlin metadata */
    private static final SemanticsPropertyKey<Float> ICustomTabsServiceStubProxy = SemanticsPropertiesKt.IsEnabledMessage("TraversalIndex", new Function2<Float, Float, Float>() { // from class: androidx.compose.ui.semantics.SemanticsProperties$TraversalIndex$1
        public final Float IsEnabledMessage(Float f, float f2) {
            return f;
        }

        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Float invoke(Float f, Float f2) {
            return IsEnabledMessage(f, f2.floatValue());
        }
    });

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private static final SemanticsPropertyKey<ScrollAxisRange> Messages_gKt = SemanticsPropertiesKt.IsEnabledMessageCompanion("HorizontalScrollAxisRange");

    /* JADX INFO: renamed from: IEngagementSignalsCallbackStubProxy, reason: from kotlin metadata */
    private static final SemanticsPropertyKey<ScrollAxisRange> IPostMessageServiceDefault = SemanticsPropertiesKt.IsEnabledMessageCompanion("VerticalScrollAxisRange");

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    private static final SemanticsPropertyKey<Unit> WakelockPlusApiCompanioncodec2 = SemanticsPropertiesKt.IsEnabledMessage("IsPopup", new Function2<Unit, Unit, Unit>() { // from class: androidx.compose.ui.semantics.SemanticsProperties$IsPopup$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
        public final Unit invoke(Unit unit, Unit unit2) {
            throw new IllegalStateException("merge function called on unmergeable property IsPopup. A popup should not be a child of a clickable/focusable node.");
        }
    });

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private static final SemanticsPropertyKey<Unit> WakelockPlusApiCompanionExternalSyntheticLambda0 = SemanticsPropertiesKt.IsEnabledMessage("IsDialog", new Function2<Unit, Unit, Unit>() { // from class: androidx.compose.ui.semantics.SemanticsProperties$IsDialog$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
        public final Unit invoke(Unit unit, Unit unit2) {
            throw new IllegalStateException("merge function called on unmergeable property IsDialog. A dialog should not be a child of a clickable/focusable node.");
        }
    });

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public static final SemanticsPropertyKey<Role> ICustomTabsCallbackStubProxy = SemanticsPropertiesKt.IsEnabledMessage("Role", new Function2<Role, Role, Role>() { // from class: androidx.compose.ui.semantics.SemanticsProperties$Role$1
        public final Role IsEnabledMessage(Role role, int i) {
            return role;
        }

        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Role invoke(Role role, Role role2) {
            return IsEnabledMessage(role, role2.ColorUtilsCompanion);
        }
    });

    /* JADX INFO: renamed from: ICustomTabsServiceStubProxy, reason: from kotlin metadata */
    private static final SemanticsPropertyKey<String> ICustomTabsCallbackStub = new SemanticsPropertyKey<>("TestTag", false, new Function2<String, String, String>() { // from class: androidx.compose.ui.semantics.SemanticsProperties$TestTag$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
        public final String invoke(String str, String str2) {
            return str;
        }
    });

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public static final SemanticsPropertyKey<List<AnnotatedString>> ICustomTabsService_Parcel = SemanticsPropertiesKt.IsEnabledMessage("Text", new Function2<List<? extends AnnotatedString>, List<? extends AnnotatedString>, List<? extends AnnotatedString>>() { // from class: androidx.compose.ui.semantics.SemanticsProperties$Text$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
        public final List<AnnotatedString> invoke(List<AnnotatedString> list, List<AnnotatedString> list2) {
            List<AnnotatedString> mutableList;
            if (list == null || (mutableList = CollectionsKt.toMutableList((Collection) list)) == null) {
                return list2;
            }
            mutableList.addAll(list2);
            return mutableList;
        }
    });

    /* JADX INFO: renamed from: IEngagementSignalsCallbackDefault, reason: from kotlin metadata */
    private static final SemanticsPropertyKey<AnnotatedString> ICustomTabsServiceStub = new SemanticsPropertyKey<>("TextSubstitution", null, 2, null);

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    private static final SemanticsPropertyKey<Boolean> WakelockPlusApiCompanionExternalSyntheticLambda1 = new SemanticsPropertyKey<>("IsShowingTextSubstitution", null, 2, null);

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private static final SemanticsPropertyKey<AnnotatedString> ColorUtilsCompanion = SemanticsPropertiesKt.IsEnabledMessageCompanion("EditableText");

    /* JADX INFO: renamed from: ICustomTabsService_Parcel, reason: from kotlin metadata */
    private static final SemanticsPropertyKey<TextRange> IEngagementSignalsCallbackDefault = SemanticsPropertiesKt.IsEnabledMessageCompanion("TextSelectionRange");

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private static final SemanticsPropertyKey<ImeAction> ToggleMessage = SemanticsPropertiesKt.IsEnabledMessageCompanion("ImeAction");

    /* JADX INFO: renamed from: IEngagementSignalsCallback, reason: from kotlin metadata */
    private static final SemanticsPropertyKey<Boolean> ICustomTabsService = SemanticsPropertiesKt.IsEnabledMessageCompanion("Selected");

    /* JADX INFO: renamed from: IPostMessageServiceDefault, reason: from kotlin metadata */
    private static final SemanticsPropertyKey<ToggleableState> IEngagementSignalsCallback = SemanticsPropertiesKt.IsEnabledMessageCompanion("ToggleableState");

    /* JADX INFO: renamed from: ICustomTabsCallbackStubProxy, reason: from kotlin metadata */
    private static final SemanticsPropertyKey<Unit> _BOUNDARY = SemanticsPropertiesKt.IsEnabledMessageCompanion("Password");
    private static final SemanticsPropertyKey<String> WakelockPlusApi = SemanticsPropertiesKt.IsEnabledMessageCompanion("Error");
    private static final SemanticsPropertyKey<Function1<Object, Integer>> ArtificialStackFrames = new SemanticsPropertyKey<>("IndexForKey", null, 2, null);
    public static final int IsEnabledMessage = 8;

    private SemanticsProperties() {
    }

    public static SemanticsPropertyKey<ScrollAxisRange> IEngagementSignalsCallbackStub() {
        return IPostMessageServiceDefault;
    }

    public static SemanticsPropertyKey<Float> ICustomTabsServiceStubProxy() {
        return ICustomTabsServiceStubProxy;
    }

    public static SemanticsPropertyKey<ToggleableState> IEngagementSignalsCallbackDefault() {
        return IEngagementSignalsCallback;
    }

    public static SemanticsPropertyKey<AnnotatedString> ICustomTabsServiceStub() {
        return ICustomTabsServiceStub;
    }

    public static SemanticsPropertyKey<TextRange> ICustomTabsService_Parcel() {
        return IEngagementSignalsCallbackDefault;
    }

    public final SemanticsPropertyKey<List<AnnotatedString>> IEngagementSignalsCallback() {
        return ICustomTabsService_Parcel;
    }

    public static SemanticsPropertyKey<String> ICustomTabsService() {
        return ICustomTabsCallbackStub;
    }

    public static SemanticsPropertyKey<String> ICustomTabsServiceDefault() {
        return ICustomTabsServiceDefault;
    }

    public static SemanticsPropertyKey<Boolean> ICustomTabsCallbackStubProxy() {
        return ICustomTabsService;
    }

    public static SemanticsPropertyKey<Unit> ICustomTabsCallbackStub() {
        return ICustomTabsCallback_Parcel;
    }

    public final SemanticsPropertyKey<Role> ICustomTabsCallback_Parcel() {
        return ICustomTabsCallbackStubProxy;
    }

    public static SemanticsPropertyKey<ProgressBarRangeInfo> _CREATION() {
        return CoroutineDebuggingKt;
    }

    public static SemanticsPropertyKey<Unit> ICustomTabsCallbackDefault() {
        return _BOUNDARY;
    }

    public static SemanticsPropertyKey<String> ICustomTabsCallback() {
        return ICustomTabsCallbackDefault;
    }

    public static SemanticsPropertyKey<LiveRegionMode> _BOUNDARY() {
        return ICustomTabsCallback;
    }

    public static SemanticsPropertyKey<Boolean> CoroutineDebuggingKt() {
        return _CREATION;
    }

    public static SemanticsPropertyKey<Boolean> ArtificialStackFrames() {
        return WakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    public static SemanticsPropertyKey<Unit> WakelockPlusApiCompanionExternalSyntheticLambda0() {
        return WakelockPlusApiCompanioncodec2;
    }

    public static SemanticsPropertyKey<Unit> WakelockPlusApiCompanionExternalSyntheticLambda1() {
        return WakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    public static SemanticsPropertyKey<Unit> WakelockPlusApiCompanioncodec2() {
        return WakelockPlusApiCodec;
    }

    public static SemanticsPropertyKey<Function1<Object, Integer>> WakelockPlusApiCodec() {
        return ArtificialStackFrames;
    }

    public static SemanticsPropertyKey<ImeAction> ToggleMessageCompanion() {
        return ToggleMessage;
    }

    public static SemanticsPropertyKey<ScrollAxisRange> WakelockPlusApiCompanion() {
        return Messages_gKt;
    }

    public static SemanticsPropertyKey<Unit> WakelockPlusApi() {
        return WakelockPlusApiCompanion;
    }

    public static SemanticsPropertyKey<Boolean> ToggleMessage() {
        return ToggleMessageCompanion;
    }

    public static SemanticsPropertyKey<String> Messages_gKt() {
        return WakelockPlusApi;
    }

    public static SemanticsPropertyKey<AnnotatedString> ColorUtils() {
        return ColorUtilsCompanion;
    }

    public static SemanticsPropertyKey<Unit> FlutterError() {
        return IsEnabledMessageCompanion;
    }

    public final SemanticsPropertyKey<List<String>> IsEnabledMessageCompanion() {
        return ColorUtils;
    }

    public static SemanticsPropertyKey<CollectionItemInfo> ColorUtilsCompanion() {
        return IsEnabledMessage;
    }

    public static SemanticsPropertyKey<CollectionInfo> IsEnabledMessage() {
        return FlutterError;
    }
}
