package br.com.xpinc.stock.commonsui.calendar.component.presentation;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.databinding.BindingAdapter;
import br.com.xpinc.stock.commons.extensions.ViewExtensionsKt;
import br.com.xpinc.stock.commonsui.R;
import br.com.xpinc.stock.commonsui.calendar.component.data.model.DayVO;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.helper.ScaleHelper;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.helper.ScrubGestureDetector;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.listener.OnScrubEndListener;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.listener.OnScrubStartListener;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.google.android.material.internal.NavigationMenuPresenter;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0002\b3\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u0097\u00012\u00020\u00012\u00020\u0002:\u0002\u0097\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tB!\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\fJ!\u0010\u000e\u001a\u00020\r2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJ1\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u0017J'\u0010\u0014\u001a\u00020\r2\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\n0\u001aj\b\u0012\u0004\u0012\u00020\n`\u001bH\u0002¢\u0006\u0004\b\u0014\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001d\u0010\u0017J\u000f\u0010\u001e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001e\u0010\u0017J\u000f\u0010\u001f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001f\u0010\u0017J\u001f\u0010\"\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020 2\u0006\u0010\u0011\u001a\u00020!H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\rH\u0002¢\u0006\u0004\b$\u0010\u0017J\u0017\u0010&\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020%H\u0014¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\rH\u0002¢\u0006\u0004\b(\u0010\u0017J/\u0010)\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\nH\u0014¢\u0006\u0004\b)\u0010*J/\u0010/\u001a\u00020\r2\u0006\u0010+\u001a\u00020\n2\u0006\u0010,\u001a\u00020\n2\u0006\u0010-\u001a\u00020\n2\u0006\u0010.\u001a\u00020\nH\u0016¢\u0006\u0004\b/\u0010*J%\u0010\u001e\u001a\u00020\n2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u000201002\u0006\u0010\u0011\u001a\u000201H\u0002¢\u0006\u0004\b\u001e\u00102J\u001f\u0010\"\u001a\u00020\r2\u0006\u0010\u0010\u001a\u0002012\u0006\u0010\u0011\u001a\u000201H\u0016¢\u0006\u0004\b\"\u00103J\u000f\u0010\"\u001a\u00020\rH\u0016¢\u0006\u0004\b\"\u0010\u0017J\u000f\u0010\u0014\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0017R*\u00105\u001a\u00020\n2\u0006\u00104\u001a\u00020\n8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R*\u0010;\u001a\u00020\n2\u0006\u00104\u001a\u00020\n8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b;\u00106\u001a\u0004\b<\u00108\"\u0004\b=\u0010:R*\u0010>\u001a\u00020\n2\u0006\u00104\u001a\u00020\n8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b>\u00106\u001a\u0004\b?\u00108\"\u0004\b@\u0010:R*\u0010A\u001a\u00020\n2\u0006\u00104\u001a\u00020\n8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bA\u00106\u001a\u0004\bB\u00108\"\u0004\bC\u0010:R*\u0010D\u001a\u00020\n2\u0006\u00104\u001a\u00020\n8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bD\u00106\u001a\u0004\bE\u00108\"\u0004\bF\u0010:R*\u0010G\u001a\u00020\n2\u0006\u00104\u001a\u00020\n8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bG\u00106\u001a\u0004\bH\u00108\"\u0004\bI\u0010:R*\u0010J\u001a\u00020\n2\u0006\u00104\u001a\u00020\n8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bJ\u00106\u001a\u0004\bK\u00108\"\u0004\bL\u0010:R*\u0010M\u001a\u0002012\u0006\u00104\u001a\u0002018\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR*\u0010S\u001a\u0002012\u0006\u00104\u001a\u0002018\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bS\u0010N\u001a\u0004\bT\u0010P\"\u0004\bU\u0010RR*\u0010V\u001a\u0002012\u0006\u00104\u001a\u0002018\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bV\u0010N\u001a\u0004\bW\u0010P\"\u0004\bX\u0010RR*\u0010Y\u001a\u0002012\u0006\u00104\u001a\u0002018\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bY\u0010N\u001a\u0004\bZ\u0010P\"\u0004\b[\u0010RR*\u0010\\\u001a\u00020\n2\u0006\u00104\u001a\u00020\n8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\\\u00106\u001a\u0004\b]\u00108\"\u0004\b^\u0010:R.\u0010_\u001a\u0004\u0018\u00010!2\b\u00104\u001a\u0004\u0018\u00010!8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR$\u0010f\u001a\u0004\u0018\u00010e8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR$\u0010m\u001a\u0004\u0018\u00010l8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bm\u0010n\u001a\u0004\bo\u0010p\"\u0004\bq\u0010rR$\u0010t\u001a\u0004\u0018\u00010s8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bt\u0010u\u001a\u0004\bv\u0010w\"\u0004\bx\u0010yR0\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\n0\u001a2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\u001a8\u0002@CX\u0083\u000e¢\u0006\f\n\u0004\bz\u0010{\"\u0004\b\u001e\u0010\u001cR\u0014\u0010\u0014\u001a\u00020|8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010}R\u0014\u0010\"\u001a\u00020~8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u007fR\u0014\u0010\u001d\u001a\u00020~8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u007fR\u0015\u0010\u001e\u001a\u00020~8\u0002X\u0083\u0004¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010\u007fR\u0015\u0010\u0016\u001a\u00020~8\u0002X\u0083\u0004¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010\u007fR\u0015\u0010(\u001a\u00020~8\u0002X\u0083\u0004¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010\u007fR\u0014\u0010\u0018\u001a\u00020~8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u007fR\u0014\u0010$\u001a\u00020~8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b(\u0010\u007fR\u0016\u0010\u0019\u001a\u00030\u0083\u00018\u0002X\u0083\u0004¢\u0006\u0007\n\u0005\b\u0014\u0010\u0084\u0001R\u0018\u0010\u0088\u0001\u001a\u00030\u0085\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u001e\u0010\u008b\u0001\u001a\n\u0012\u0005\u0012\u00030\u0085\u00010\u0089\u00018\u0002X\u0083\u0004¢\u0006\u0007\n\u0005\b\u001d\u0010\u008a\u0001R*\u0010\u008d\u0001\u001a\u0016\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u0002010\u008c\u00010\u0089\u00018\u0002X\u0083\u0004¢\u0006\u0007\n\u0005\b\u001f\u0010\u008a\u0001R*\u0010\u008e\u0001\u001a\u0016\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u0002010\u008c\u00010\u0089\u00018\u0002X\u0083\u0004¢\u0006\u0007\n\u0005\b\"\u0010\u008a\u0001R\u001b\u0010z\u001a\u0005\u0018\u00010\u008f\u00018\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R\u001e\u0010\u0092\u0001\u001a\t\u0012\u0004\u0012\u0002010\u0089\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008a\u0001R\u001e\u0010\u0082\u0001\u001a\t\u0012\u0004\u0012\u0002010\u0089\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u008a\u0001R\u001f\u0010\u0090\u0001\u001a\t\u0012\u0005\u0012\u00030\u0083\u00010\u001a8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b\u0093\u0001\u0010{R\u0018\u0010\u0093\u0001\u001a\u00020\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b\u0094\u0001\u00106R\u0017\u0010\u0086\u0001\u001a\u00020\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b$\u00106R\u0018\u0010\u0096\u0001\u001a\u00020\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b\u0095\u0001\u00106R\u0018\u0010\u0094\u0001\u001a\u00020\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b\u008b\u0001\u00106R\u0018\u0010\u0080\u0001\u001a\u00020\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b\u008e\u0001\u00106R\u0018\u0010\u0081\u0001\u001a\u0002018\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b\u0088\u0001\u0010N"}, d2 = {"Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/CalendarView;", "Landroid/view/View;", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/helper/ScrubGestureDetector$ScrubListener;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "setAttrs", "(Landroid/util/AttributeSet;I)V", "p0", "p1", "p2", "p3", "ColorUtilsCompanion", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Messages_gKt", "()V", "WakelockPlusApiCompanion", "ToggleMessage", "Ljava/util/ArrayList;", "Lkotlin/collections/ColorUtilsCompanion;", "(Ljava/util/ArrayList;)V", "IsEnabledMessage", "IsEnabledMessageCompanion", "ColorUtils", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/helper/ScaleHelper;", "Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/CalendarViewAdapter;", "FlutterError", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/helper/ScaleHelper;)V", "ToggleMessageCompanion", "Landroid/graphics/Canvas;", "onDraw", "(Landroid/graphics/Canvas;)V", "WakelockPlusApi", "onSizeChanged", "(IIII)V", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "setPadding", "", "", "(Ljava/util/List;F)I", "(FF)V", "value", "enabledColor", "I", "getEnabledColor", "()I", "setEnabledColor", "(I)V", "disabledColor", "getDisabledColor", "setDisabledColor", "selectionTextColor", "getSelectionTextColor", "setSelectionTextColor", "selectionColor", "getSelectionColor", "setSelectionColor", "disclaimerSelectionColor", "getDisclaimerSelectionColor", "setDisclaimerSelectionColor", "rangeColor", "getRangeColor", "setRangeColor", "disclaimerColor", "getDisclaimerColor", "setDisclaimerColor", "textSize", CoreConstants.Wrapper.Type.FLUTTER, "getTextSize", "()F", "setTextSize", "(F)V", "disclaimerMargin", "getDisclaimerMargin", "setDisclaimerMargin", "itemSize", "getItemSize", "setItemSize", "selectionRadius", "getSelectionRadius", "setSelectionRadius", "selectionType", "getSelectionType", "setSelectionType", "calendarViewAdapter", "Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/CalendarViewAdapter;", "getCalendarViewAdapter", "()Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/CalendarViewAdapter;", "setCalendarViewAdapter", "(Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/CalendarViewAdapter;)V", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubEndListener;", "onScrubEndListener", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubEndListener;", "getOnScrubEndListener", "()Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubEndListener;", "setOnScrubEndListener", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubEndListener;)V", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubStartListener;", "onScrubStartListener", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubStartListener;", "getOnScrubStartListener", "()Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubStartListener;", "setOnScrubStartListener", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubStartListener;)V", "Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/IndexSelectedChangeListener;", "indexSelectedChangeListener", "Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/IndexSelectedChangeListener;", "getIndexSelectedChangeListener", "()Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/IndexSelectedChangeListener;", "setIndexSelectedChangeListener", "(Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/IndexSelectedChangeListener;)V", "ArtificialStackFrames", "Ljava/util/ArrayList;", "Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/CalendarView$dataSetObserver$1;", "Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/CalendarView$dataSetObserver$1;", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "ICustomTabsService", "ICustomTabsServiceDefault", "CoroutineDebuggingKt", "Landroid/graphics/RectF;", "Landroid/graphics/RectF;", "Landroid/graphics/Path;", "ICustomTabsCallback", "Landroid/graphics/Path;", "WakelockPlusApiCompanioncodec2", "", "Ljava/util/List;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Lkotlin/Pair;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCodec", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/helper/ScrubGestureDetector;", "ICustomTabsCallbackDefault", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/helper/ScrubGestureDetector;", "_BOUNDARY", "_CREATION", "ICustomTabsCallback_Parcel", "ICustomTabsCallbackStubProxy", "ICustomTabsCallbackStub", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CalendarView extends View implements ScrubGestureDetector.ScrubListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int ICustomTabsCallbackStub = 0;
    private static int ICustomTabsServiceStub = 1;
    private static int ICustomTabsServiceStubProxy = 0;
    private static int ICustomTabsService_Parcel = 1;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private ArrayList<Integer> ColorUtils;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final List<Pair<Float, Float>> WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final RectF ToggleMessage;

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    private final Paint WakelockPlusApi;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final List<Pair<Float, Float>> WakelockPlusApiCodec;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private final Path WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private ScrubGestureDetector ArtificialStackFrames;

    /* JADX INFO: renamed from: ICustomTabsCallbackStubProxy, reason: from kotlin metadata */
    private int ICustomTabsCallbackStub;

    /* JADX INFO: renamed from: ICustomTabsCallback_Parcel, reason: from kotlin metadata */
    private int _CREATION;

    /* JADX INFO: renamed from: ICustomTabsService, reason: from kotlin metadata */
    private final Paint IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ICustomTabsServiceDefault, reason: from kotlin metadata */
    private final Paint Messages_gKt;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final List<Path> WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final CalendarView$dataSetObserver$1 ColorUtilsCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Paint IsEnabledMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Paint FlutterError;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private int ICustomTabsCallback;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final Paint ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private int ICustomTabsService;
    private final Paint WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final List<Float> _BOUNDARY;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private int ICustomTabsCallback_Parcel;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2 */
    private float ICustomTabsServiceDefault;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private final List<Float> CoroutineDebuggingKt;

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    private ArrayList<RectF> ICustomTabsCallbackDefault;
    private CalendarViewAdapter calendarViewAdapter;
    private int disabledColor;
    private int disclaimerColor;
    private float disclaimerMargin;
    private int disclaimerSelectionColor;
    private int enabledColor;
    private IndexSelectedChangeListener indexSelectedChangeListener;
    private float itemSize;
    private OnScrubEndListener onScrubEndListener;
    private OnScrubStartListener onScrubStartListener;
    private int rangeColor;
    private int selectionColor;
    private float selectionRadius;
    private int selectionTextColor;
    private int selectionType;
    private float textSize;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i5;
        int i8 = i7 | i4;
        int i9 = (~i8) | (~(i7 | i));
        int i10 = (~((~i) | i7 | (~i4))) | (~(i5 | i4));
        int i11 = i5 + i4 + i3 + ((-540997959) * i2) + (162607451 * i6);
        int i12 = i11 * i11;
        int i13 = ((-612843245) * i5) + 1723858944 + (1667710703 * i4) + (i9 * (-1007206674)) + (1007206674 * i8) + ((-1007206674) * i10) + ((-1620049920) * i3) + ((-672137216) * i2) + (483393536 * i6) + (377683968 * i12);
        int i14 = (i5 * 228155117) + 240245784 + (i4 * 228155665) + (i9 * 274) + (i8 * (-274)) + (i10 * 274) + (i3 * 228155391) + (i2 * (-329950905)) + (i6 * (-2026639707)) + (i12 * 159186944);
        int i15 = i13 + (i14 * i14 * (-1451425792));
        if (i15 != 1) {
            return i15 != 2 ? i15 != 3 ? i15 != 4 ? FlutterError(objArr) : IsEnabledMessage(objArr) : IsEnabledMessageCompanion(objArr) : ColorUtils(objArr);
        }
        CalendarView calendarView = (CalendarView) objArr[0];
        ArrayList arrayList = (ArrayList) objArr[1];
        int i16 = 2 % 2;
        int i17 = ICustomTabsCallbackStub + 77;
        ICustomTabsServiceStub = i17 % 128;
        int i18 = i17 % 2;
        ColorUtils(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), 1934726890, new Object[]{calendarView, arrayList}, -1934726890, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils());
        int i19 = ICustomTabsCallbackStub + 121;
        ICustomTabsServiceStub = i19 % 128;
        int i20 = i19 % 2;
        return null;
    }

    public static final /* synthetic */ void ColorUtils(CalendarView calendarView, ArrayList arrayList) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 21;
        ICustomTabsServiceStub = i2 % 128;
        int i3 = i2 % 2;
        calendarView.IsEnabledMessageCompanion((ArrayList<Integer>) arrayList);
        if (i3 == 0) {
            int i4 = 47 / 0;
        }
    }

    public static final /* synthetic */ void ColorUtilsCompanion(CalendarView calendarView) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 25;
        ICustomTabsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        calendarView.ToggleMessage();
        int i4 = ICustomTabsCallbackStub + 45;
        ICustomTabsServiceStub = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static final /* synthetic */ void FlutterError(CalendarView calendarView) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub;
        int i3 = i2 + 59;
        ICustomTabsServiceStub = i3 % 128;
        int i4 = i3 % 2;
        calendarView.ICustomTabsServiceDefault = 1.0f;
        int i5 = i2 + 81;
        ICustomTabsServiceStub = i5 % 128;
        int i6 = i5 % 2;
    }

    public static final /* synthetic */ void IsEnabledMessage(CalendarView calendarView) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 105;
        ICustomTabsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), 2108652008, new Object[]{calendarView}, -2108652004, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils());
        int i4 = ICustomTabsCallbackStub + 23;
        ICustomTabsServiceStub = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setEnabledColor(int i) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsServiceStub + 109;
        ICustomTabsCallbackStub = i3 % 128;
        if (i3 % 2 == 0) {
            this.enabledColor = i;
            invalidate();
        } else {
            this.enabledColor = i;
            invalidate();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final void setDisabledColor(int i) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsCallbackStub + 109;
        ICustomTabsServiceStub = i3 % 128;
        int i4 = i3 % 2;
        this.disabledColor = i;
        invalidate();
        int i5 = ICustomTabsServiceStub + 67;
        ICustomTabsCallbackStub = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setSelectionTextColor(int i) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsServiceStub + 95;
        ICustomTabsCallbackStub = i3 % 128;
        if (i3 % 2 != 0) {
            this.selectionTextColor = i;
            invalidate();
            throw null;
        }
        this.selectionTextColor = i;
        invalidate();
        int i4 = ICustomTabsCallbackStub + 83;
        ICustomTabsServiceStub = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final void setSelectionColor(int i) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsServiceStub + 89;
        ICustomTabsCallbackStub = i3 % 128;
        int i4 = i3 % 2;
        this.selectionColor = i;
        invalidate();
        int i5 = ICustomTabsCallbackStub + 19;
        ICustomTabsServiceStub = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setDisclaimerSelectionColor(int i) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsServiceStub + 49;
        ICustomTabsCallbackStub = i3 % 128;
        if (i3 % 2 == 0) {
            this.disclaimerSelectionColor = i;
            invalidate();
        } else {
            this.disclaimerSelectionColor = i;
            invalidate();
            int i4 = 68 / 0;
        }
    }

    public final void setRangeColor(int i) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsCallbackStub + 95;
        ICustomTabsServiceStub = i3 % 128;
        if (i3 % 2 != 0) {
            this.rangeColor = i;
            invalidate();
        } else {
            this.rangeColor = i;
            invalidate();
            int i4 = 5 / 0;
        }
    }

    public final void setDisclaimerColor(int i) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsServiceStub + 29;
        ICustomTabsCallbackStub = i3 % 128;
        if (i3 % 2 == 0) {
            this.disclaimerColor = i;
            invalidate();
        } else {
            this.disclaimerColor = i;
            invalidate();
            int i4 = 3 / 0;
        }
    }

    public final void setTextSize(float f) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 95;
        ICustomTabsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        this.textSize = f;
        invalidate();
        int i4 = ICustomTabsCallbackStub + 55;
        ICustomTabsServiceStub = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setDisclaimerMargin(float f) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 55;
        ICustomTabsServiceStub = i2 % 128;
        if (i2 % 2 != 0) {
            this.disclaimerMargin = f;
            invalidate();
        } else {
            this.disclaimerMargin = f;
            invalidate();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final void setItemSize(float f) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 87;
        ICustomTabsCallbackStub = i2 % 128;
        if (i2 % 2 != 0) {
            this.itemSize = f;
            invalidate();
            int i3 = 12 / 0;
        } else {
            this.itemSize = f;
            invalidate();
        }
        int i4 = ICustomTabsCallbackStub + 91;
        ICustomTabsServiceStub = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final void setSelectionRadius(float f) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 9;
        ICustomTabsServiceStub = i2 % 128;
        int i3 = i2 % 2;
        this.selectionRadius = f;
        invalidate();
        int i4 = ICustomTabsCallbackStub + 85;
        ICustomTabsServiceStub = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setSelectionType(int i) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsCallbackStub + 73;
        ICustomTabsServiceStub = i3 % 128;
        int i4 = i3 % 2;
        this.selectionType = i;
        invalidate();
        int i5 = ICustomTabsCallbackStub + 119;
        ICustomTabsServiceStub = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x001a A[PHI: r1
      0x001a: PHI (r1v5 br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarViewAdapter) = 
      (r1v4 br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarViewAdapter)
      (r1v6 br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarViewAdapter)
     binds: [B:27:0x0018, B:24:0x0013] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setCalendarViewAdapter(br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarViewAdapter r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarView.ICustomTabsServiceStub
            int r1 = r1 + 1
            int r2 = r1 % 128
            br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarView.ICustomTabsCallbackStub = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L16
            br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarViewAdapter r1 = r4.calendarViewAdapter
            r3 = 6
            int r3 = r3 / 0
            if (r1 == 0) goto L37
            goto L1a
        L16:
            br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarViewAdapter r1 = r4.calendarViewAdapter
            if (r1 == 0) goto L37
        L1a:
            int r2 = r2 + 51
            int r3 = r2 % 128
            br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarView.ICustomTabsServiceStub = r3
            int r2 = r2 % r0
            if (r2 == 0) goto L2b
            br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarView$dataSetObserver$1 r0 = r4.ColorUtilsCompanion
            android.database.DataSetObserver r0 = (android.database.DataSetObserver) r0
            r1.IsEnabledMessageCompanion(r0)
            goto L37
        L2b:
            br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarView$dataSetObserver$1 r5 = r4.ColorUtilsCompanion
            android.database.DataSetObserver r5 = (android.database.DataSetObserver) r5
            r1.IsEnabledMessageCompanion(r5)
            r5 = 0
            r5.hashCode()
            throw r5
        L37:
            r4.calendarViewAdapter = r5
            if (r5 == 0) goto L42
            br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarView$dataSetObserver$1 r0 = r4.ColorUtilsCompanion
            android.database.DataSetObserver r0 = (android.database.DataSetObserver) r0
            r5.ColorUtils(r0)
        L42:
            r4.ToggleMessage()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarView.setCalendarViewAdapter(br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarViewAdapter):void");
    }

    private final void IsEnabledMessageCompanion(ArrayList<Integer> arrayList) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 33;
        ICustomTabsCallbackStub = i2 % 128;
        if (i2 % 2 != 0) {
            this.ColorUtils = arrayList;
            ToggleMessage();
            throw null;
        }
        this.ColorUtils = arrayList;
        ToggleMessage();
        int i3 = ICustomTabsServiceStub + 107;
        ICustomTabsCallbackStub = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarView$dataSetObserver$1] */
    public CalendarView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtils = new ArrayList<>();
        this.ColorUtilsCompanion = new DataSetObserver() { // from class: br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarView$dataSetObserver$1
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.database.DataSetObserver
            public final void onChanged() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 51;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                super.onChanged();
                CalendarView.ColorUtilsCompanion(this.ColorUtilsCompanion);
                int i4 = IsEnabledMessageCompanion + 47;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    throw null;
                }
            }

            @Override // android.database.DataSetObserver
            public final void onInvalidated() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 79;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                super.onInvalidated();
                CalendarView.IsEnabledMessage(this.ColorUtilsCompanion);
                int i4 = IsEnabledMessageCompanion + 69;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
            }
        };
        this.FlutterError = new Paint();
        this.IsEnabledMessage = new Paint();
        this.IsEnabledMessageCompanion = new Paint();
        this.Messages_gKt = new Paint(1);
        this.WakelockPlusApi = new Paint(1);
        this.WakelockPlusApiCompanion = new Paint(1);
        this.ToggleMessageCompanion = new Paint(1);
        this.ToggleMessage = new RectF();
        this.WakelockPlusApiCompanioncodec2 = new Path();
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new ArrayList();
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new ArrayList();
        this.WakelockPlusApiCodec = new ArrayList();
        this._BOUNDARY = new ArrayList();
        this.CoroutineDebuggingKt = new ArrayList();
        this.ICustomTabsCallbackDefault = new ArrayList<>();
        this._CREATION = Integer.MAX_VALUE;
        this.ICustomTabsCallback = Integer.MIN_VALUE;
        this.ICustomTabsCallbackStub = Integer.MAX_VALUE;
        this.ICustomTabsCallback_Parcel = Integer.MIN_VALUE;
        this.ICustomTabsService = -1;
        this.ICustomTabsServiceDefault = 1.0f;
        ColorUtilsCompanion(context, null, R.attr.IsEnabledMessageCompanion, R.style.IsEnabledMessageCompanion);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarView$dataSetObserver$1] */
    public CalendarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(attributeSet, "");
        this.ColorUtils = new ArrayList<>();
        this.ColorUtilsCompanion = new DataSetObserver() { // from class: br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarView$dataSetObserver$1
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.database.DataSetObserver
            public final void onChanged() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 51;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                super.onChanged();
                CalendarView.ColorUtilsCompanion(this.ColorUtilsCompanion);
                int i4 = IsEnabledMessageCompanion + 47;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    throw null;
                }
            }

            @Override // android.database.DataSetObserver
            public final void onInvalidated() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 79;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                super.onInvalidated();
                CalendarView.IsEnabledMessage(this.ColorUtilsCompanion);
                int i4 = IsEnabledMessageCompanion + 69;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
            }
        };
        this.FlutterError = new Paint();
        this.IsEnabledMessage = new Paint();
        this.IsEnabledMessageCompanion = new Paint();
        this.Messages_gKt = new Paint(1);
        this.WakelockPlusApi = new Paint(1);
        this.WakelockPlusApiCompanion = new Paint(1);
        this.ToggleMessageCompanion = new Paint(1);
        this.ToggleMessage = new RectF();
        this.WakelockPlusApiCompanioncodec2 = new Path();
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new ArrayList();
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new ArrayList();
        this.WakelockPlusApiCodec = new ArrayList();
        this._BOUNDARY = new ArrayList();
        this.CoroutineDebuggingKt = new ArrayList();
        this.ICustomTabsCallbackDefault = new ArrayList<>();
        this._CREATION = Integer.MAX_VALUE;
        this.ICustomTabsCallback = Integer.MIN_VALUE;
        this.ICustomTabsCallbackStub = Integer.MAX_VALUE;
        this.ICustomTabsCallback_Parcel = Integer.MIN_VALUE;
        this.ICustomTabsService = -1;
        this.ICustomTabsServiceDefault = 1.0f;
        ColorUtilsCompanion(context, attributeSet, R.attr.IsEnabledMessageCompanion, R.style.IsEnabledMessageCompanion);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarView$dataSetObserver$1] */
    public CalendarView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(attributeSet, "");
        this.ColorUtils = new ArrayList<>();
        this.ColorUtilsCompanion = new DataSetObserver() { // from class: br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarView$dataSetObserver$1
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.database.DataSetObserver
            public final void onChanged() {
                int i2 = 2 % 2;
                int i22 = IsEnabledMessageCompanion + 51;
                ColorUtils = i22 % 128;
                int i3 = i22 % 2;
                super.onChanged();
                CalendarView.ColorUtilsCompanion(this.ColorUtilsCompanion);
                int i4 = IsEnabledMessageCompanion + 47;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    throw null;
                }
            }

            @Override // android.database.DataSetObserver
            public final void onInvalidated() {
                int i2 = 2 % 2;
                int i22 = IsEnabledMessageCompanion + 79;
                ColorUtils = i22 % 128;
                int i3 = i22 % 2;
                super.onInvalidated();
                CalendarView.IsEnabledMessage(this.ColorUtilsCompanion);
                int i4 = IsEnabledMessageCompanion + 69;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
            }
        };
        this.FlutterError = new Paint();
        this.IsEnabledMessage = new Paint();
        this.IsEnabledMessageCompanion = new Paint();
        this.Messages_gKt = new Paint(1);
        this.WakelockPlusApi = new Paint(1);
        this.WakelockPlusApiCompanion = new Paint(1);
        this.ToggleMessageCompanion = new Paint(1);
        this.ToggleMessage = new RectF();
        this.WakelockPlusApiCompanioncodec2 = new Path();
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new ArrayList();
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new ArrayList();
        this.WakelockPlusApiCodec = new ArrayList();
        this._BOUNDARY = new ArrayList();
        this.CoroutineDebuggingKt = new ArrayList();
        this.ICustomTabsCallbackDefault = new ArrayList<>();
        this._CREATION = Integer.MAX_VALUE;
        this.ICustomTabsCallback = Integer.MIN_VALUE;
        this.ICustomTabsCallbackStub = Integer.MAX_VALUE;
        this.ICustomTabsCallback_Parcel = Integer.MIN_VALUE;
        this.ICustomTabsService = -1;
        this.ICustomTabsServiceDefault = 1.0f;
        ColorUtilsCompanion(context, attributeSet, i, i);
    }

    public static /* synthetic */ void setAttrs$default(CalendarView calendarView, AttributeSet attributeSet, int i, int i2, Object obj) {
        int i3 = 2 % 2;
        int i4 = ICustomTabsServiceStub + 31;
        int i5 = i4 % 128;
        ICustomTabsCallbackStub = i5;
        int i6 = i4 % 2;
        if ((i2 & 2) != 0) {
            int i7 = i5 + 121;
            ICustomTabsServiceStub = i7 % 128;
            i = i7 % 2 == 0 ? 1 : 0;
        }
        calendarView.setAttrs(attributeSet, i);
        int i8 = ICustomTabsCallbackStub + 27;
        ICustomTabsServiceStub = i8 % 128;
        if (i8 % 2 == 0) {
            throw null;
        }
    }

    public final void setAttrs(AttributeSet attrs, int defStyleAttr) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 73;
        ICustomTabsServiceStub = i2 % 128;
        if (i2 % 2 == 0) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            ColorUtilsCompanion(context, attrs, R.attr.IsEnabledMessageCompanion, defStyleAttr);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "");
        ColorUtilsCompanion(context2, attrs, R.attr.IsEnabledMessageCompanion, defStyleAttr);
        int i3 = ICustomTabsServiceStub + 23;
        ICustomTabsCallbackStub = i3 % 128;
        int i4 = i3 % 2;
    }

    private final void ColorUtilsCompanion(Context p0, AttributeSet p1, int p2, int p3) {
        int i = 2 % 2;
        TypedArray typedArrayObtainStyledAttributes = p0.obtainStyledAttributes(p1, R.styleable.IPostMessageService, p2, p3);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setEnabledColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IPostMessageServiceStubProxy, ViewExtensionsKt.FlutterError(p0, android.R.attr.textColorPrimary)));
        setDisabledColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IPostMessageServiceDefault, ViewExtensionsKt.FlutterError(p0, android.R.attr.textColorSecondary)));
        setSelectionColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IPostMessageService_Parcel, ViewExtensionsKt.FlutterError(p0, R.attr.ColorUtils)));
        setDisclaimerSelectionColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IEngagementSignalsCallbackStubProxy, ViewExtensionsKt.FlutterError(p0, R.attr.ColorUtils)));
        setSelectionTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.ITrustedWebActivityCallbackStub, ViewExtensionsKt.FlutterError(p0, R.attr.IsEnabledMessage)));
        setRangeColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IPostMessageServiceStub, ViewExtensionsKt.FlutterError(p0, R.attr.FlutterError)));
        setDisclaimerColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IEngagementSignalsCallbackStub, ViewExtensionsKt.FlutterError(p0, R.attr.ColorUtils)));
        setTextSize(typedArrayObtainStyledAttributes.getDimension(R.styleable.ITrustedWebActivityCallback_Parcel, getResources().getDimension(R.dimen.ColorUtils)));
        setDisclaimerMargin(typedArrayObtainStyledAttributes.getDimension(R.styleable.IEngagementSignalsCallback_Parcel, 0.0f));
        setSelectionRadius(typedArrayObtainStyledAttributes.getDimension(R.styleable.ITrustedWebActivityCallback, getResources().getDimension(R.dimen.FlutterError)));
        setItemSize(typedArrayObtainStyledAttributes.getDimension(R.styleable.ITrustedWebActivityCallbackDefault, getResources().getDimension(R.dimen.IsEnabledMessage)));
        setSelectionType(typedArrayObtainStyledAttributes.getInt(R.styleable.ITrustedWebActivityServiceDefault, 0));
        typedArrayObtainStyledAttributes.recycle();
        setCalendarViewAdapter(new CalendarViewAdapter());
        Messages_gKt();
        WakelockPlusApiCompanion();
        ToggleMessage();
        int i2 = ICustomTabsServiceStub + 101;
        ICustomTabsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
    }

    private final void Messages_gKt() {
        int i = 2 % 2;
        Paint paint = this.FlutterError;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(this.enabledColor);
        paint.setTextSize(this.textSize);
        Paint paint2 = this.IsEnabledMessage;
        paint2.setAntiAlias(true);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setColor(this.disabledColor);
        paint2.setTextSize(this.textSize);
        Paint paint3 = this.IsEnabledMessageCompanion;
        paint3.setAntiAlias(true);
        paint3.setStyle(Paint.Style.FILL);
        paint3.setColor(this.selectionTextColor);
        paint3.setTextSize(this.textSize);
        Paint paint4 = this.Messages_gKt;
        paint4.setStyle(Paint.Style.FILL_AND_STROKE);
        paint4.setColor(this.selectionColor);
        paint4.setStrokeCap(Paint.Cap.SQUARE);
        paint4.setPathEffect(new CornerPathEffect(this.selectionRadius));
        Paint paint5 = this.WakelockPlusApi;
        paint5.setStyle(Paint.Style.FILL_AND_STROKE);
        paint5.setColor(this.rangeColor);
        paint5.setStrokeCap(Paint.Cap.SQUARE);
        Paint paint6 = this.WakelockPlusApiCompanion;
        paint6.setStyle(Paint.Style.FILL);
        paint6.setColor(this.selectionColor);
        paint6.setStrokeCap(Paint.Cap.SQUARE);
        Paint paint7 = this.ToggleMessageCompanion;
        paint7.setStyle(Paint.Style.FILL);
        paint7.setColor(this.disclaimerSelectionColor);
        paint7.setStrokeCap(Paint.Cap.SQUARE);
        int i2 = ICustomTabsServiceStub + 71;
        ICustomTabsCallbackStub = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        ScrubGestureDetector scrubGestureDetector = new ScrubGestureDetector(this, new Handler(), ViewConfiguration.get(getContext()).getScaledTouchSlop(), 50L);
        this.ArtificialStackFrames = scrubGestureDetector;
        scrubGestureDetector.IsEnabledMessage(true);
        setOnTouchListener(this.ArtificialStackFrames);
        int i2 = ICustomTabsCallbackStub + 109;
        ICustomTabsServiceStub = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private final void ToggleMessage() {
        int i;
        CalendarViewAdapter calendarViewAdapter;
        int i2;
        ScaleHelper scaleHelper;
        int i3;
        float f;
        float f2;
        float f3;
        float f4;
        int i4 = 2;
        int i5 = 2 % 2;
        IsEnabledMessageCompanion();
        CalendarViewAdapter calendarViewAdapter2 = this.calendarViewAdapter;
        if (calendarViewAdapter2 != null) {
            RectF rectF = this.ToggleMessage;
            int i6 = 0;
            ScaleHelper scaleHelper2 = new ScaleHelper(calendarViewAdapter2, rectF, rectF.right / 7.0f, false);
            int i7 = 0;
            while (true) {
                i = 7;
                if (i7 >= 7) {
                    break;
                }
                this._BOUNDARY.add(Float.valueOf(scaleHelper2.FlutterError(i7)));
                i7++;
            }
            if (this.selectionType == 2 && this._CREATION < Integer.MAX_VALUE) {
                int i8 = ICustomTabsServiceStub;
                int i9 = i8 + 97;
                ICustomTabsCallbackStub = i9 % 128;
                if (i9 % 2 != 0) {
                    throw null;
                }
                if (this.ICustomTabsCallbackStub < Integer.MAX_VALUE && this.ICustomTabsCallback > Integer.MIN_VALUE) {
                    int i10 = i8 + 125;
                    ICustomTabsCallbackStub = i10 % 128;
                    int i11 = i10 % 2;
                    if (this.ICustomTabsCallback_Parcel > Integer.MIN_VALUE) {
                        int i12 = i8 + 97;
                        ICustomTabsCallbackStub = i12 % 128;
                        int i13 = i12 % 2;
                        FlutterError(scaleHelper2);
                    }
                }
            }
            int iColorUtilsCompanion = calendarViewAdapter2.ColorUtilsCompanion();
            int i14 = 0;
            int i15 = 0;
            while (i14 < iColorUtilsCompanion) {
                float fIsEnabledMessageCompanion = scaleHelper2.IsEnabledMessageCompanion(i14);
                this.CoroutineDebuggingKt.add(Float.valueOf(fIsEnabledMessageCompanion));
                int i16 = i6;
                while (i16 < i) {
                    float fFlutterError = scaleHelper2.FlutterError(i16) - getResources().getDimension(R.dimen.IsEnabledMessageCompanion);
                    DayVO dayVOColorUtilsCompanion = calendarViewAdapter2.ColorUtilsCompanion(i15);
                    Path path = new Path();
                    Rect rect = new Rect();
                    if (dayVOColorUtilsCompanion.getEnabled()) {
                        int i17 = ICustomTabsCallbackStub + 35;
                        ICustomTabsServiceStub = i17 % 128;
                        int i18 = i17 % i4;
                        this.FlutterError.getTextBounds("00", 0, i4, rect);
                    } else {
                        this.IsEnabledMessage.getTextBounds("00", i6, i4, rect);
                    }
                    if (this.ColorUtils.contains(Integer.valueOf(i15))) {
                        int i19 = ICustomTabsCallbackStub + 65;
                        ICustomTabsServiceStub = i19 % 128;
                        if (i19 % i4 == 0) {
                            f3 = (rect.top - 3) + fIsEnabledMessageCompanion;
                            f = (rect.right >> i4) / fFlutterError;
                            if (this.ColorUtils.indexOf(Integer.valueOf(i15)) != this.ColorUtils.size() - 1) {
                                f2 = 2.0f;
                                f4 = this.itemSize / f2;
                            }
                            f4 = (this.itemSize / 2.0f) * this.ICustomTabsServiceDefault;
                        } else {
                            float f5 = (rect.top / 2) + fIsEnabledMessageCompanion;
                            f = (rect.right / 2) + fFlutterError;
                            if (this.ColorUtils.indexOf(Integer.valueOf(i15)) == this.ColorUtils.size() - 1) {
                                f3 = f5;
                                f4 = (this.itemSize / 2.0f) * this.ICustomTabsServiceDefault;
                            } else {
                                f2 = 2.0f;
                                f3 = f5;
                                f4 = this.itemSize / f2;
                            }
                        }
                        calendarViewAdapter = calendarViewAdapter2;
                        i2 = iColorUtilsCompanion;
                        scaleHelper = scaleHelper2;
                        this.ICustomTabsCallbackDefault.add(new RectF(f - f4, f3 - f4, f + f4, f3 + f4));
                    } else {
                        calendarViewAdapter = calendarViewAdapter2;
                        i2 = iColorUtilsCompanion;
                        scaleHelper = scaleHelper2;
                    }
                    path.addRect(new RectF(fFlutterError, fIsEnabledMessageCompanion, this.itemSize + fFlutterError, fIsEnabledMessageCompanion), Path.Direction.CW);
                    if (!dayVOColorUtilsCompanion.getDisclaimer()) {
                        i3 = 2;
                    } else if (this.ColorUtils.contains(Integer.valueOf(i15))) {
                        this.WakelockPlusApiCodec.add(new Pair<>(Float.valueOf(fFlutterError + (rect.right / 2)), Float.valueOf(this.disclaimerMargin + fIsEnabledMessageCompanion)));
                        i3 = 2;
                    } else {
                        i3 = 2;
                        this.WakelockPlusApiCompanionExternalSyntheticLambda0.add(new Pair<>(Float.valueOf(fFlutterError + (rect.right / 2)), Float.valueOf(this.disclaimerMargin + fIsEnabledMessageCompanion)));
                    }
                    this.WakelockPlusApiCompanionExternalSyntheticLambda1.add(path);
                    i15++;
                    i16++;
                    i4 = i3;
                    calendarViewAdapter2 = calendarViewAdapter;
                    iColorUtilsCompanion = i2;
                    scaleHelper2 = scaleHelper;
                    i = 7;
                    i6 = 0;
                }
                i14++;
                i = 7;
                i6 = 0;
            }
        }
        invalidate();
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        CalendarViewAdapter calendarViewAdapter;
        int i;
        CalendarView calendarView = (CalendarView) objArr[0];
        ArrayList arrayList = (ArrayList) objArr[1];
        int i2 = 2 % 2;
        int i3 = ICustomTabsServiceStub + 83;
        ICustomTabsCallbackStub = i3 % 128;
        if (i3 % 2 != 0) {
            calendarViewAdapter = calendarView.calendarViewAdapter;
            int i4 = 17 / 0;
            if (calendarViewAdapter == null) {
                return null;
            }
        } else {
            calendarViewAdapter = calendarView.calendarViewAdapter;
            if (calendarViewAdapter == null) {
                return null;
            }
        }
        if (arrayList.size() == 2) {
            Object obj = arrayList.get(0);
            Intrinsics.checkNotNullExpressionValue(obj, "");
            int iIntValue = ((Number) obj).intValue();
            int iIntValue2 = ((Number) arrayList.get(0)).intValue();
            int size = calendarViewAdapter.FlutterError().size();
            if (iIntValue2 <= size) {
                while (true) {
                    if (!calendarViewAdapter.FlutterError().get(iIntValue2).getEnabled()) {
                        if (iIntValue2 == size) {
                            break;
                        }
                        iIntValue2++;
                    } else {
                        iIntValue = iIntValue2;
                        break;
                    }
                }
            }
            double dCeil = Math.ceil(((double) iIntValue) / 7.0d);
            if (dCeil > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                int i5 = ICustomTabsCallbackStub + 27;
                ICustomTabsServiceStub = i5 % 128;
                int i6 = i5 % 2;
                i = ((int) dCeil) - 1;
            } else {
                i = 0;
            }
            calendarView.ICustomTabsCallbackStub = i;
            calendarView._CREATION = iIntValue - (i * CalendarViewAdapter.ColorUtils());
            double dCeil2 = Math.ceil(((double) ((Number) arrayList.get(1)).intValue()) / 7.0d);
            calendarView.ICustomTabsCallback_Parcel = dCeil2 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? ((int) dCeil2) - 1 : 0;
            calendarView.ICustomTabsCallback = ((Number) arrayList.get(1)).intValue() - (calendarView.ICustomTabsCallback_Parcel * CalendarViewAdapter.ColorUtils());
        } else {
            calendarView.ColorUtils();
        }
        calendarView.ToggleMessage();
        return null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        CalendarView calendarView = (CalendarView) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 105;
        ICustomTabsCallbackStub = i2 % 128;
        if (i2 % 2 != 0) {
            calendarView.IsEnabledMessageCompanion();
            calendarView.ColorUtils.clear();
            calendarView.ColorUtils();
            calendarView.invalidate();
            int i3 = 21 / 0;
            return null;
        }
        calendarView.IsEnabledMessageCompanion();
        calendarView.ColorUtils.clear();
        calendarView.ColorUtils();
        calendarView.invalidate();
        return null;
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 61;
        ICustomTabsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1.clear();
        this._BOUNDARY.clear();
        this.CoroutineDebuggingKt.clear();
        this.ICustomTabsCallbackDefault.clear();
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.clear();
        this.WakelockPlusApiCodec.clear();
        this.WakelockPlusApiCompanioncodec2.reset();
        int i4 = ICustomTabsCallbackStub + 83;
        ICustomTabsServiceStub = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 4 / 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void FlutterError(br.com.xpinc.stock.widget.xpviewcomponents.chart.helper.ScaleHelper r22) {
        /*
            r21 = this;
            r0 = r21
            r1 = r22
            r2 = 2
            int r3 = r2 % r2
            android.graphics.Rect r3 = new android.graphics.Rect
            r3.<init>()
            android.graphics.Paint r4 = r0.FlutterError
            java.lang.String r5 = "00"
            r6 = 0
            r4.getTextBounds(r5, r6, r2, r3)
            int r4 = r0.ICustomTabsCallbackStub
            int r5 = r0.ICustomTabsCallback_Parcel
            if (r4 > r5) goto L9d
        L1a:
            float r7 = (float) r4
            float r7 = r1.IsEnabledMessageCompanion(r7)
            int r8 = r3.top
            int r8 = r8 / r2
            float r8 = (float) r8
            float r7 = r7 + r8
            int r8 = r0.ICustomTabsCallbackStub
            int r9 = r0.ICustomTabsCallback_Parcel
            if (r8 == r9) goto L37
            int r9 = br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarView.ICustomTabsCallbackStub
            int r9 = r9 + 15
            int r10 = r9 % 128
            br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarView.ICustomTabsServiceStub = r10
            int r9 = r9 % r2
            if (r4 == r8) goto L37
            r8 = 0
            goto L54
        L37:
            if (r4 >= r8) goto L51
            int r8 = r0._CREATION
            int r9 = r0.ICustomTabsService
            if (r8 >= r9) goto L51
            int r8 = br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarView.ICustomTabsServiceStub
            int r8 = r8 + 85
            int r10 = r8 % 128
            br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarView.ICustomTabsCallbackStub = r10
            int r8 = r8 % r2
            if (r8 == 0) goto L4f
            float r8 = (float) r9
            r9 = 95
            int r9 = r9 / r6
            goto L54
        L4f:
            float r8 = (float) r9
            goto L54
        L51:
            int r8 = r0._CREATION
            float r8 = (float) r8
        L54:
            float r8 = r1.FlutterError(r8)
            int r9 = r3.right
            int r9 = r9 / r2
            float r9 = (float) r9
            float r10 = r0.itemSize
            r11 = 1073741824(0x40000000, float:2.0)
            float r10 = r10 / r11
            int r12 = r0.ICustomTabsCallback_Parcel
            if (r4 >= r12) goto L73
            int r12 = br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarViewAdapter.ColorUtils()
            int r13 = br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarView.ICustomTabsCallbackStub
            int r13 = r13 + 109
        L6d:
            int r14 = r13 % 128
            br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarView.ICustomTabsServiceStub = r14
            int r13 = r13 % r2
            goto L7a
        L73:
            int r12 = r0.ICustomTabsCallback
            int r13 = br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarView.ICustomTabsCallbackStub
            int r13 = r13 + 15
            goto L6d
        L7a:
            float r12 = (float) r12
            float r12 = r1.FlutterError(r12)
            int r13 = r3.right
            int r13 = r13 / r2
            float r13 = (float) r13
            float r14 = r0.itemSize
            float r14 = r14 / r11
            android.graphics.Path r15 = r0.WakelockPlusApiCompanioncodec2
            android.graphics.Path$Direction r20 = android.graphics.Path.Direction.CW
            float r8 = r8 + r9
            float r16 = r8 - r10
            float r17 = r7 - r14
            float r12 = r12 + r13
            float r18 = r12 + r14
            float r19 = r7 + r14
            r15.addRect(r16, r17, r18, r19, r20)
            if (r4 == r5) goto L9d
            int r4 = r4 + 1
            goto L1a
        L9d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarView.FlutterError(br.com.xpinc.stock.widget.xpviewcomponents.chart.helper.ScaleHelper):void");
    }

    private static final void FlutterError(CalendarView calendarView, ValueAnimator valueAnimator) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 73;
        ICustomTabsServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(calendarView, "");
        Intrinsics.checkNotNullParameter(valueAnimator, "");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "");
        calendarView.ICustomTabsServiceDefault = ((Float) animatedValue).floatValue();
        calendarView.ToggleMessage();
        int i4 = ICustomTabsCallbackStub + 87;
        ICustomTabsServiceStub = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private final void ToggleMessageCompanion() {
        int i = 2 % 2;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.6f, 1.0f);
        valueAnimatorOfFloat.setDuration(100L);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarView$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 113;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                CalendarView.IsEnabledMessage(this.ColorUtilsCompanion, valueAnimator);
                int i5 = ColorUtils + 113;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 42 / 0;
                }
            }
        });
        valueAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarView$doSelectedAnimation$2
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator p0) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 115;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    Intrinsics.checkNotNullParameter(p0, "");
                    CalendarView.FlutterError(this.ColorUtils);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                Intrinsics.checkNotNullParameter(p0, "");
                CalendarView.FlutterError(this.ColorUtils);
                int i4 = IsEnabledMessage + 51;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 44 / 0;
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator p0) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 113;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                CalendarView.FlutterError(this.ColorUtils);
                int i5 = IsEnabledMessageCompanion + 19;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator p0) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 89;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                if (i4 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator p0) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 71;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                if (i4 != 0) {
                    throw null;
                }
                int i5 = IsEnabledMessage + 79;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 89 / 0;
                }
            }
        });
        valueAnimatorOfFloat.start();
        int i2 = ICustomTabsCallbackStub + 29;
        ICustomTabsServiceStub = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // android.view.View
    protected final void onDraw(Canvas p0) {
        String text;
        String string;
        Paint paint;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onDraw(p0);
        p0.drawPath(this.WakelockPlusApiCompanioncodec2, this.WakelockPlusApi);
        Iterator<T> it = this.ICustomTabsCallbackDefault.iterator();
        while (it.hasNext()) {
            p0.drawRect((RectF) it.next(), this.Messages_gKt);
        }
        Iterator<T> it2 = this.WakelockPlusApiCompanionExternalSyntheticLambda1.iterator();
        int i2 = 0;
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            int i3 = ICustomTabsServiceStub + 49;
            ICustomTabsCallbackStub = i3 % 128;
            int i4 = i3 % 2;
            Object next = it2.next();
            if (i2 < 0) {
                int i5 = ICustomTabsServiceStub + 11;
                ICustomTabsCallbackStub = i5 % 128;
                int i6 = i5 % 2;
                CollectionsKt.throwIndexOverflow();
            }
            Path path = (Path) next;
            CalendarViewAdapter calendarViewAdapter = this.calendarViewAdapter;
            DayVO dayVOColorUtilsCompanion = calendarViewAdapter != null ? calendarViewAdapter.ColorUtilsCompanion(i2) : null;
            if (dayVOColorUtilsCompanion == null || (text = dayVOColorUtilsCompanion.getText()) == null) {
                text = "";
            }
            if (text.length() >= 2) {
                int i7 = ICustomTabsServiceStub + 39;
                ICustomTabsCallbackStub = i7 % 128;
                int i8 = i7 % 2;
                string = text;
            } else {
                String text2 = dayVOColorUtilsCompanion != null ? dayVOColorUtilsCompanion.getText() : null;
                StringBuilder sb = new StringBuilder(" ");
                sb.append(text2);
                string = sb.toString();
            }
            if (this.ColorUtils.contains(Integer.valueOf(i2))) {
                paint = this.IsEnabledMessageCompanion;
                int i9 = ICustomTabsServiceStub + 53;
                ICustomTabsCallbackStub = i9 % 128;
                int i10 = i9 % 2;
            } else if (dayVOColorUtilsCompanion == null || !dayVOColorUtilsCompanion.getEnabled()) {
                paint = this.IsEnabledMessage;
            } else {
                int i11 = ICustomTabsServiceStub + 65;
                ICustomTabsCallbackStub = i11 % 128;
                int i12 = i11 % 2;
                paint = this.FlutterError;
            }
            p0.drawTextOnPath(string, path, 0.0f, 0.0f, paint);
            i2++;
        }
        Iterator<T> it3 = this.WakelockPlusApiCompanionExternalSyntheticLambda0.iterator();
        while (it3.hasNext()) {
            int i13 = ICustomTabsServiceStub + 53;
            ICustomTabsCallbackStub = i13 % 128;
            if (i13 % 2 != 0) {
                Pair pair = (Pair) it3.next();
                p0.drawCircle(((Number) pair.getFirst()).floatValue(), ((Number) pair.getSecond()).floatValue(), 5.0f, this.WakelockPlusApiCompanion);
                throw null;
            }
            Pair pair2 = (Pair) it3.next();
            p0.drawCircle(((Number) pair2.getFirst()).floatValue(), ((Number) pair2.getSecond()).floatValue(), 5.0f, this.WakelockPlusApiCompanion);
        }
        Iterator<T> it4 = this.WakelockPlusApiCodec.iterator();
        while (it4.hasNext()) {
            int i14 = ICustomTabsServiceStub + 37;
            ICustomTabsCallbackStub = i14 % 128;
            int i15 = i14 % 2;
            Pair pair3 = (Pair) it4.next();
            p0.drawCircle(((Number) pair3.getFirst()).floatValue(), ((Number) pair3.getSecond()).floatValue(), 5.0f, this.ToggleMessageCompanion);
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        CalendarView calendarView = (CalendarView) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 43;
        ICustomTabsServiceStub = i2 % 128;
        int i3 = i2 % 2;
        calendarView.ToggleMessage.set(calendarView.getPaddingStart(), calendarView.getPaddingTop(), calendarView.getWidth() - calendarView.getPaddingEnd(), calendarView.getHeight() - calendarView.getPaddingBottom());
        calendarView.ToggleMessage();
        int i4 = ICustomTabsServiceStub + 81;
        ICustomTabsCallbackStub = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        CalendarView calendarView = (CalendarView) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        int iIntValue2 = ((Number) objArr[2]).intValue();
        int iIntValue3 = ((Number) objArr[3]).intValue();
        int iIntValue4 = ((Number) objArr[4]).intValue();
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 91;
        ICustomTabsCallbackStub = i2 % 128;
        if (i2 % 2 == 0) {
            super.onSizeChanged(iIntValue, iIntValue2, iIntValue3, iIntValue4);
            ColorUtils(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), 1016547683, new Object[]{calendarView}, -1016547681, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils());
            int i3 = ICustomTabsServiceStub + 117;
            ICustomTabsCallbackStub = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 95 / 0;
            }
            return null;
        }
        super.onSizeChanged(iIntValue, iIntValue2, iIntValue3, iIntValue4);
        ColorUtils(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), 1016547683, new Object[]{calendarView}, -1016547681, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils());
        throw null;
    }

    @Override // android.view.View
    public final void setPadding(int i, int top, int i2, int bottom) {
        int i3 = 2 % 2;
        int i4 = ICustomTabsServiceStub + 89;
        ICustomTabsCallbackStub = i4 % 128;
        int i5 = i4 % 2;
        super.setPadding(i, top, i2, bottom);
        ColorUtils(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), 1016547683, new Object[]{this}, -1016547681, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils());
        int i6 = ICustomTabsCallbackStub + 15;
        ICustomTabsServiceStub = i6 % 128;
        if (i6 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static int IsEnabledMessageCompanion(List<Float> p0, float p1) {
        int i = 2 % 2;
        int iBinarySearch = Collections.binarySearch(p0, Float.valueOf(p1));
        if (iBinarySearch >= 0) {
            return iBinarySearch;
        }
        int i2 = (-1) - iBinarySearch;
        if (i2 != 0) {
            if (i2 == p0.size()) {
                return (-2) - iBinarySearch;
            }
            int i3 = (-2) - iBinarySearch;
            if (p0.get(i2).floatValue() - p1 <= p1 - p0.get(i3).floatValue()) {
                return i2;
            }
            int i4 = ICustomTabsServiceStub + 121;
            ICustomTabsCallbackStub = i4 % 128;
            int i5 = i4 % 2;
            return i3;
        }
        int i6 = ICustomTabsCallbackStub;
        int i7 = i6 + 65;
        ICustomTabsServiceStub = i7 % 128;
        int i8 = i7 % 2;
        int i9 = i6 + 61;
        ICustomTabsServiceStub = i9 % 128;
        if (i9 % 2 == 0) {
            int i10 = 59 / 0;
        }
        return i2;
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.chart.helper.ScrubGestureDetector.ScrubListener
    public final void FlutterError(float p0, float p1) {
        int iColorUtils;
        DayVO dayVOColorUtilsCompanion;
        OnScrubStartListener onScrubStartListener;
        int i = 2 % 2;
        int iIsEnabledMessageCompanion = IsEnabledMessageCompanion(this._BOUNDARY, p0);
        int iIsEnabledMessageCompanion2 = IsEnabledMessageCompanion(this.CoroutineDebuggingKt, p1);
        if (this.calendarViewAdapter != null) {
            int i2 = ICustomTabsCallbackStub + 97;
            ICustomTabsServiceStub = i2 % 128;
            int i3 = i2 % 2;
            iColorUtils = CalendarViewAdapter.ColorUtils();
        } else {
            iColorUtils = 0;
        }
        int i4 = ((iIsEnabledMessageCompanion + 1) + (iColorUtils * iIsEnabledMessageCompanion2)) - 1;
        CalendarViewAdapter calendarViewAdapter = this.calendarViewAdapter;
        if (calendarViewAdapter == null || (dayVOColorUtilsCompanion = calendarViewAdapter.ColorUtilsCompanion(i4)) == null) {
            return;
        }
        Object obj = null;
        if (!dayVOColorUtilsCompanion.getEnabled()) {
            dayVOColorUtilsCompanion = null;
        }
        if (dayVOColorUtilsCompanion != null) {
            int i5 = this.selectionType;
            if (i5 == 0) {
                this.ColorUtils.clear();
                this.ColorUtils.add(Integer.valueOf(i4));
                return;
            }
            if (i5 == 1) {
                this.ColorUtils.add(Integer.valueOf(i4));
                return;
            }
            if (i5 != 2) {
                int i6 = ICustomTabsCallbackStub + 125;
                ICustomTabsServiceStub = i6 % 128;
                if (i6 % 2 != 0) {
                    this.ColorUtils.clear();
                    this.ColorUtils.add(Integer.valueOf(i4));
                    return;
                } else {
                    this.ColorUtils.clear();
                    this.ColorUtils.add(Integer.valueOf(i4));
                    throw null;
                }
            }
            if (iIsEnabledMessageCompanion < this._CREATION) {
                this._CREATION = iIsEnabledMessageCompanion;
            } else {
                this.ICustomTabsCallback = iIsEnabledMessageCompanion;
            }
            if (iIsEnabledMessageCompanion2 < this.ICustomTabsCallbackStub) {
                this.ICustomTabsCallbackStub = iIsEnabledMessageCompanion2;
            } else {
                this.ICustomTabsCallback_Parcel = iIsEnabledMessageCompanion2;
            }
            if (this.ColorUtils.contains(Integer.valueOf(i4)) && (onScrubStartListener = this.onScrubStartListener) != null) {
                onScrubStartListener.IsEnabledMessageCompanion();
            }
            ArrayList<Integer> arrayList = this.ColorUtils;
            if ((arrayList instanceof Collection) && arrayList.isEmpty()) {
                this.ColorUtils.clear();
                this.ColorUtils.add(Integer.valueOf(i4));
                this.ICustomTabsService = iIsEnabledMessageCompanion;
            } else {
                Iterator<T> it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((Number) it.next()).intValue() <= i4) {
                        int i7 = ICustomTabsCallbackStub + 17;
                        ICustomTabsServiceStub = i7 % 128;
                        if (i7 % 2 != 0 ? this.ColorUtils.size() == 2 : this.ColorUtils.size() == 5) {
                            this.ColorUtils.set(1, Integer.valueOf(i4));
                        } else if (this.ColorUtils.size() == 0) {
                            this.ICustomTabsService = iIsEnabledMessageCompanion;
                            if (!this.ColorUtils.contains(Integer.valueOf(i4))) {
                                int i8 = ICustomTabsCallbackStub + 11;
                                ICustomTabsServiceStub = i8 % 128;
                                if (i8 % 2 == 0) {
                                    this.ColorUtils.add(Integer.valueOf(i4));
                                    obj.hashCode();
                                    throw null;
                                }
                                this.ColorUtils.add(Integer.valueOf(i4));
                            }
                        } else if (!this.ColorUtils.contains(Integer.valueOf(i4))) {
                            this.ColorUtils.add(Integer.valueOf(i4));
                        }
                    }
                }
                this.ColorUtils.clear();
                this.ColorUtils.add(Integer.valueOf(i4));
                this.ICustomTabsService = iIsEnabledMessageCompanion;
            }
            this.ICustomTabsServiceDefault = 0.6f;
            ToggleMessage();
        }
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.chart.helper.ScrubGestureDetector.ScrubListener
    public final void FlutterError() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 13;
        ICustomTabsCallbackStub = i2 % 128;
        if (i2 % 2 != 0) {
            if (this.selectionType != 2) {
                return;
            }
        } else if (this.selectionType != 2) {
            return;
        }
        if (this.ColorUtils.size() >= 2) {
            ColorUtils();
            this.ColorUtils.clear();
            int i3 = ICustomTabsCallbackStub + 111;
            ICustomTabsServiceStub = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 2 % 3;
            }
        }
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.chart.helper.ScrubGestureDetector.ScrubListener
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 95;
        ICustomTabsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessageCompanion();
        IndexSelectedChangeListener indexSelectedChangeListener = this.indexSelectedChangeListener;
        if (indexSelectedChangeListener != null) {
            int i4 = ICustomTabsCallbackStub + 9;
            ICustomTabsServiceStub = i4 % 128;
            int i5 = i4 % 2;
            indexSelectedChangeListener.ColorUtilsCompanion(this.ColorUtils);
        }
        OnScrubEndListener onScrubEndListener = this.onScrubEndListener;
        if (onScrubEndListener != null) {
            onScrubEndListener.ColorUtils();
            int i6 = ICustomTabsServiceStub + 85;
            ICustomTabsCallbackStub = i6 % 128;
            int i7 = i6 % 2;
        }
    }

    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ/\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\rH\u0007¢\u0006\u0004\b\t\u0010\u000eJ/\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\rH\u0007¢\u0006\u0004\b\u000f\u0010\u000eJ'\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010H\u0007¢\u0006\u0004\b\t\u0010\u0012J!\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0007¢\u0006\u0004\b\u000f\u0010\u0019"}, d2 = {"Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/CalendarView$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/CalendarView;", "p0", "Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/CalendarViewAdapter;", "p1", "", "IsEnabledMessage", "(Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/CalendarView;Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/CalendarViewAdapter;)V", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ColorUtilsCompanion;", "(Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/CalendarView;Ljava/util/ArrayList;)V", "FlutterError", "", "Lbr/com/xpinc/stock/commonsui/calendar/component/data/model/DayVO;", "(Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/CalendarView;Ljava/util/List;)V", "Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/IndexSelectedChangeListener;", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/CalendarView;Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/IndexSelectedChangeListener;)V", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubStartListener;", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubEndListener;", "p2", "(Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/CalendarView;Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubStartListener;Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/listener/OnScrubEndListener;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        @BindingAdapter({"adapter"})
        @JvmStatic
        public static void IsEnabledMessage(CalendarView p0, CalendarViewAdapter p1) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 63;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 != null) {
                int i4 = ColorUtils + 117;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                p0.setCalendarViewAdapter(p1);
            }
        }

        @BindingAdapter({"indexSelected"})
        @JvmStatic
        public static void IsEnabledMessage(CalendarView p0, ArrayList<Integer> p1) {
            int i = 2 % 2;
            int i2 = ColorUtils + 119;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Intrinsics.checkNotNullParameter(p1, "");
                CalendarView.ColorUtils(p0, p1);
            } else {
                Intrinsics.checkNotNullParameter(p0, "");
                Intrinsics.checkNotNullParameter(p1, "");
                CalendarView.ColorUtils(p0, p1);
                int i3 = 86 / 0;
            }
        }

        @BindingAdapter({"rangeSelected"})
        @JvmStatic
        public static void FlutterError(CalendarView p0, ArrayList<Integer> p1) {
            int i = 2 % 2;
            int i2 = ColorUtils + 99;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            CalendarView.ColorUtils(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), 837200300, new Object[]{p0, p1}, -837200299, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils());
            int i4 = ColorUtils + 39;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }

        @BindingAdapter({"days"})
        @JvmStatic
        public static void IsEnabledMessage(CalendarView p0, List<DayVO> p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 != null) {
                int i2 = IsEnabledMessageCompanion + 107;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                CalendarViewAdapter calendarViewAdapter = p0.getCalendarViewAdapter();
                if (calendarViewAdapter != null) {
                    int i4 = ColorUtils + 25;
                    IsEnabledMessageCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    calendarViewAdapter.ColorUtilsCompanion(p1);
                    if (i5 != 0) {
                        throw null;
                    }
                }
            }
            int i6 = IsEnabledMessageCompanion + 15;
            ColorUtils = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 24 / 0;
            }
        }

        @BindingAdapter({"indexListener"})
        @JvmStatic
        public static void ColorUtilsCompanion(CalendarView p0, IndexSelectedChangeListener p1) {
            int i = 2 % 2;
            int i2 = ColorUtils + 97;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                p0.setIndexSelectedChangeListener(p1);
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            p0.setIndexSelectedChangeListener(p1);
            int i3 = ColorUtils + 57;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        }

        @BindingAdapter(requireAll = false, value = {"onScrubedStart", "onScrubedEnd"})
        @JvmStatic
        public static void FlutterError(CalendarView p0, OnScrubStartListener p1, OnScrubEndListener p2) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 != null) {
                p0.setOnScrubStartListener(p1);
            }
            if (p2 != null) {
                int i2 = ColorUtils + 3;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                p0.setOnScrubEndListener(p2);
                int i4 = IsEnabledMessageCompanion + 15;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void setOnScrubStartListener(OnScrubStartListener onScrubStartListener) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 115;
        int i3 = i2 % 128;
        ICustomTabsCallbackStub = i3;
        int i4 = i2 % 2;
        this.onScrubStartListener = onScrubStartListener;
        int i5 = i3 + 91;
        ICustomTabsServiceStub = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setOnScrubEndListener(OnScrubEndListener onScrubEndListener) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 11;
        ICustomTabsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        this.onScrubEndListener = onScrubEndListener;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setIndexSelectedChangeListener(IndexSelectedChangeListener indexSelectedChangeListener) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 61;
        ICustomTabsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        this.indexSelectedChangeListener = indexSelectedChangeListener;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.view.View
    protected final void onSizeChanged(int p0, int p1, int p2, int p3) {
        ColorUtils(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), 517060994, new Object[]{this, Integer.valueOf(p0), Integer.valueOf(p1), Integer.valueOf(p2), Integer.valueOf(p3)}, -517060991, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils());
    }

    public final float getTextSize() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 47;
        int i3 = i2 % 128;
        ICustomTabsServiceStub = i3;
        int i4 = i2 % 2;
        float f = this.textSize;
        int i5 = i3 + 35;
        ICustomTabsCallbackStub = i5 % 128;
        int i6 = i5 % 2;
        return f;
    }

    public final int getSelectionType() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 123;
        int i3 = i2 % 128;
        ICustomTabsServiceStub = i3;
        int i4 = i2 % 2;
        int i5 = this.selectionType;
        int i6 = i3 + 43;
        ICustomTabsCallbackStub = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int getSelectionTextColor() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub;
        int i3 = i2 + 75;
        ICustomTabsServiceStub = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.selectionTextColor;
        int i6 = i2 + 77;
        ICustomTabsServiceStub = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final float getSelectionRadius() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 85;
        int i3 = i2 % 128;
        ICustomTabsServiceStub = i3;
        int i4 = i2 % 2;
        float f = this.selectionRadius;
        int i5 = i3 + 37;
        ICustomTabsCallbackStub = i5 % 128;
        int i6 = i5 % 2;
        return f;
    }

    public final int getSelectionColor() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub;
        int i3 = i2 + 29;
        ICustomTabsCallbackStub = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        int i4 = this.selectionColor;
        int i5 = i2 + 45;
        ICustomTabsCallbackStub = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final int getRangeColor() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 11;
        ICustomTabsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.rangeColor;
        if (i3 != 0) {
            int i5 = 68 / 0;
        }
        return i4;
    }

    public final OnScrubStartListener getOnScrubStartListener() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 79;
        int i3 = i2 % 128;
        ICustomTabsServiceStub = i3;
        int i4 = i2 % 2;
        OnScrubStartListener onScrubStartListener = this.onScrubStartListener;
        int i5 = i3 + 29;
        ICustomTabsCallbackStub = i5 % 128;
        int i6 = i5 % 2;
        return onScrubStartListener;
    }

    public final OnScrubEndListener getOnScrubEndListener() {
        OnScrubEndListener onScrubEndListener;
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 19;
        int i3 = i2 % 128;
        ICustomTabsServiceStub = i3;
        if (i2 % 2 == 0) {
            onScrubEndListener = this.onScrubEndListener;
            int i4 = 65 / 0;
        } else {
            onScrubEndListener = this.onScrubEndListener;
        }
        int i5 = i3 + 121;
        ICustomTabsCallbackStub = i5 % 128;
        int i6 = i5 % 2;
        return onScrubEndListener;
    }

    public final float getItemSize() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 45;
        int i3 = i2 % 128;
        ICustomTabsServiceStub = i3;
        int i4 = i2 % 2;
        float f = this.itemSize;
        int i5 = i3 + 15;
        ICustomTabsCallbackStub = i5 % 128;
        int i6 = i5 % 2;
        return f;
    }

    public final IndexSelectedChangeListener getIndexSelectedChangeListener() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 5;
        int i3 = i2 % 128;
        ICustomTabsServiceStub = i3;
        int i4 = i2 % 2;
        IndexSelectedChangeListener indexSelectedChangeListener = this.indexSelectedChangeListener;
        int i5 = i3 + 87;
        ICustomTabsCallbackStub = i5 % 128;
        int i6 = i5 % 2;
        return indexSelectedChangeListener;
    }

    public final int getEnabledColor() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 77;
        ICustomTabsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.enabledColor;
        if (i3 != 0) {
            int i5 = 8 / 0;
        }
        return i4;
    }

    public final int getDisclaimerSelectionColor() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 45;
        ICustomTabsCallbackStub = i2 % 128;
        if (i2 % 2 == 0) {
            return this.disclaimerSelectionColor;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final float getDisclaimerMargin() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 93;
        ICustomTabsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        float f = this.disclaimerMargin;
        if (i3 != 0) {
            int i4 = 92 / 0;
        }
        return f;
    }

    public final int getDisclaimerColor() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 49;
        ICustomTabsServiceStub = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.disclaimerColor;
        if (i3 == 0) {
            int i5 = 56 / 0;
        }
        return i4;
    }

    public final int getDisabledColor() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 27;
        ICustomTabsServiceStub = i2 % 128;
        if (i2 % 2 != 0) {
            return this.disabledColor;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final CalendarViewAdapter getCalendarViewAdapter() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 75;
        int i3 = i2 % 128;
        ICustomTabsServiceStub = i3;
        int i4 = i2 % 2;
        CalendarViewAdapter calendarViewAdapter = this.calendarViewAdapter;
        int i5 = i3 + 15;
        ICustomTabsCallbackStub = i5 % 128;
        if (i5 % 2 == 0) {
            return calendarViewAdapter;
        }
        throw null;
    }

    private final void WakelockPlusApi() {
        ColorUtils(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), 1016547683, new Object[]{this}, -1016547681, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils());
    }

    private final void ColorUtilsCompanion(ArrayList<Integer> p0) {
        ColorUtils(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), 1934726890, new Object[]{this, p0}, -1934726890, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils());
    }

    @BindingAdapter({"rangeSelected"})
    @JvmStatic
    public static final void setRangeSelected(CalendarView calendarView, ArrayList<Integer> arrayList) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 17;
        ICustomTabsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        Companion.FlutterError(calendarView, arrayList);
        int i4 = ICustomTabsServiceStub + 111;
        ICustomTabsCallbackStub = i4 % 128;
        int i5 = i4 % 2;
    }

    @BindingAdapter(requireAll = false, value = {"onScrubedStart", "onScrubedEnd"})
    @JvmStatic
    public static final void setOnScrubed(CalendarView calendarView, OnScrubStartListener onScrubStartListener, OnScrubEndListener onScrubEndListener) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 107;
        ICustomTabsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        Companion.FlutterError(calendarView, onScrubStartListener, onScrubEndListener);
        if (i3 != 0) {
            throw null;
        }
        int i4 = ICustomTabsCallbackStub + 15;
        ICustomTabsServiceStub = i4 % 128;
        int i5 = i4 % 2;
    }

    @BindingAdapter({"indexSelected"})
    @JvmStatic
    public static final void setIndexSelected(CalendarView calendarView, ArrayList<Integer> arrayList) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 27;
        ICustomTabsServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Companion.IsEnabledMessage(calendarView, arrayList);
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ICustomTabsServiceStub + 121;
        ICustomTabsCallbackStub = i4 % 128;
        int i5 = i4 % 2;
    }

    @BindingAdapter({"indexListener"})
    @JvmStatic
    public static final void setIndexListener(CalendarView calendarView, IndexSelectedChangeListener indexSelectedChangeListener) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 109;
        ICustomTabsServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Companion.ColorUtilsCompanion(calendarView, indexSelectedChangeListener);
        int i4 = ICustomTabsCallbackStub + 99;
        ICustomTabsServiceStub = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @BindingAdapter({"days"})
    @JvmStatic
    public static final void setDays(CalendarView calendarView, List<DayVO> list) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 105;
        ICustomTabsServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Companion.IsEnabledMessage(calendarView, list);
        int i4 = ICustomTabsServiceStub + 111;
        ICustomTabsCallbackStub = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @BindingAdapter({"adapter"})
    @JvmStatic
    public static final void setAdapter(CalendarView calendarView, CalendarViewAdapter calendarViewAdapter) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 3;
        ICustomTabsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        Companion.IsEnabledMessage(calendarView, calendarViewAdapter);
        if (i3 != 0) {
            throw null;
        }
        int i4 = ICustomTabsCallbackStub + 55;
        ICustomTabsServiceStub = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 7;
        ICustomTabsServiceStub = i2 % 128;
        int i3 = i2 % 2;
        this._CREATION = Integer.MAX_VALUE;
        this.ICustomTabsCallback = Integer.MIN_VALUE;
        this.ICustomTabsCallbackStub = Integer.MAX_VALUE;
        this.ICustomTabsCallback_Parcel = Integer.MIN_VALUE;
        if (i3 == 0) {
            throw null;
        }
    }

    private final void IsEnabledMessage() {
        ColorUtils(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), 2108652008, new Object[]{this}, -2108652004, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils());
    }

    static {
        int i = ICustomTabsServiceStubProxy + 77;
        ICustomTabsService_Parcel = i % 128;
        if (i % 2 == 0) {
            int i2 = 52 / 0;
        }
    }

    public static /* synthetic */ void IsEnabledMessage(CalendarView calendarView, ValueAnimator valueAnimator) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 125;
        ICustomTabsServiceStub = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(calendarView, valueAnimator);
        int i4 = ICustomTabsCallbackStub + 47;
        ICustomTabsServiceStub = i4 % 128;
        int i5 = i4 % 2;
    }
}
