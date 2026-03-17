package br.com.xpinc.commons.xpuzzle.view.collectionservices;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.core.widget.TextViewCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleListStyle;
import br.com.xpinc.commons.xpuzzle.view.R;
import br.com.xpinc.commons.xpuzzle.view.collectionservices.adapter.CollectionSomaCardServiceAdapter;
import br.com.xpinc.commons.xpuzzle.view.collectionservices.adapter.decoration.GridServiceSpaceDecoration;
import br.com.xpinc.commons.xpuzzle.view.collectionservices.adapter.decoration.HorizontalServiceItemMarginDecoration;
import br.com.xpinc.commons.xpuzzle.view.databinding.ViewCollectionSomaCardServiceBinding;
import com.appsamurai.storyly.storylypresenter.storylylayer.x;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.xpinc.soma.cards.services.vo.SomaCardServiceVO;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.ViewExtentionKt;
import com.xpinc.soma.view.StateComponent;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 f2\u00020\u00012\u00020\u0002:\u0003ghfB/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u000eJ\u000f\u0010\u0012\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u000eJ\u000f\u0010\u0013\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0013\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0011\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u000eR\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0010\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0018R\u0014\u0010\u0011\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0018R*\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00198\u0017@WX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010\"\u001a\u00020!8\u0017@\u0017X\u0097.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010(\u001a\u00020\u00078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010\u0018\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R*\u0010-\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b-\u0010\u0018\u001a\u0004\b.\u0010*\"\u0004\b/\u0010,R*\u00100\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b0\u0010\u0018\u001a\u0004\b1\u0010*\"\u0004\b2\u0010,R.\u00103\u001a\u0004\u0018\u00010\u00142\b\u0010\u001a\u001a\u0004\u0018\u00010\u00148\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u0010\u0015R:\u00109\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u0001082\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u0001088\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>RR\u0010A\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020\f\u0018\u00010?2\u001a\u0010\u001a\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020\f\u0018\u00010?8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR.\u0010G\u001a\u0004\u0018\u00010@2\b\u0010\u001a\u001a\u0004\u0018\u00010@8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR*\u0010N\u001a\u00020M2\u0006\u0010\u001a\u001a\u00020M8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR*\u0010T\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bT\u0010\u0018\u001a\u0004\bU\u0010*\"\u0004\bV\u0010,R*\u0010W\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bW\u0010\u0018\u001a\u0004\bX\u0010*\"\u0004\bY\u0010,R(\u0010\\\u001a\b\u0012\u0004\u0012\u00020[0Z8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\u0014\u0010\u0012\u001a\u00020b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010cR\u0016\u0010\u0013\u001a\u00020d8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010e"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/view/collectionservices/CollectionSomaCardServiceView;", "Landroid/widget/LinearLayout;", "Lcom/xpinc/soma/view/StateComponent;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "ToggleMessageCompanion", "()V", "Messages_gKt", "IsEnabledMessageCompanion", "IsEnabledMessage", "ColorUtils", "ColorUtilsCompanion", "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleListStyle;", "(Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleListStyle;)V", "FlutterError", "Landroid/util/AttributeSet;", "I", "Lcom/xpinc/soma/view/StateComponent$State;", "value", "currentState", "Lcom/xpinc/soma/view/StateComponent$State;", "getCurrentState", "()Lcom/xpinc/soma/view/StateComponent$State;", "setCurrentState", "(Lcom/xpinc/soma/view/StateComponent$State;)V", "Landroid/view/View;", "currentView", "Landroid/view/View;", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "itemMargin", "getItemMargin", "()I", "setItemMargin", "(I)V", "itemWidth", "getItemWidth", "setItemWidth", "itemHeight", "getItemHeight", "setItemHeight", "listOrientation", "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleListStyle;", "getListOrientation", "()Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleListStyle;", "setListOrientation", "Lkotlin/Function0;", "onErrorAction", "Lkotlin/jvm/functions/Function0;", "getOnErrorAction", "()Lkotlin/jvm/functions/Function0;", "setOnErrorAction", "(Lkotlin/jvm/functions/Function0;)V", "Lkotlin/Function2;", "", "onItemClick", "Lkotlin/jvm/functions/Function2;", "getOnItemClick", "()Lkotlin/jvm/functions/Function2;", "setOnItemClick", "(Lkotlin/jvm/functions/Function2;)V", "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "Lbr/com/xpinc/commons/xpuzzle/view/collectionservices/CollectionSomaCardServiceView$CollectionCardServiceTitleAlignment;", "titleTextAlignment", "Lbr/com/xpinc/commons/xpuzzle/view/collectionservices/CollectionSomaCardServiceView$CollectionCardServiceTitleAlignment;", "getTitleTextAlignment", "()Lbr/com/xpinc/commons/xpuzzle/view/collectionservices/CollectionSomaCardServiceView$CollectionCardServiceTitleAlignment;", "setTitleTextAlignment", "(Lbr/com/xpinc/commons/xpuzzle/view/collectionservices/CollectionSomaCardServiceView$CollectionCardServiceTitleAlignment;)V", "titleTextTheme", "getTitleTextTheme", "setTitleTextTheme", "titleTextColor", "getTitleTextColor", "setTitleTextColor", "", "Lcom/xpinc/soma/cards/services/vo/SomaCardServiceVO;", FirebaseAnalytics.Param.ITEMS, "Ljava/util/List;", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "Lbr/com/xpinc/commons/xpuzzle/view/databinding/ViewCollectionSomaCardServiceBinding;", "Lbr/com/xpinc/commons/xpuzzle/view/databinding/ViewCollectionSomaCardServiceBinding;", "Lbr/com/xpinc/commons/xpuzzle/view/collectionservices/adapter/CollectionSomaCardServiceAdapter;", "Lbr/com/xpinc/commons/xpuzzle/view/collectionservices/adapter/CollectionSomaCardServiceAdapter;", "Companion", "CollectionSomaCardServiceRecyclerFactory", "CollectionCardServiceTitleAlignment"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CollectionSomaCardServiceView extends LinearLayout implements StateComponent {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private CollectionSomaCardServiceAdapter ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ViewCollectionSomaCardServiceBinding ColorUtils;
    private final AttributeSet FlutterError;
    private final int IsEnabledMessage;
    private final int IsEnabledMessageCompanion;
    private StateComponent.State currentState;
    public View currentView;
    private int itemHeight;
    private int itemMargin;
    private int itemWidth;
    private List<SomaCardServiceVO> items;
    private XPuzzleListStyle listOrientation;
    private Function0<Unit> onErrorAction;
    private Function2<? super Integer, ? super String, Unit> onItemClick;
    private String title;
    private CollectionCardServiceTitleAlignment titleTextAlignment;
    private int titleTextColor;
    private int titleTextTheme;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ CollectionSomaCardServiceView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = WakelockPlusApi + 47;
            ToggleMessage = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
            int i5 = 2 % 2;
            attributeSet = null;
        }
        if ((i3 & 4) != 0) {
            i = R.attr.ColorUtils;
            int i6 = WakelockPlusApi + 47;
            ToggleMessage = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 3 / 3;
            } else {
                int i8 = 2 % 2;
            }
        }
        if ((i3 & 8) != 0) {
            int i9 = ToggleMessage + 97;
            WakelockPlusApi = i9 % 128;
            int i10 = i9 % 2;
            i2 = R.style.FlutterError;
        }
        this(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private CollectionSomaCardServiceView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "");
        this.FlutterError = attributeSet;
        this.IsEnabledMessageCompanion = i;
        this.IsEnabledMessage = i2;
        this.currentState = StateComponent.State.IsEnabledMessageCompanion;
        this.titleTextAlignment = CollectionCardServiceTitleAlignment.ColorUtils;
        this.items = CollectionsKt.emptyList();
        ViewCollectionSomaCardServiceBinding viewCollectionSomaCardServiceBindingIsEnabledMessageCompanion = ViewCollectionSomaCardServiceBinding.IsEnabledMessageCompanion(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(viewCollectionSomaCardServiceBindingIsEnabledMessageCompanion, "");
        this.ColorUtils = viewCollectionSomaCardServiceBindingIsEnabledMessageCompanion;
        this.ColorUtilsCompanion = new CollectionSomaCardServiceAdapter();
        IsEnabledMessageCompanion();
        Messages_gKt();
    }

    public final void setCurrentState(StateComponent.State state) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 105;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(state, "");
        this.currentState = state;
        ToggleMessageCompanion();
        int i4 = ToggleMessage + 13;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 31 / 0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0022, code lost:
    
        if ((r1 % 2) == 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0024, code lost:
    
        r3 = 0 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0025, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0026, code lost:
    
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("");
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002c, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0014, code lost:
    
        if (r2 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
    
        if (r2 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
    
        r1 = r1 + 45;
        br.com.xpinc.commons.xpuzzle.view.collectionservices.CollectionSomaCardServiceView.WakelockPlusApi = r1 % 128;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View getCurrentView() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.commons.xpuzzle.view.collectionservices.CollectionSomaCardServiceView.ToggleMessage
            int r2 = r1 + 21
            int r3 = r2 % 128
            br.com.xpinc.commons.xpuzzle.view.collectionservices.CollectionSomaCardServiceView.WakelockPlusApi = r3
            int r2 = r2 % r0
            r3 = 0
            if (r2 == 0) goto L17
            android.view.View r2 = r5.currentView
            r4 = 29
            int r4 = r4 / r3
            if (r2 == 0) goto L26
            goto L1b
        L17:
            android.view.View r2 = r5.currentView
            if (r2 == 0) goto L26
        L1b:
            int r1 = r1 + 45
            int r4 = r1 % 128
            br.com.xpinc.commons.xpuzzle.view.collectionservices.CollectionSomaCardServiceView.WakelockPlusApi = r4
            int r1 = r1 % r0
            if (r1 == 0) goto L25
            int r3 = r3 / r3
        L25:
            return r2
        L26:
            java.lang.String r0 = ""
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.xpuzzle.view.collectionservices.CollectionSomaCardServiceView.getCurrentView():android.view.View");
    }

    public final void setItemWidth(int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApi + 7;
        ToggleMessage = i3 % 128;
        if (i3 % 2 != 0) {
            this.itemWidth = i;
            CollectionSomaCardServiceAdapter.FlutterError(new Object[]{this.ColorUtilsCompanion, Integer.valueOf(i)}, x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), -211165847, x.b.ColorUtilsCompanion(), 211165847, x.b.ColorUtilsCompanion());
            return;
        }
        this.itemWidth = i;
        CollectionSomaCardServiceAdapter.FlutterError(new Object[]{this.ColorUtilsCompanion, Integer.valueOf(i)}, x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), -211165847, x.b.ColorUtilsCompanion(), 211165847, x.b.ColorUtilsCompanion());
        int i4 = 22 / 0;
    }

    public final void setItemHeight(int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApi + 57;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            this.itemHeight = i;
            this.ColorUtilsCompanion.FlutterError(i);
            throw null;
        }
        this.itemHeight = i;
        this.ColorUtilsCompanion.FlutterError(i);
        int i4 = ToggleMessage + 15;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setListOrientation(XPuzzleListStyle xPuzzleListStyle) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 95;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        this.listOrientation = xPuzzleListStyle;
        if (xPuzzleListStyle != null) {
            IsEnabledMessage(xPuzzleListStyle);
        }
        int i4 = ToggleMessage + 21;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setOnErrorAction(Function0<Unit> function0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 13;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        this.onErrorAction = function0;
        this.ColorUtilsCompanion.FlutterError(function0);
        int i4 = WakelockPlusApi + 1;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setOnItemClick(Function2<? super Integer, ? super String, Unit> function2) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 111;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            this.onItemClick = function2;
            this.ColorUtilsCompanion.ColorUtilsCompanion(function2);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.onItemClick = function2;
        this.ColorUtilsCompanion.ColorUtilsCompanion(function2);
        int i3 = ToggleMessage + 101;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void setTitle(String str) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 97;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        this.title = str;
        this.ColorUtils.FlutterError.setText(str);
        int i4 = WakelockPlusApi + 83;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setTitleTextAlignment(CollectionCardServiceTitleAlignment collectionCardServiceTitleAlignment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 15;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(collectionCardServiceTitleAlignment, "");
            this.titleTextAlignment = collectionCardServiceTitleAlignment;
            FlutterError();
        } else {
            Intrinsics.checkNotNullParameter(collectionCardServiceTitleAlignment, "");
            this.titleTextAlignment = collectionCardServiceTitleAlignment;
            FlutterError();
            throw null;
        }
    }

    public final void setTitleTextTheme(int i) {
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 55;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            this.titleTextTheme = i;
            TextViewCompat.FlutterError(this.ColorUtils.FlutterError, i);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.titleTextTheme = i;
        TextViewCompat.FlutterError(this.ColorUtils.FlutterError, i);
        int i4 = WakelockPlusApi + 115;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setTitleTextColor(int i) {
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 49;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        this.titleTextColor = i;
        this.ColorUtils.FlutterError.setTextColor(i);
        int i5 = ToggleMessage + 105;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
    }

    private void ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 69;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            switch (WhenMappings.$EnumSwitchMapping$0[getCurrentState().ordinal()]) {
                case 1:
                    IsEnabledMessage();
                    return;
                case 2:
                    ColorUtils();
                    return;
                case 3:
                    ColorUtilsCompanion();
                    int i3 = WakelockPlusApi + 41;
                    ToggleMessage = i3 % 128;
                    if (i3 % 2 == 0) {
                        throw null;
                    }
                    return;
                case 4:
                case 5:
                case 6:
                    ViewExtentionKt.IsEnabledMessageCompanion(this);
                    return;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        int i4 = WhenMappings.$EnumSwitchMapping$0[getCurrentState().ordinal()];
        throw null;
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        setOrientation(1);
        int i2 = WakelockPlusApi + 71;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 35;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ViewExtentionKt.FlutterError(this);
        SomaTextView somaTextView = this.ColorUtils.FlutterError;
        Intrinsics.checkNotNullExpressionValue(somaTextView, "");
        ViewExtentionKt.FlutterError(somaTextView);
        this.ColorUtilsCompanion.ColorUtilsCompanion(this.items);
        int i4 = ToggleMessage + 99;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 65;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            ViewExtentionKt.FlutterError(this);
            SomaTextView somaTextView = this.ColorUtils.FlutterError;
            Intrinsics.checkNotNullExpressionValue(somaTextView, "");
            ViewExtentionKt.IsEnabledMessageCompanion(somaTextView);
            CollectionSomaCardServiceAdapter.FlutterError(new Object[]{this.ColorUtilsCompanion, this.items}, x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), -1845015723, x.b.ColorUtilsCompanion(), 1845015725, x.b.ColorUtilsCompanion());
            return;
        }
        ViewExtentionKt.FlutterError(this);
        SomaTextView somaTextView2 = this.ColorUtils.FlutterError;
        Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
        ViewExtentionKt.IsEnabledMessageCompanion(somaTextView2);
        CollectionSomaCardServiceAdapter.FlutterError(new Object[]{this.ColorUtilsCompanion, this.items}, x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), -1845015723, x.b.ColorUtilsCompanion(), 1845015725, x.b.ColorUtilsCompanion());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 63;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ViewExtentionKt.FlutterError(this);
        SomaTextView somaTextView = this.ColorUtils.FlutterError;
        Intrinsics.checkNotNullExpressionValue(somaTextView, "");
        ViewExtentionKt.FlutterError(somaTextView);
        this.ColorUtilsCompanion.ColorUtils(this.items);
        int i4 = WakelockPlusApi + 117;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void IsEnabledMessage(XPuzzleListStyle p0) {
        int i = 2 % 2;
        new CollectionSomaCardServiceRecyclerFactory();
        CollectionSomaCardServiceRecyclerFactory.CollectionSomaCardServiceAdapterConfig collectionSomaCardServiceAdapterConfigIsEnabledMessage = CollectionSomaCardServiceRecyclerFactory.IsEnabledMessage(this, p0.getOrientationType());
        setItemWidth(collectionSomaCardServiceAdapterConfigIsEnabledMessage.IsEnabledMessage());
        setItemHeight(collectionSomaCardServiceAdapterConfigIsEnabledMessage.ColorUtilsCompanion());
        RecyclerView recyclerView = this.ColorUtils.ColorUtils;
        recyclerView.setAdapter(this.ColorUtilsCompanion);
        recyclerView.setLayoutManager(collectionSomaCardServiceAdapterConfigIsEnabledMessage.IsEnabledMessageCompanion());
        recyclerView.setNestedScrollingEnabled(collectionSomaCardServiceAdapterConfigIsEnabledMessage.FlutterError());
        RecyclerView.ItemDecoration itemDecorationColorUtils = collectionSomaCardServiceAdapterConfigIsEnabledMessage.ColorUtils();
        if (itemDecorationColorUtils != null) {
            int i2 = WakelockPlusApi + 125;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            recyclerView.addItemDecoration(itemDecorationColorUtils);
            if (i3 == 0) {
                int i4 = 53 / 0;
            }
        }
        int i5 = ToggleMessage + 51;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
    }

    private final void FlutterError() {
        int i;
        int i2 = 2 % 2;
        int i3 = WhenMappings.$EnumSwitchMapping$1[this.titleTextAlignment.ordinal()];
        if (i3 != 1) {
            int i4 = WakelockPlusApi;
            int i5 = i4 + 79;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
            if (i3 != 2) {
                int i7 = i4 + 13;
                ToggleMessage = i7 % 128;
                if (i7 % 2 != 0 ? i3 != 3 : i3 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                int i8 = i4 + 57;
                ToggleMessage = i8 % 128;
                int i9 = i8 % 2;
                i = 6;
            } else {
                i = 4;
            }
        } else {
            i = 5;
        }
        this.ColorUtils.FlutterError.setTextAlignment(i);
        int i10 = ToggleMessage + 81;
        WakelockPlusApi = i10 % 128;
        int i11 = i10 % 2;
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\f"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/view/collectionservices/CollectionSomaCardServiceView$CollectionSomaCardServiceRecyclerFactory;", "", "<init>", "()V", "Lbr/com/xpinc/commons/xpuzzle/view/collectionservices/CollectionSomaCardServiceView;", "p0", "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleListStyle$ListOrientation;", "p1", "Lbr/com/xpinc/commons/xpuzzle/view/collectionservices/CollectionSomaCardServiceView$CollectionSomaCardServiceRecyclerFactory$CollectionSomaCardServiceAdapterConfig;", "IsEnabledMessage", "(Lbr/com/xpinc/commons/xpuzzle/view/collectionservices/CollectionSomaCardServiceView;Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleListStyle$ListOrientation;)Lbr/com/xpinc/commons/xpuzzle/view/collectionservices/CollectionSomaCardServiceView$CollectionSomaCardServiceRecyclerFactory$CollectionSomaCardServiceAdapterConfig;", "ColorUtilsCompanion", "(Lbr/com/xpinc/commons/xpuzzle/view/collectionservices/CollectionSomaCardServiceView;)Lbr/com/xpinc/commons/xpuzzle/view/collectionservices/CollectionSomaCardServiceView$CollectionSomaCardServiceRecyclerFactory$CollectionSomaCardServiceAdapterConfig;", "FlutterError", "CollectionSomaCardServiceAdapterConfig"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class CollectionSomaCardServiceRecyclerFactory {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        public static CollectionSomaCardServiceAdapterConfig IsEnabledMessage(CollectionSomaCardServiceView p0, XPuzzleListStyle.ListOrientation p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            int i2 = WhenMappings.$EnumSwitchMapping$0[p1.ordinal()];
            if (i2 == 1) {
                return FlutterError(p0);
            }
            int i3 = ColorUtilsCompanion + 35;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            int i5 = i3 % 2;
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            int i6 = i4 + 81;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                return ColorUtilsCompanion(p0);
            }
            int i7 = 66 / 0;
            return ColorUtilsCompanion(p0);
        }

        private static CollectionSomaCardServiceAdapterConfig ColorUtilsCompanion(CollectionSomaCardServiceView p0) {
            int i = 2 % 2;
            HorizontalServiceItemMarginDecoration horizontalServiceItemMarginDecoration = new HorizontalServiceItemMarginDecoration(p0.getItemMargin());
            int itemWidth = p0.getItemWidth();
            int itemHeight = p0.getItemHeight();
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(p0.getContext());
            linearLayoutManager.setOrientation(0);
            Unit unit = Unit.INSTANCE;
            CollectionSomaCardServiceAdapterConfig collectionSomaCardServiceAdapterConfig = new CollectionSomaCardServiceAdapterConfig(itemWidth, itemHeight, linearLayoutManager, true, horizontalServiceItemMarginDecoration);
            int i2 = ColorUtilsCompanion + 75;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return collectionSomaCardServiceAdapterConfig;
        }

        private static CollectionSomaCardServiceAdapterConfig FlutterError(CollectionSomaCardServiceView p0) {
            int i = 2 % 2;
            CollectionSomaCardServiceAdapterConfig collectionSomaCardServiceAdapterConfig = new CollectionSomaCardServiceAdapterConfig(-1, p0.getItemHeight(), new GridLayoutManager(p0.getContext(), 2), false, new GridServiceSpaceDecoration(p0.getItemMargin()));
            int i2 = ColorUtilsCompanion + 9;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return collectionSomaCardServiceAdapterConfig;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\r\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0017\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0010R\u001a\u0010\u0014\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0017\u0010\u0010R\u001a\u0010\u001a\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0016\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u0014\u0010\u001dR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001e\u001a\u0004\b\u0018\u0010\u001f"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/view/collectionservices/CollectionSomaCardServiceView$CollectionSomaCardServiceRecyclerFactory$CollectionSomaCardServiceAdapterConfig;", "", "", "p0", "p1", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "p2", "", "p3", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "p4", "<init>", "(IILandroidx/recyclerview/widget/RecyclerView$LayoutManager;ZLandroidx/recyclerview/widget/RecyclerView$ItemDecoration;)V", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "I", "IsEnabledMessage", "ColorUtilsCompanion", "ColorUtils", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "IsEnabledMessageCompanion", "()Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "Z", "()Z", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "()Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class CollectionSomaCardServiceAdapterConfig {
            private static int ToggleMessage = 1;
            private static int WakelockPlusApiCompanion;

            /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
            private final int FlutterError;

            /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
            private final boolean IsEnabledMessage;

            /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
            private final int ColorUtilsCompanion;

            /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
            private final RecyclerView.LayoutManager IsEnabledMessageCompanion;

            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
            private final RecyclerView.ItemDecoration ColorUtils;

            public CollectionSomaCardServiceAdapterConfig(int i, int i2, RecyclerView.LayoutManager layoutManager, boolean z, RecyclerView.ItemDecoration itemDecoration) {
                Intrinsics.checkNotNullParameter(layoutManager, "");
                this.ColorUtilsCompanion = i;
                this.FlutterError = i2;
                this.IsEnabledMessageCompanion = layoutManager;
                this.IsEnabledMessage = z;
                this.ColorUtils = itemDecoration;
            }

            public final String toString() {
                int i = 2 % 2;
                int i2 = this.ColorUtilsCompanion;
                int i3 = this.FlutterError;
                RecyclerView.LayoutManager layoutManager = this.IsEnabledMessageCompanion;
                boolean z = this.IsEnabledMessage;
                RecyclerView.ItemDecoration itemDecoration = this.ColorUtils;
                StringBuilder sb = new StringBuilder("CollectionSomaCardServiceAdapterConfig(ColorUtilsCompanion=");
                sb.append(i2);
                sb.append(", FlutterError=");
                sb.append(i3);
                sb.append(", IsEnabledMessageCompanion=");
                sb.append(layoutManager);
                sb.append(", IsEnabledMessage=");
                sb.append(z);
                sb.append(", ColorUtils=");
                sb.append(itemDecoration);
                sb.append(")");
                String string = sb.toString();
                int i4 = ToggleMessage + 33;
                WakelockPlusApiCompanion = i4 % 128;
                int i5 = i4 % 2;
                return string;
            }

            public final boolean FlutterError() {
                int i = 2 % 2;
                int i2 = WakelockPlusApiCompanion;
                int i3 = i2 + 71;
                ToggleMessage = i3 % 128;
                int i4 = i3 % 2;
                boolean z = this.IsEnabledMessage;
                int i5 = i2 + 91;
                ToggleMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 37 / 0;
                }
                return z;
            }

            public final int hashCode() {
                int i = 2 % 2;
                int i2 = ToggleMessage + 117;
                WakelockPlusApiCompanion = i2 % 128;
                int i3 = i2 % 2;
                int i4 = this.ColorUtilsCompanion;
                int i5 = this.FlutterError;
                int iHashCode = this.IsEnabledMessageCompanion.hashCode();
                int iM = UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage);
                RecyclerView.ItemDecoration itemDecoration = this.ColorUtils;
                int iHashCode2 = (((((((i4 * 31) + i5) * 31) + iHashCode) * 31) + iM) * 31) + (itemDecoration == null ? 0 : itemDecoration.hashCode());
                int i6 = ToggleMessage + 55;
                WakelockPlusApiCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    return iHashCode2;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            public final RecyclerView.LayoutManager IsEnabledMessageCompanion() {
                int i = 2 % 2;
                int i2 = WakelockPlusApiCompanion;
                int i3 = i2 + 85;
                ToggleMessage = i3 % 128;
                int i4 = i3 % 2;
                RecyclerView.LayoutManager layoutManager = this.IsEnabledMessageCompanion;
                int i5 = i2 + 1;
                ToggleMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return layoutManager;
                }
                throw null;
            }

            public final RecyclerView.ItemDecoration ColorUtils() {
                int i = 2 % 2;
                int i2 = ToggleMessage + 41;
                WakelockPlusApiCompanion = i2 % 128;
                int i3 = i2 % 2;
                RecyclerView.ItemDecoration itemDecoration = this.ColorUtils;
                if (i3 != 0) {
                    int i4 = 45 / 0;
                }
                return itemDecoration;
            }

            public final int IsEnabledMessage() {
                int i = 2 % 2;
                int i2 = WakelockPlusApiCompanion;
                int i3 = i2 + 113;
                ToggleMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                int i4 = this.ColorUtilsCompanion;
                int i5 = i2 + 49;
                ToggleMessage = i5 % 128;
                int i6 = i5 % 2;
                return i4;
            }

            public final int ColorUtilsCompanion() {
                int i = 2 % 2;
                int i2 = ToggleMessage + 59;
                WakelockPlusApiCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    return this.FlutterError;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            public final boolean equals(Object p0) {
                int i = 2 % 2;
                if (this == p0) {
                    int i2 = WakelockPlusApiCompanion + 45;
                    ToggleMessage = i2 % 128;
                    return i2 % 2 != 0;
                }
                if (!(p0 instanceof CollectionSomaCardServiceAdapterConfig)) {
                    int i3 = ToggleMessage + 37;
                    WakelockPlusApiCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    return false;
                }
                CollectionSomaCardServiceAdapterConfig collectionSomaCardServiceAdapterConfig = (CollectionSomaCardServiceAdapterConfig) p0;
                if (this.ColorUtilsCompanion != collectionSomaCardServiceAdapterConfig.ColorUtilsCompanion) {
                    int i5 = WakelockPlusApiCompanion + 59;
                    ToggleMessage = i5 % 128;
                    int i6 = i5 % 2;
                    return false;
                }
                if (this.FlutterError != collectionSomaCardServiceAdapterConfig.FlutterError || !Intrinsics.areEqual(this.IsEnabledMessageCompanion, collectionSomaCardServiceAdapterConfig.IsEnabledMessageCompanion)) {
                    return false;
                }
                if (this.IsEnabledMessage == collectionSomaCardServiceAdapterConfig.IsEnabledMessage) {
                    return Intrinsics.areEqual(this.ColorUtils, collectionSomaCardServiceAdapterConfig.ColorUtils);
                }
                int i7 = WakelockPlusApiCompanion + 95;
                ToggleMessage = i7 % 128;
                if (i7 % 2 == 0) {
                    int i8 = 51 / 0;
                }
                return false;
            }
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;
            private static int ColorUtils = 1;
            private static int FlutterError;

            static {
                int[] iArr = new int[XPuzzleListStyle.ListOrientation.values().length];
                try {
                    iArr[XPuzzleListStyle.ListOrientation.VERTICAL.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[XPuzzleListStyle.ListOrientation.HORIZONTAL.ordinal()] = 2;
                    int i = ColorUtils + 91;
                    FlutterError = i % 128;
                    if (i % 2 == 0) {
                        int i2 = 2 % 2;
                    }
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
                int i3 = ColorUtils + 119;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/view/collectionservices/CollectionSomaCardServiceView$CollectionCardServiceTitleAlignment;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "ColorUtils", "FlutterError", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class CollectionCardServiceTitleAlignment {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;
        private static final /* synthetic */ CollectionCardServiceTitleAlignment[] IsEnabledMessage;
        private static final /* synthetic */ EnumEntries IsEnabledMessageCompanion;
        private static int Messages_gKt = 1;
        private static int ToggleMessage = 0;
        private static int ToggleMessageCompanion = 0;
        private static int WakelockPlusApi = 1;
        public static final CollectionCardServiceTitleAlignment ColorUtils = new CollectionCardServiceTitleAlignment("LEFT", 0);
        public static final CollectionCardServiceTitleAlignment FlutterError = new CollectionCardServiceTitleAlignment("CENTER", 1);
        public static final CollectionCardServiceTitleAlignment ColorUtilsCompanion = new CollectionCardServiceTitleAlignment("RIGHT", 2);

        private CollectionCardServiceTitleAlignment(String str, int i) {
        }

        static {
            CollectionCardServiceTitleAlignment[] collectionCardServiceTitleAlignmentArrFlutterError = FlutterError();
            IsEnabledMessage = collectionCardServiceTitleAlignmentArrFlutterError;
            IsEnabledMessageCompanion = EnumEntriesKt.enumEntries(collectionCardServiceTitleAlignmentArrFlutterError);
            INSTANCE = new Companion(null);
            int i = ToggleMessage + 39;
            WakelockPlusApi = i % 128;
            int i2 = i % 2;
        }

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/view/collectionservices/CollectionSomaCardServiceView$CollectionCardServiceTitleAlignment$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/commons/xpuzzle/view/collectionservices/CollectionSomaCardServiceView$CollectionCardServiceTitleAlignment;", "ColorUtils", "(Ljava/lang/String;)Lbr/com/xpinc/commons/xpuzzle/view/collectionservices/CollectionSomaCardServiceView$CollectionCardServiceTitleAlignment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            private Companion() {
            }

            /* JADX WARN: Code restructure failed: missing block: B:12:0x0033, code lost:
            
                if (r4 != null) goto L17;
             */
            /* JADX WARN: Code restructure failed: missing block: B:14:0x0037, code lost:
            
                return br.com.xpinc.commons.xpuzzle.view.collectionservices.CollectionSomaCardServiceView.CollectionCardServiceTitleAlignment.ColorUtils;
             */
            /* JADX WARN: Code restructure failed: missing block: B:17:?, code lost:
            
                return r4;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public static br.com.xpinc.commons.xpuzzle.view.collectionservices.CollectionSomaCardServiceView.CollectionCardServiceTitleAlignment ColorUtils(java.lang.String r8) {
                /*
                    r0 = 2
                    int r1 = r0 % r0
                    br.com.xpinc.commons.xpuzzle.view.collectionservices.CollectionSomaCardServiceView$CollectionCardServiceTitleAlignment[] r1 = br.com.xpinc.commons.xpuzzle.view.collectionservices.CollectionSomaCardServiceView.CollectionCardServiceTitleAlignment.values()
                    int r2 = r1.length
                    r3 = 0
                L9:
                    r4 = 0
                    if (r3 >= r2) goto L33
                    r5 = r1[r3]
                    java.lang.String r6 = r5.name()
                    r7 = 1
                    boolean r6 = kotlin.text.StringsKt.equals(r6, r8, r7)
                    if (r6 == r7) goto L25
                    int r3 = r3 + 1
                    int r4 = br.com.xpinc.commons.xpuzzle.view.collectionservices.CollectionSomaCardServiceView.CollectionCardServiceTitleAlignment.Companion.ColorUtils
                    int r4 = r4 + 55
                    int r5 = r4 % 128
                    br.com.xpinc.commons.xpuzzle.view.collectionservices.CollectionSomaCardServiceView.CollectionCardServiceTitleAlignment.Companion.IsEnabledMessage = r5
                    int r4 = r4 % r0
                    goto L9
                L25:
                    int r8 = br.com.xpinc.commons.xpuzzle.view.collectionservices.CollectionSomaCardServiceView.CollectionCardServiceTitleAlignment.Companion.IsEnabledMessage
                    int r8 = r8 + 103
                    int r1 = r8 % 128
                    br.com.xpinc.commons.xpuzzle.view.collectionservices.CollectionSomaCardServiceView.CollectionCardServiceTitleAlignment.Companion.ColorUtils = r1
                    int r8 = r8 % r0
                    if (r8 != 0) goto L32
                    r4 = r5
                    goto L33
                L32:
                    throw r4
                L33:
                    if (r4 != 0) goto L37
                    br.com.xpinc.commons.xpuzzle.view.collectionservices.CollectionSomaCardServiceView$CollectionCardServiceTitleAlignment r4 = br.com.xpinc.commons.xpuzzle.view.collectionservices.CollectionSomaCardServiceView.CollectionCardServiceTitleAlignment.ColorUtils
                L37:
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.xpuzzle.view.collectionservices.CollectionSomaCardServiceView.CollectionCardServiceTitleAlignment.Companion.ColorUtils(java.lang.String):br.com.xpinc.commons.xpuzzle.view.collectionservices.CollectionSomaCardServiceView$CollectionCardServiceTitleAlignment");
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public static CollectionCardServiceTitleAlignment valueOf(String str) {
            int i = 2 % 2;
            int i2 = Messages_gKt + 19;
            ToggleMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
            CollectionCardServiceTitleAlignment collectionCardServiceTitleAlignment = (CollectionCardServiceTitleAlignment) Enum.valueOf(CollectionCardServiceTitleAlignment.class, str);
            int i3 = Messages_gKt + 45;
            ToggleMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                return collectionCardServiceTitleAlignment;
            }
            throw null;
        }

        public static CollectionCardServiceTitleAlignment[] values() {
            int i = 2 % 2;
            int i2 = Messages_gKt + 49;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            CollectionCardServiceTitleAlignment[] collectionCardServiceTitleAlignmentArr = (CollectionCardServiceTitleAlignment[]) IsEnabledMessage.clone();
            int i4 = ToggleMessageCompanion + 21;
            Messages_gKt = i4 % 128;
            if (i4 % 2 != 0) {
                return collectionCardServiceTitleAlignmentArr;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static final /* synthetic */ CollectionCardServiceTitleAlignment[] FlutterError() {
            int i = 2 % 2;
            int i2 = Messages_gKt + 59;
            ToggleMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return new CollectionCardServiceTitleAlignment[]{ColorUtils, FlutterError, ColorUtilsCompanion};
            }
            CollectionCardServiceTitleAlignment[] collectionCardServiceTitleAlignmentArr = new CollectionCardServiceTitleAlignment[2];
            collectionCardServiceTitleAlignmentArr[0] = ColorUtils;
            collectionCardServiceTitleAlignmentArr[1] = FlutterError;
            collectionCardServiceTitleAlignmentArr[2] = ColorUtilsCompanion;
            return collectionCardServiceTitleAlignmentArr;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/view/collectionservices/CollectionSomaCardServiceView$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final void Messages_gKt() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 23;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(this.FlutterError, R.styleable.ITrustedWebActivityCallbackStub, this.IsEnabledMessageCompanion, this.IsEnabledMessage);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        this.itemMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.ITrustedWebActivityServiceStubProxy, 0);
        setItemWidth(typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.ITrustedWebActivityServiceStub, 0));
        setItemHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.ITrustedWebActivityService, 0));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
        int i4 = WakelockPlusApi + 73;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setItems(List<SomaCardServiceVO> list) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 61;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        this.items = list;
        int i4 = WakelockPlusApi + 45;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setItemMargin(int i) {
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 105;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        this.itemMargin = i;
        if (i4 != 0) {
            throw null;
        }
    }

    public final void setCurrentView(View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 93;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        this.currentView = view;
        if (i3 != 0) {
            int i4 = 24 / 0;
        }
    }

    public final int getTitleTextTheme() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 117;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.titleTextTheme;
        if (i3 == 0) {
            int i5 = 83 / 0;
        }
        return i4;
    }

    public final int getTitleTextColor() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 119;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return this.titleTextColor;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final CollectionCardServiceTitleAlignment getTitleTextAlignment() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 65;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        CollectionCardServiceTitleAlignment collectionCardServiceTitleAlignment = this.titleTextAlignment;
        int i5 = i3 + 101;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return collectionCardServiceTitleAlignment;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 17;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return this.title;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Function2<Integer, String, Unit> getOnItemClick() {
        Function2 function2;
        int i = 2 % 2;
        int i2 = ToggleMessage + 41;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        if (i2 % 2 != 0) {
            int i4 = 9 / 0;
            function2 = this.onItemClick;
        } else {
            function2 = this.onItemClick;
        }
        int i5 = i3 + 73;
        ToggleMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return function2;
        }
        throw null;
    }

    public final Function0<Unit> getOnErrorAction() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 103;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        Function0<Unit> function0 = this.onErrorAction;
        int i5 = i3 + 13;
        ToggleMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return function0;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final XPuzzleListStyle getListOrientation() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 29;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.listOrientation;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<SomaCardServiceVO> getItems() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 21;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        List<SomaCardServiceVO> list = this.items;
        int i5 = i3 + 69;
        ToggleMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getItemWidth() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 59;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        int i4 = this.itemWidth;
        int i5 = i2 + 115;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final int getItemMargin() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 63;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        int i4 = this.itemMargin;
        int i5 = i2 + 99;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final int getItemHeight() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 103;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        int i4 = this.itemHeight;
        int i5 = i2 + 69;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final StateComponent.State getCurrentState() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 49;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        StateComponent.State state = this.currentState;
        int i5 = i3 + 15;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return state;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CollectionSomaCardServiceView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CollectionSomaCardServiceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        private static int ColorUtils = 1;
        private static int FlutterError;

        static {
            int[] iArr = new int[StateComponent.State.values().length];
            try {
                iArr[StateComponent.State.ColorUtilsCompanion.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StateComponent.State.WakelockPlusApi.ordinal()] = 2;
                int i = FlutterError + 111;
                ColorUtils = i % 128;
                if (i % 2 != 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StateComponent.State.ColorUtils.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[StateComponent.State.FlutterError.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[StateComponent.State.IsEnabledMessageCompanion.ordinal()] = 5;
                int i3 = FlutterError + 71;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    int i4 = 2 % 2;
                }
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[StateComponent.State.IsEnabledMessage.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[CollectionCardServiceTitleAlignment.values().length];
            try {
                iArr2[CollectionCardServiceTitleAlignment.ColorUtils.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[CollectionCardServiceTitleAlignment.FlutterError.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[CollectionCardServiceTitleAlignment.ColorUtilsCompanion.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int i5 = ColorUtils + 93;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CollectionSomaCardServiceView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ToggleMessageCompanion + 97;
        Messages_gKt = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
