package br.com.xpinc.stock.analysis.watchlistdetail.presentation;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.view.MutableLiveData;
import br.com.xp.repository.BuildConfig;
import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.stock.analysis.watchlistdetail.R;
import br.com.xpinc.stock.analysis.watchlistdetail.data.model.ChartDescription;
import br.com.xpinc.stock.analysis.watchlistdetail.data.model.ChartItem;
import br.com.xpinc.stock.analysis.watchlistdetail.data.model.InsightContent;
import br.com.xpinc.stock.analysis.watchlistdetail.domain.AnalyticsGraphType;
import br.com.xpinc.stock.analysis.watchlistdetail.domain.IWatchlistDetailAnalytics;
import br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailInteractor;
import br.com.xpinc.stock.analysis.watchlistdetail.domain.mapper.WatchListMapperKt;
import br.com.xpinc.stock.analysis.watchlistdetail.domain.model.WatchlistDetail;
import br.com.xpinc.stock.analysis.watchlistdetail.domain.model.WatchlistDetailGraphTime;
import br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchListDetailState;
import br.com.xpinc.stock.analysis.watchlistdetail.presentation.model.GraphFilterUIModel;
import br.com.xpinc.stock.analysis.watchlistdetail.presentation.model.GraphFilterUIModelKt;
import br.com.xpinc.stock.commons.extensions.LiveDataExtensionsKt;
import br.com.xpinc.stock.commons.extensions.ResourceExtensionsKt;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.commonsui.selectionfilter.LoadingSelectionViewModelState;
import br.com.xpinc.stock.dynamic.data.model.OptionFilterVO;
import br.com.xpinc.stock.dynamic.data.model.SelectableTextVO;
import br.com.xpinc.stock.dynamic.data.model.SimpleVO;
import br.com.xpinc.stock.dynamic.domain.SelectableTextControl;
import br.com.xpinc.stock.dynamic.presentation.adapter.Dynamic;
import br.com.xpinc.stock.dynamic.presentation.adapter.renderers.SelectableTextDataBindingViewRenderer;
import br.com.xpinc.stock.exchange.data.model.StockExchangeConnectionState;
import br.com.xpinc.stock.exchange.domain.model.ConnectionResult;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import br.com.xpinc.stock.widget.input.options.model.BottomSheetOption;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.Candle;
import com.dynatrace.android.agent.Global;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.BehaviorSubject;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000à\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b*\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u0090\u00012\u00020\u00012\u00020\u0002:\u0002\u0090\u0001B£\u0001\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0001\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\n\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0005\u0012\u0012\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020%H\u0016¢\u0006\u0004\b(\u0010'J\u000f\u0010)\u001a\u00020%H\u0002¢\u0006\u0004\b)\u0010'J+\u0010,\u001a\u00020%2\u001a\u0010\u0004\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00060+0*H\u0002¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00020%¢\u0006\u0004\b.\u0010'J\r\u0010/\u001a\u00020%¢\u0006\u0004\b/\u0010'J\r\u00100\u001a\u00020%¢\u0006\u0004\b0\u0010'J\u000f\u00101\u001a\u00020%H\u0002¢\u0006\u0004\b1\u0010'J\u000f\u00102\u001a\u00020%H\u0002¢\u0006\u0004\b2\u0010'J\u000f\u00103\u001a\u00020%H\u0002¢\u0006\u0004\b3\u0010'J\u000f\u00104\u001a\u00020%H\u0002¢\u0006\u0004\b4\u0010'J\r\u00105\u001a\u00020%¢\u0006\u0004\b5\u0010'J\u000f\u00106\u001a\u00020%H\u0002¢\u0006\u0004\b6\u0010'J\u0015\u00108\u001a\u00020%2\u0006\u0010\u0004\u001a\u000207¢\u0006\u0004\b8\u00109J\r\u0010:\u001a\u00020%¢\u0006\u0004\b:\u0010'J%\u0010;\u001a\u00020%2\u0006\u0010\u0004\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u000b¢\u0006\u0004\b;\u0010<J\u0017\u0010=\u001a\u0002072\u0006\u0010\u0004\u001a\u000207H\u0002¢\u0006\u0004\b=\u0010>J\u0017\u0010=\u001a\u00020%2\u0006\u0010\u0004\u001a\u00020?H\u0016¢\u0006\u0004\b=\u0010@J\u001d\u00108\u001a\u00020%2\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010¢\u0006\u0004\b8\u0010AJ\u0013\u0010C\u001a\b\u0012\u0004\u0012\u00020B0\u0010¢\u0006\u0004\bC\u0010DJ\u0015\u0010,\u001a\u00020%2\u0006\u0010\u0004\u001a\u00020?¢\u0006\u0004\b,\u0010@J\u0015\u00108\u001a\u00020%2\u0006\u0010\u0004\u001a\u00020E¢\u0006\u0004\b8\u0010FJ\r\u0010G\u001a\u00020%¢\u0006\u0004\bG\u0010'J\u0015\u0010,\u001a\u00020%2\u0006\u0010\u0004\u001a\u00020E¢\u0006\u0004\b,\u0010FJ\u000f\u0010H\u001a\u00020%H\u0002¢\u0006\u0004\bH\u0010'J\r\u0010=\u001a\u00020%¢\u0006\u0004\b=\u0010'J\r\u0010I\u001a\u00020%¢\u0006\u0004\bI\u0010'J\u001d\u0010=\u001a\u00020%2\u0006\u0010\u0004\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000b¢\u0006\u0004\b=\u0010JJ\u0015\u0010G\u001a\u00020%2\u0006\u0010\u0004\u001a\u00020\u000b¢\u0006\u0004\bG\u0010KJ\r\u0010L\u001a\u00020%¢\u0006\u0004\bL\u0010'J\r\u0010M\u001a\u00020%¢\u0006\u0004\bM\u0010'J\r\u0010N\u001a\u00020%¢\u0006\u0004\bN\u0010'J\r\u0010O\u001a\u00020%¢\u0006\u0004\bO\u0010'J\u0017\u00108\u001a\u00020%2\b\u0010\u0004\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b8\u0010KJ\u000f\u0010P\u001a\u00020%H\u0014¢\u0006\u0004\bP\u0010'J\u0015\u0010G\u001a\u00020%2\u0006\u0010\u0004\u001a\u00020Q¢\u0006\u0004\bG\u0010RJ\r\u0010S\u001a\u00020%¢\u0006\u0004\bS\u0010'J\r\u0010T\u001a\u00020%¢\u0006\u0004\bT\u0010'J\u0015\u0010G\u001a\u00020%2\u0006\u0010\u0004\u001a\u00020E¢\u0006\u0004\bG\u0010FJ\r\u0010U\u001a\u00020\u000b¢\u0006\u0004\bU\u0010VJ\r\u0010W\u001a\u00020%¢\u0006\u0004\bW\u0010'J\u000f\u0010X\u001a\u00020%H\u0002¢\u0006\u0004\bX\u0010'J\u0019\u0010=\u001a\u00020\u000b2\b\u0010\u0004\u001a\u0004\u0018\u00010EH\u0002¢\u0006\u0004\b=\u0010YR\u0014\u0010;\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010\\R\u0014\u00108\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010]R\u0014\u0010G\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010]R\u0014\u0010=\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010_R\u0017\u0010`\u001a\b\u0012\u0004\u0012\u00020\r0\u00058\u0006¢\u0006\u0006\n\u0004\b/\u0010\\R\u001d\u0010b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f8\u0006¢\u0006\u0006\n\u0004\bU\u0010aR\u0017\u0010d\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0006¢\u0006\u0006\n\u0004\bM\u0010cR\u001a\u0010f\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010eR\u0014\u0010g\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR\u0014\u0010j\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010iR\u0014\u0010l\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010kR\u0017\u0010q\u001a\u00020\u001f8\u0007¢\u0006\f\n\u0004\bm\u0010n\u001a\u0004\bo\u0010pR\u0014\u0010C\u001a\u00020!8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bT\u0010rR\u0018\u0010o\u001a\u0004\u0018\u0001078\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b=\u0010sR \u0010v\u001a\b\u0012\u0004\u0012\u0002070\u00138\u0007X\u0087\u0004¢\u0006\f\n\u0004\bt\u0010c\u001a\u0004\b^\u0010uR \u0010x\u001a\b\u0012\u0004\u0012\u00020E0\u00138\u0007X\u0087\u0004¢\u0006\f\n\u0004\b:\u0010c\u001a\u0004\bw\u0010uR \u0010z\u001a\b\u0012\u0004\u0012\u00020E0\u00138\u0007X\u0087\u0004¢\u0006\f\n\u0004\bH\u0010c\u001a\u0004\by\u0010uR \u0010{\u001a\b\u0012\u0004\u0012\u00020E0\u00138\u0007X\u0087\u0004¢\u0006\f\n\u0004\bx\u0010c\u001a\u0004\bl\u0010uR \u0010}\u001a\b\u0012\u0004\u0012\u00020|0\u00138\u0007X\u0087\u0004¢\u0006\f\n\u0004\bv\u0010c\u001a\u0004\bb\u0010uR \u0010\u007f\u001a\b\u0012\u0004\u0012\u00020\u00170\u00138\u0007X\u0087\u0004¢\u0006\f\n\u0004\b2\u0010c\u001a\u0004\b~\u0010uR!\u0010m\u001a\t\u0012\u0005\u0012\u00030\u0080\u00010\u00138\u0007X\u0087\u0004¢\u0006\f\n\u0004\b1\u0010c\u001a\u0004\bZ\u0010uR!\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020\u00170\u00138\u0007X\u0087\u0004¢\u0006\f\n\u0004\bw\u0010c\u001a\u0004\b{\u0010uR'\u0010~\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u00138\u0007X\u0087\u0004¢\u0006\r\n\u0004\b5\u0010c\u001a\u0005\b\u0082\u0001\u0010uR\"\u0010\u0084\u0001\u001a\t\u0012\u0005\u0012\u00030\u0083\u00010\u00138\u0007X\u0087\u0004¢\u0006\f\n\u0004\bo\u0010c\u001a\u0004\b,\u0010uR'\u0010y\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0085\u00010\u00100\u00138\u0007X\u0087\u0004¢\u0006\f\n\u0004\bC\u0010c\u001a\u0004\b8\u0010uR!\u0010^\u001a\t\u0012\u0005\u0012\u00030\u0083\u00010\u00138\u0007X\u0087\u0004¢\u0006\f\n\u0004\bL\u0010c\u001a\u0004\bx\u0010uR \u0010Z\u001a\b\u0012\u0004\u0012\u00020E0\u00138\u0007X\u0087\u0004¢\u0006\f\n\u0004\b~\u0010c\u001a\u0004\bj\u0010uR!\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020E0\u00138\u0007X\u0087\u0004¢\u0006\f\n\u0004\bd\u0010c\u001a\u0004\b;\u0010uR!\u0010w\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00138\u0007X\u0087\u0004¢\u0006\r\n\u0005\b\u0084\u0001\u0010c\u001a\u0004\bq\u0010uR\"\u0010\u0086\u0001\u001a\b\u0012\u0004\u0012\u00020\u00170\u00138\u0007X\u0087\u0004¢\u0006\r\n\u0004\bS\u0010c\u001a\u0005\b\u0084\u0001\u0010uR\"\u0010\u0088\u0001\u001a\t\u0012\u0005\u0012\u00030\u0087\u00010\u00138\u0007X\u0087\u0004¢\u0006\f\n\u0004\bq\u0010c\u001a\u0004\b`\u0010uR&\u0010N\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00100\u00138\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u007f\u0010c\u001a\u0004\b}\u0010uR!\u00100\u001a\b\u0012\u0004\u0012\u00020E0\u00138\u0007X\u0087\u0004¢\u0006\r\n\u0004\b.\u0010c\u001a\u0005\b\u0081\u0001\u0010uR\"\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00170\u00138\u0007X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0082\u0001\u0010c\u001a\u0005\b\u0088\u0001\u0010uR \u0010M\u001a\b\u0012\u0004\u0012\u00020E0\u00138\u0007X\u0087\u0004¢\u0006\f\n\u0004\by\u0010c\u001a\u0004\bv\u0010uR \u0010I\u001a\b\u0012\u0004\u0012\u00020\u00170\u00138\u0007X\u0087\u0004¢\u0006\f\n\u0004\bl\u0010c\u001a\u0004\bd\u0010uR \u0010O\u001a\b\u0012\u0004\u0012\u00020\u00170\u00138\u0007X\u0087\u0004¢\u0006\f\n\u0004\bj\u0010c\u001a\u0004\bg\u0010uR \u0010.\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00138\u0007X\u0087\u0004¢\u0006\f\n\u0004\bz\u0010c\u001a\u0004\bf\u0010uR!\u0010S\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00138\u0007X\u0087\u0004¢\u0006\r\n\u0005\b\u0081\u0001\u0010c\u001a\u0004\bz\u0010uR\"\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00170\u00138\u0007X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0086\u0001\u0010c\u001a\u0005\b\u0086\u0001\u0010uR \u0010W\u001a\b\u0012\u0004\u0012\u00020%0\u00138\u0007X\u0087\u0004¢\u0006\f\n\u0004\b3\u0010c\u001a\u0004\bm\u0010uR!\u00106\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000f8\u0007X\u0087\u0004¢\u0006\r\n\u0004\b)\u0010a\u001a\u0005\b\u007f\u0010\u0089\u0001R\u0017\u0010/\u001a\u00020\u00178\u0006@\u0006X\u0087\f¢\u0006\u0007\n\u0005\b8\u0010\u008a\u0001R\u001e\u00104\u001a\t\u0012\u0005\u0012\u00030\u008b\u00010\u00108\u0006@\u0006X\u0087\f¢\u0006\u0007\n\u0005\b,\u0010\u008c\u0001R\u001e\u0010X\u001a\t\u0012\u0005\u0012\u00030\u0087\u00010\u00108\u0006@\u0006X\u0087\f¢\u0006\u0007\n\u0005\bf\u0010\u008c\u0001R\u0018\u0010)\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bN\u0010_R\u0018\u00103\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b0\u0010_R\u0019\u00102\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b\u0088\u0001\u0010_R\u0017\u00101\u001a\u00020\u00178\u0006@\u0006X\u0087\f¢\u0006\u0007\n\u0005\b;\u0010\u008a\u0001R\u0018\u00105\u001a\u00030\u008d\u00018\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b{\u0010\u008e\u0001R\u0018\u0010H\u001a\u00030\u008d\u00018\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b}\u0010\u008e\u0001R\u0019\u0010:\u001a\u0004\u0018\u00010E8\u0006@\u0006X\u0087\f¢\u0006\u0007\n\u0005\b`\u0010\u008f\u0001R\u0017\u0010U\u001a\u00020\u00178\u0006@\u0006X\u0087\f¢\u0006\u0007\n\u0005\bG\u0010\u008a\u0001R\u0016\u0010t\u001a\u00020\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bI\u0010_"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchlistDetailViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/stock/dynamic/domain/SelectableTextControl;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/domain/WatchlistDetailInteractor;", "p0", "Lio/reactivex/subjects/BehaviorSubject;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/InsightContent;", "p1", "Lio/reactivex/Scheduler;", "p2", "p3", "", "p4", "Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "p5", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "", "Lbr/com/xpinc/stock/dynamic/data/model/SimpleVO;", "p6", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/stock/commonsui/selectionfilter/LoadingSelectionViewModelState;", "p7", "Lio/reactivex/subjects/PublishSubject;", "", "p8", "Lbr/com/xpinc/stock/analysis/watchlistdetail/domain/IWatchlistDetailAnalytics;", "p9", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "p10", "Landroid/content/res/Resources;", "p11", "Lbr/com/xpinc/stock/dynamic/presentation/adapter/Dynamic;", "p12", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "p13", "<init>", "(Lbr/com/xpinc/stock/analysis/watchlistdetail/domain/WatchlistDetailInteractor;Lio/reactivex/subjects/BehaviorSubject;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Ljava/lang/String;Lio/reactivex/subjects/BehaviorSubject;Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;Landroidx/lifecycle/MutableLiveData;Lio/reactivex/subjects/PublishSubject;Lbr/com/xpinc/stock/analysis/watchlistdetail/domain/IWatchlistDetailAnalytics;Lbr/com/xpinc/commons/shared/reporter/CrashReporter;Landroid/content/res/Resources;Lbr/com/xpinc/stock/dynamic/presentation/adapter/Dynamic;Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;)V", "", "onStart", "()V", "onStop", "ITrustedWebActivityServiceStubProxy", "Lio/reactivex/Single;", "Lkotlin/Pair;", "FlutterError", "(Lio/reactivex/Single;)V", "ITrustedWebActivityCallback", "ITrustedWebActivityServiceDefault", "IEngagementSignalsCallbackStub", "INotificationSideChannel", "ITrustedWebActivityServiceStub", "INotificationSideChannelDefault", "ITrustedWebActivityCallback_Parcel", "INotificationSideChannel_Parcel", "ITrustedWebActivityCallbackStubProxy", "Lbr/com/xpinc/stock/analysis/watchlistdetail/domain/model/WatchlistDetail;", "IsEnabledMessage", "(Lbr/com/xpinc/stock/analysis/watchlistdetail/domain/model/WatchlistDetail;)V", "read", "IsEnabledMessageCompanion", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/analysis/watchlistdetail/domain/model/WatchlistDetail;)Lbr/com/xpinc/stock/analysis/watchlistdetail/domain/model/WatchlistDetail;", "Lbr/com/xpinc/stock/dynamic/data/model/SelectableTextVO;", "(Lbr/com/xpinc/stock/dynamic/data/model/SelectableTextVO;)V", "(Ljava/util/List;)V", "Lbr/com/xpinc/stock/widget/input/options/model/BottomSheetOption;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "()Ljava/util/List;", "", "(I)V", "ColorUtils", "INotificationSideChannelStubProxy", "IPostMessageService_Parcel", "(Ljava/lang/String;Ljava/lang/String;)V", "(Ljava/lang/String;)V", "IEngagementSignalsCallback_Parcel", "IPostMessageServiceStub", "IPostMessageServiceDefault", "IPostMessageServiceStubProxy", "onCleared", "", "(F)V", "ITrustedWebActivityCallbackDefault", "ITrustedWebActivityService", "RemoteActionCompatParcelizer", "()Ljava/lang/String;", "ITrustedWebActivityCallbackStub", "ITrustedWebActivityService_Parcel", "(Ljava/lang/Integer;)Ljava/lang/String;", "IEngagementSignalsCallbackDefault", "Lbr/com/xpinc/stock/analysis/watchlistdetail/domain/WatchlistDetailInteractor;", "Lio/reactivex/subjects/BehaviorSubject;", "Lio/reactivex/Scheduler;", "IEngagementSignalsCallback", "Ljava/lang/String;", "WakelockPlusApiCompanion", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Messages_gKt", "Landroidx/lifecycle/MutableLiveData;", "WakelockPlusApi", "Lio/reactivex/subjects/PublishSubject;", "ToggleMessage", "ToggleMessageCompanion", "Lbr/com/xpinc/stock/analysis/watchlistdetail/domain/IWatchlistDetailAnalytics;", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Landroid/content/res/Resources;", "WakelockPlusApiCompanioncodec2", "ICustomTabsService", "Lbr/com/xpinc/stock/dynamic/presentation/adapter/Dynamic;", "ArtificialStackFrames", "()Lbr/com/xpinc/stock/dynamic/presentation/adapter/Dynamic;", "WakelockPlusApiCodec", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/domain/model/WatchlistDetail;", "INotificationSideChannelStub", "()Landroidx/lifecycle/MutableLiveData;", "_CREATION", "ICustomTabsService_Parcel", "ICustomTabsCallbackDefault", "ICustomTabsServiceStubProxy", "ICustomTabsCallback", "CoroutineDebuggingKt", "Landroid/graphics/drawable/Drawable;", "_BOUNDARY", "ICustomTabsServiceDefault", "ICustomTabsCallbackStubProxy", "Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchListDetailState;", "ICustomTabsCallbackStub", "ICustomTabsServiceStub", "", "ICustomTabsCallback_Parcel", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/candle/Candle;", "IEngagementSignalsCallbackStubProxy", "Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/ChartDescription;", "IPostMessageService", "()Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Z", "Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/model/GraphFilterUIModel;", "Ljava/util/List;", "Lio/reactivex/disposables/CompositeDisposable;", "Lio/reactivex/disposables/CompositeDisposable;", "Ljava/lang/Integer;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WatchlistDetailViewModel extends BaseViewModel implements SelectableTextControl {
    private static int AudioAttributesCompatParcelizer = 1;
    private static int AudioAttributesImplApi21Parcelizer = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IconCompatParcelizer = 0;
    private static int write = 1;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final MutableLiveData<float[]> ICustomTabsCallback_Parcel;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public boolean RemoteActionCompatParcelizer;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public WatchlistDetail ArtificialStackFrames;

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    private CompositeDisposable INotificationSideChannel_Parcel;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public List<GraphFilterUIModel> ITrustedWebActivityCallback_Parcel;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private final MutableLiveData<String> ITrustedWebActivityCallback;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private final MutableLiveData<Integer> CoroutineDebuggingKt;

    /* JADX INFO: renamed from: ICustomTabsCallbackStub, reason: from kotlin metadata */
    private final MutableLiveData<String> ITrustedWebActivityCallbackDefault;

    /* JADX INFO: renamed from: ICustomTabsCallbackStubProxy, reason: from kotlin metadata */
    private final MutableLiveData<List<String>> IPostMessageServiceDefault;

    /* JADX INFO: renamed from: ICustomTabsCallback_Parcel, reason: from kotlin metadata */
    private final MutableLiveData<String> ICustomTabsService_Parcel;

    /* JADX INFO: renamed from: ICustomTabsService, reason: from kotlin metadata */
    private final Dynamic WakelockPlusApiCodec;

    /* JADX INFO: renamed from: ICustomTabsServiceDefault, reason: from kotlin metadata */
    private final MutableLiveData<Integer> IEngagementSignalsCallbackDefault;

    /* JADX INFO: renamed from: ICustomTabsServiceStub, reason: from kotlin metadata */
    private final MutableLiveData<Boolean> IEngagementSignalsCallback_Parcel;

    /* JADX INFO: renamed from: ICustomTabsServiceStubProxy, reason: from kotlin metadata */
    private final MutableLiveData<Integer> IPostMessageServiceStub;

    /* JADX INFO: renamed from: ICustomTabsService_Parcel, reason: from kotlin metadata */
    private final MutableLiveData<Boolean> ICustomTabsCallbackStub;

    /* JADX INFO: renamed from: IEngagementSignalsCallback, reason: from kotlin metadata */
    private final Scheduler ColorUtils;

    /* JADX INFO: renamed from: IEngagementSignalsCallbackDefault, reason: from kotlin metadata */
    private final WatchlistDetailInteractor IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IEngagementSignalsCallbackStub, reason: from kotlin metadata */
    private String INotificationSideChannelDefault;

    /* JADX INFO: renamed from: IEngagementSignalsCallbackStubProxy, reason: from kotlin metadata */
    private final MutableLiveData<Boolean> ITrustedWebActivityService;

    /* JADX INFO: renamed from: IEngagementSignalsCallback_Parcel, reason: from kotlin metadata */
    private final MutableLiveData<float[]> IEngagementSignalsCallback;

    /* JADX INFO: renamed from: INotificationSideChannel, reason: from kotlin metadata */
    private final MutableLiveData<WatchListDetailState> ICustomTabsService;

    /* JADX INFO: renamed from: INotificationSideChannelDefault, reason: from kotlin metadata */
    private final MutableLiveData<Unit> ITrustedWebActivityCallbackStub;

    /* JADX INFO: renamed from: INotificationSideChannelStub, reason: from kotlin metadata */
    private final MutableLiveData<WatchlistDetail> _CREATION;

    /* JADX INFO: renamed from: INotificationSideChannelStubProxy, reason: from kotlin metadata */
    private final MutableLiveData<Integer> ICustomTabsCallback;

    /* JADX INFO: renamed from: INotificationSideChannel_Parcel, reason: from kotlin metadata */
    private final MutableLiveData<List<SimpleVO>> ICustomTabsServiceDefault;

    /* JADX INFO: renamed from: IPostMessageService, reason: from kotlin metadata */
    private String ITrustedWebActivityServiceStub;

    /* JADX INFO: renamed from: IPostMessageServiceDefault, reason: from kotlin metadata */
    private String ITrustedWebActivityServiceStubProxy;

    /* JADX INFO: renamed from: IPostMessageServiceStub, reason: from kotlin metadata */
    private final MutableLiveData<LoadingSelectionViewModelState> WakelockPlusApi;

    /* JADX INFO: renamed from: IPostMessageServiceStubProxy, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessage;

    /* JADX INFO: renamed from: IPostMessageService_Parcel, reason: from kotlin metadata */
    private String INotificationSideChannelStub;

    /* JADX INFO: renamed from: ITrustedWebActivityCallback, reason: from kotlin metadata */
    private final MutableLiveData<Integer> IEngagementSignalsCallbackStub;

    /* JADX INFO: renamed from: ITrustedWebActivityCallbackDefault, reason: from kotlin metadata */
    private final MutableLiveData<Boolean> IEngagementSignalsCallbackStubProxy;

    /* JADX INFO: renamed from: ITrustedWebActivityCallbackStub, reason: from kotlin metadata */
    private final String ColorUtilsCompanion;

    /* JADX INFO: renamed from: ITrustedWebActivityCallbackStubProxy, reason: from kotlin metadata */
    private final CrashReporter WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: ITrustedWebActivityCallback_Parcel, reason: from kotlin metadata */
    private final BehaviorSubject<InsightContent> FlutterError;

    /* JADX INFO: renamed from: ITrustedWebActivityService, reason: from kotlin metadata */
    private final RemoteConfigRepository WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: ITrustedWebActivityServiceDefault, reason: from kotlin metadata */
    private final BehaviorSubject<Quote> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ITrustedWebActivityServiceStub, reason: from kotlin metadata */
    private final MutableLiveData<Boolean> ICustomTabsCallbackStubProxy;

    /* JADX INFO: renamed from: ITrustedWebActivityServiceStubProxy, reason: from kotlin metadata */
    private final SingleLiveEvent<String> ITrustedWebActivityCallbackStubProxy;

    /* JADX INFO: renamed from: ITrustedWebActivityService_Parcel, reason: from kotlin metadata */
    private final Resources WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public boolean ITrustedWebActivityServiceDefault;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public boolean INotificationSideChannel;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final PublishSubject<Boolean> ToggleMessage;

    /* JADX INFO: renamed from: RemoteActionCompatParcelizer, reason: from kotlin metadata */
    private final SingleLiveEvent<List<SimpleVO>> Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    public List<ChartDescription> ITrustedWebActivityService_Parcel;
    private final IWatchlistDetailAnalytics ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final MutableLiveData<Integer> ICustomTabsServiceStub;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final MutableLiveData<ChartDescription> IPostMessageService;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    public Integer read;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final MutableLiveData<Boolean> IPostMessageServiceStubProxy;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final MutableLiveData<List<Candle>> ICustomTabsServiceStubProxy;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final MutableLiveData<Boolean> IPostMessageService_Parcel;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private CompositeDisposable INotificationSideChannelStubProxy;

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    private final MutableLiveData<Drawable> _BOUNDARY;

    /* JADX INFO: renamed from: read, reason: from kotlin metadata */
    private final MutableLiveData<Integer> ICustomTabsCallbackDefault;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i6;
        int i8 = (~(i7 | i2)) | i5;
        int i9 = ~i2;
        int i10 = ~i5;
        int i11 = (~(i9 | i10)) | i6;
        int i12 = (~(i5 | i9 | i6)) | (~(i7 | i9 | i10)) | (~(i10 | i2 | i6));
        int i13 = i2 + i6 + i3 + ((-104759182) * i4) + ((-453318476) * i);
        int i14 = i13 * i13;
        int i15 = (i2 * 1504131295) + 1805123584 + (1504131295 * i6) + (179255518 * i8) + ((-358511036) * i11) + ((-179255518) * i12) + (1324875776 * i3) + (711983104 * i4) + (1180696576 * i) + (1022754816 * i14);
        int i16 = ((i2 * (-1431886989)) - 1507491630) + (i6 * (-1431886989)) + (i8 * (-122)) + (i11 * 244) + (i12 * 122) + (i3 * (-1431886867)) + (i4 * 722567050) + (i * (-1618605404)) + (i14 * 297664512);
        switch (i15 + (i16 * i16 * (-277217280))) {
            case 1:
                return IsEnabledMessage(objArr);
            case 2:
                return ColorUtilsCompanion(objArr);
            case 3:
                return FlutterError(objArr);
            case 4:
                return ColorUtils(objArr);
            case 5:
                return ToggleMessageCompanion(objArr);
            case 6:
                return ToggleMessage(objArr);
            case 7:
                WatchlistDetailViewModel watchlistDetailViewModel = (WatchlistDetailViewModel) objArr[0];
                int i17 = 2 % 2;
                int i18 = AudioAttributesCompatParcelizer;
                int i19 = i18 + 107;
                AudioAttributesImplApi21Parcelizer = i19 % 128;
                int i20 = i19 % 2;
                MutableLiveData<List<String>> mutableLiveData = watchlistDetailViewModel.IPostMessageServiceDefault;
                int i21 = i18 + 111;
                AudioAttributesImplApi21Parcelizer = i21 % 128;
                int i22 = i21 % 2;
                return mutableLiveData;
            case 8:
                return Messages_gKt(objArr);
            case 9:
                return WakelockPlusApiCompanion(objArr);
            case 10:
                return WakelockPlusApi(objArr);
            case 11:
                return WakelockPlusApiCompanioncodec2(objArr);
            case 12:
                return WakelockPlusApiCompanionExternalSyntheticLambda0(objArr);
            case 13:
                return ArtificialStackFrames(objArr);
            case 14:
                return WakelockPlusApiCodec(objArr);
            case 15:
                return WakelockPlusApiCompanionExternalSyntheticLambda1(objArr);
            case 16:
                return ICustomTabsCallback(objArr);
            case 17:
                return CoroutineDebuggingKt(objArr);
            case 18:
                return ICustomTabsCallbackDefault(objArr);
            case 19:
                return _CREATION(objArr);
            case 20:
                return _BOUNDARY(objArr);
            case 21:
                return ICustomTabsCallbackStub(objArr);
            case 22:
                return ICustomTabsService(objArr);
            case 23:
                return ICustomTabsCallbackStubProxy(objArr);
            case 24:
                return ICustomTabsServiceDefault(objArr);
            case 25:
                return ICustomTabsCallback_Parcel(objArr);
            case 26:
                return IEngagementSignalsCallbackDefault(objArr);
            case 27:
                return ICustomTabsServiceStubProxy(objArr);
            case 28:
                return ICustomTabsService_Parcel(objArr);
            case 29:
                return IEngagementSignalsCallback(objArr);
            case 30:
                return ICustomTabsServiceStub(objArr);
            case 31:
                return IEngagementSignalsCallbackStub(objArr);
            case 32:
                return IEngagementSignalsCallback_Parcel(objArr);
            case 33:
                return IPostMessageService(objArr);
            default:
                return IsEnabledMessageCompanion(objArr);
        }
    }

    @Inject
    public WatchlistDetailViewModel(WatchlistDetailInteractor watchlistDetailInteractor, @Named(IsEnabledMessage = "PublisherSubjectInsight") BehaviorSubject<InsightContent> behaviorSubject, @Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2, String str, BehaviorSubject<Quote> behaviorSubject2, SingleLiveEvent<List<SimpleVO>> singleLiveEvent, MutableLiveData<LoadingSelectionViewModelState> mutableLiveData, PublishSubject<Boolean> publishSubject, IWatchlistDetailAnalytics iWatchlistDetailAnalytics, CrashReporter crashReporter, Resources resources, Dynamic dynamic, RemoteConfigRepository remoteConfigRepository) {
        Intrinsics.checkNotNullParameter(watchlistDetailInteractor, "");
        Intrinsics.checkNotNullParameter(behaviorSubject, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(behaviorSubject2, "");
        Intrinsics.checkNotNullParameter(singleLiveEvent, "");
        Intrinsics.checkNotNullParameter(mutableLiveData, "");
        Intrinsics.checkNotNullParameter(publishSubject, "");
        Intrinsics.checkNotNullParameter(iWatchlistDetailAnalytics, "");
        Intrinsics.checkNotNullParameter(crashReporter, "");
        Intrinsics.checkNotNullParameter(resources, "");
        Intrinsics.checkNotNullParameter(dynamic, "");
        Intrinsics.checkNotNullParameter(remoteConfigRepository, "");
        this.IsEnabledMessageCompanion = watchlistDetailInteractor;
        this.FlutterError = behaviorSubject;
        this.IsEnabledMessage = scheduler;
        this.ColorUtils = scheduler2;
        this.ColorUtilsCompanion = str;
        this.WakelockPlusApiCompanion = behaviorSubject2;
        this.Messages_gKt = singleLiveEvent;
        this.WakelockPlusApi = mutableLiveData;
        this.ToggleMessage = publishSubject;
        this.ToggleMessageCompanion = iWatchlistDetailAnalytics;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = crashReporter;
        this.WakelockPlusApiCompanioncodec2 = resources;
        this.WakelockPlusApiCodec = dynamic;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = remoteConfigRepository;
        this._CREATION = new MutableLiveData<>();
        this.ICustomTabsCallbackDefault = new MutableLiveData<>();
        MutableLiveData<Integer> mutableLiveData2 = new MutableLiveData<>();
        Boolean bool = Boolean.FALSE;
        mutableLiveData2.setValue(0);
        this.ICustomTabsCallback = mutableLiveData2;
        MutableLiveData<Integer> mutableLiveData3 = new MutableLiveData<>();
        mutableLiveData3.setValue(0);
        this.CoroutineDebuggingKt = mutableLiveData3;
        MutableLiveData<Drawable> mutableLiveData4 = new MutableLiveData<>();
        mutableLiveData4.setValue(ResourceExtensionsKt.ColorUtils(resources, R.drawable.FlutterError));
        this._BOUNDARY = mutableLiveData4;
        MutableLiveData<Boolean> mutableLiveData5 = new MutableLiveData<>();
        mutableLiveData5.setValue(bool);
        this.ICustomTabsCallbackStubProxy = mutableLiveData5;
        this.ICustomTabsService = new MutableLiveData<>();
        MutableLiveData<Boolean> mutableLiveData6 = new MutableLiveData<>();
        Boolean bool2 = Boolean.TRUE;
        mutableLiveData6.setValue(bool2);
        this.ICustomTabsCallbackStub = mutableLiveData6;
        this.ICustomTabsServiceDefault = new MutableLiveData<>();
        this.ICustomTabsCallback_Parcel = new MutableLiveData<>();
        this.ICustomTabsServiceStubProxy = new MutableLiveData<>();
        this.IEngagementSignalsCallback = new MutableLiveData<>();
        this.IEngagementSignalsCallbackDefault = new MutableLiveData<>();
        this.ICustomTabsServiceStub = new MutableLiveData<>();
        this.ICustomTabsService_Parcel = new MutableLiveData<>();
        this.IEngagementSignalsCallbackStubProxy = new MutableLiveData<>();
        this.IPostMessageService = new MutableLiveData<>();
        this.IPostMessageServiceDefault = new MutableLiveData<>();
        this.IEngagementSignalsCallbackStub = new MutableLiveData<>();
        MutableLiveData<Boolean> mutableLiveData7 = new MutableLiveData<>();
        mutableLiveData7.setValue(bool);
        this.IEngagementSignalsCallback_Parcel = mutableLiveData7;
        MutableLiveData<Integer> mutableLiveData8 = new MutableLiveData<>();
        mutableLiveData8.setValue(5);
        this.IPostMessageServiceStub = mutableLiveData8;
        MutableLiveData<Boolean> mutableLiveData9 = new MutableLiveData<>();
        mutableLiveData9.setValue(bool2);
        this.IPostMessageService_Parcel = mutableLiveData9;
        MutableLiveData<Boolean> mutableLiveData10 = new MutableLiveData<>();
        mutableLiveData10.setValue(bool);
        this.IPostMessageServiceStubProxy = mutableLiveData10;
        this.ITrustedWebActivityCallback = new MutableLiveData<>();
        this.ITrustedWebActivityCallbackDefault = new MutableLiveData<>();
        this.ITrustedWebActivityService = new MutableLiveData<>();
        this.ITrustedWebActivityCallbackStub = new MutableLiveData<>();
        this.ITrustedWebActivityCallbackStubProxy = new SingleLiveEvent<>();
        this.ITrustedWebActivityCallback_Parcel = CollectionsKt.emptyList();
        this.ITrustedWebActivityService_Parcel = CollectionsKt.emptyList();
        this.INotificationSideChannel_Parcel = new CompositeDisposable();
        this.INotificationSideChannelStubProxy = new CompositeDisposable();
        this.RemoteActionCompatParcelizer = true;
        this.INotificationSideChannelStub = "";
    }

    private static /* synthetic */ Object ICustomTabsCallbackDefault(Object[] objArr) {
        WatchlistDetailViewModel watchlistDetailViewModel = (WatchlistDetailViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 79;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        if (i2 % 2 != 0) {
            watchlistDetailViewModel.ToggleMessageCompanion.IsEnabledMessageCompanion();
            int iColorUtilsCompanion = BuildConfig.ColorUtilsCompanion();
            IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), 863117433, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), iColorUtilsCompanion, new Object[]{watchlistDetailViewModel}, -863117413);
            int i3 = 57 / 0;
        } else {
            watchlistDetailViewModel.ToggleMessageCompanion.IsEnabledMessageCompanion();
            int iColorUtilsCompanion2 = BuildConfig.ColorUtilsCompanion();
            IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), 863117433, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), iColorUtilsCompanion2, new Object[]{watchlistDetailViewModel}, -863117413);
        }
        int i4 = AudioAttributesImplApi21Parcelizer + 79;
        AudioAttributesCompatParcelizer = i4 % 128;
        Object obj = null;
        if (i4 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        WatchlistDetailViewModel watchlistDetailViewModel = (WatchlistDetailViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 33;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        if (i2 % 2 == 0) {
            watchlistDetailViewModel.getCompositeDisposable().ColorUtilsCompanion();
            watchlistDetailViewModel.INotificationSideChannel_Parcel.ColorUtilsCompanion();
            watchlistDetailViewModel.INotificationSideChannelStubProxy.ColorUtilsCompanion();
            super.onStop();
            return null;
        }
        watchlistDetailViewModel.getCompositeDisposable().ColorUtilsCompanion();
        watchlistDetailViewModel.INotificationSideChannel_Parcel.ColorUtilsCompanion();
        watchlistDetailViewModel.INotificationSideChannelStubProxy.ColorUtilsCompanion();
        super.onStop();
        throw null;
    }

    private final void ITrustedWebActivityServiceStubProxy() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<Pair<Boolean, InsightContent>> singleSubscribeOn = this.IsEnabledMessageCompanion.IsEnabledMessage().observeOn(this.IsEnabledMessage).subscribeOn(this.ColorUtils);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel$$ExternalSyntheticLambda46
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 113;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    WatchlistDetailViewModel.IsEnabledMessage(this.ColorUtilsCompanion, (Pair) obj);
                    throw null;
                }
                Unit unitIsEnabledMessage = WatchlistDetailViewModel.IsEnabledMessage(this.ColorUtilsCompanion, (Pair) obj);
                int i4 = FlutterError + 17;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return unitIsEnabledMessage;
            }
        };
        Consumer<? super Pair<Boolean, InsightContent>> consumer = new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel$$ExternalSyntheticLambda47
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 63;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    WatchlistDetailViewModel.ICustomTabsCallback_Parcel(function1, obj);
                    int i4 = 47 / 0;
                } else {
                    WatchlistDetailViewModel.ICustomTabsCallback_Parcel(function1, obj);
                }
                int i5 = ColorUtilsCompanion + 125;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 19 / 0;
                }
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel$$ExternalSyntheticLambda48
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 3;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = WatchlistDetailViewModel.ColorUtils(this.IsEnabledMessageCompanion, (Throwable) obj);
                if (i4 == 0) {
                    int i5 = 24 / 0;
                }
                return unitColorUtils;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleSubscribeOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel$$ExternalSyntheticLambda49
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 45;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    WatchlistDetailViewModel.ColorUtils(function12, obj);
                    int i4 = 78 / 0;
                } else {
                    WatchlistDetailViewModel.ColorUtils(function12, obj);
                }
                int i5 = FlutterError + 11;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        }));
        int i2 = AudioAttributesCompatParcelizer + 93;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void IEngagementSignalsCallbackStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 63;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 39 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = AudioAttributesImplApi21Parcelizer + 41;
        AudioAttributesCompatParcelizer = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void IPostMessageServiceDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 79;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = AudioAttributesImplApi21Parcelizer + 85;
        AudioAttributesCompatParcelizer = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 34 / 0;
        }
    }

    private static final Unit IsEnabledMessageCompanion(WatchlistDetailViewModel watchlistDetailViewModel, Pair pair) {
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 73;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(watchlistDetailViewModel, "");
            Single<Pair<Boolean, InsightContent>> singleJust = Single.just(pair);
            Intrinsics.checkNotNullExpressionValue(singleJust, "");
            watchlistDetailViewModel.FlutterError(singleJust);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(watchlistDetailViewModel, "");
        Single<Pair<Boolean, InsightContent>> singleJust2 = Single.just(pair);
        Intrinsics.checkNotNullExpressionValue(singleJust2, "");
        watchlistDetailViewModel.FlutterError(singleJust2);
        int i3 = 67 / 0;
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        WatchlistDetailViewModel watchlistDetailViewModel = (WatchlistDetailViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 25;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(watchlistDetailViewModel, "");
            CrashReporter crashReporter = watchlistDetailViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0;
            Intrinsics.checkNotNull(th);
            crashReporter.FlutterError(th);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(watchlistDetailViewModel, "");
        CrashReporter crashReporter2 = watchlistDetailViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0;
        Intrinsics.checkNotNull(th);
        crashReporter2.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void ArtificialStackFrames(WatchlistDetailViewModel watchlistDetailViewModel) {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 35;
        AudioAttributesCompatParcelizer = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(watchlistDetailViewModel, "");
        watchlistDetailViewModel.ICustomTabsService.setValue(WatchListDetailState.RemoveLoading.INSTANCE);
        int i4 = AudioAttributesCompatParcelizer + 63;
        AudioAttributesImplApi21Parcelizer = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static final void ITrustedWebActivityCallbackStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 109;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
    }

    private static final Unit ColorUtilsCompanion(WatchlistDetailViewModel watchlistDetailViewModel, WatchlistDetail watchlistDetail) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(watchlistDetailViewModel, "");
        watchlistDetailViewModel.ArtificialStackFrames = watchlistDetail;
        MutableLiveData<WatchlistDetail> mutableLiveData = watchlistDetailViewModel._CREATION;
        Intrinsics.checkNotNull(watchlistDetail);
        mutableLiveData.setValue(ColorUtilsCompanion(watchlistDetail));
        WatchlistDetailGraphTime watchlistDetailGraphTime = watchlistDetail.getWatchlistDetailGraphTime();
        Intrinsics.checkNotNull(watchlistDetailGraphTime);
        watchlistDetailViewModel.ICustomTabsService_Parcel.setValue(watchlistDetailGraphTime.getInitialTitlePeriodicity());
        watchlistDetailViewModel.ICustomTabsServiceDefault.setValue(watchlistDetailGraphTime.getOptionGraphTime());
        watchlistDetailViewModel.Messages_gKt.setValue(watchlistDetailGraphTime.getInitialFilter());
        watchlistDetailViewModel.IsEnabledMessage(watchlistDetailGraphTime.getInitialFilter());
        watchlistDetailViewModel.ITrustedWebActivityServiceStubProxy = watchlistDetailGraphTime.getInitialPeriodicity();
        watchlistDetailViewModel.INotificationSideChannelDefault = watchlistDetailGraphTime.getInitialPeriodicityQuantity();
        watchlistDetailViewModel.ITrustedWebActivityServiceStub = watchlistDetailGraphTime.getInitialTitle();
        MutableLiveData<WatchListDetailState> mutableLiveData2 = watchlistDetailViewModel.ICustomTabsService;
        String name = watchlistDetail.getQuote().getName();
        String initialTitle = null;
        mutableLiveData2.setValue(name != null ? new WatchListDetailState.Success(name) : null);
        InsightContent insight = watchlistDetail.getInsight();
        if (insight != null) {
            int i2 = AudioAttributesImplApi21Parcelizer + 21;
            AudioAttributesCompatParcelizer = i2 % 128;
            int i3 = i2 % 2;
            watchlistDetailViewModel.FlutterError.onNext(insight);
        }
        watchlistDetailViewModel.ICustomTabsCallbackDefault.setValue(0);
        watchlistDetailViewModel.IEngagementSignalsCallbackStubProxy.setValue(Boolean.valueOf(watchlistDetail.getInsight() != null));
        watchlistDetailViewModel.WakelockPlusApiCompanion.onNext(watchlistDetail.getQuote());
        WatchlistDetailGraphTime watchlistDetailGraphTime2 = watchlistDetail.getWatchlistDetailGraphTime();
        if (watchlistDetailGraphTime2 != null) {
            int i4 = AudioAttributesImplApi21Parcelizer + 119;
            AudioAttributesCompatParcelizer = i4 % 128;
            int i5 = i4 % 2;
            initialTitle = watchlistDetailGraphTime2.getInitialTitle();
        }
        watchlistDetailViewModel.INotificationSideChannelStub = String.valueOf(initialTitle);
        String str = watchlistDetailViewModel.ITrustedWebActivityServiceStubProxy;
        Intrinsics.checkNotNull(str);
        String str2 = watchlistDetailViewModel.INotificationSideChannelDefault;
        Intrinsics.checkNotNull(str2);
        String str3 = watchlistDetailViewModel.ITrustedWebActivityServiceStub;
        watchlistDetailViewModel.IsEnabledMessageCompanion(str, str2, str3 != null ? str3 : "");
        watchlistDetailViewModel.INotificationSideChannel = true;
        watchlistDetailViewModel.INotificationSideChannel();
        return Unit.INSTANCE;
    }

    private static final void ITrustedWebActivityServiceDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 61;
        AudioAttributesCompatParcelizer = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = AudioAttributesCompatParcelizer + 43;
        AudioAttributesImplApi21Parcelizer = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static final Unit ICustomTabsCallbackDefault(WatchlistDetailViewModel watchlistDetailViewModel, Throwable th) {
        MutableLiveData<Integer> mutableLiveData;
        int i;
        int i2 = 2 % 2;
        int i3 = AudioAttributesImplApi21Parcelizer + 61;
        AudioAttributesCompatParcelizer = i3 % 128;
        if (i3 % 2 == 0) {
            Intrinsics.checkNotNullParameter(watchlistDetailViewModel, "");
            CrashReporter crashReporter = watchlistDetailViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0;
            Intrinsics.checkNotNull(th);
            crashReporter.FlutterError(th);
            mutableLiveData = watchlistDetailViewModel.ICustomTabsCallbackDefault;
            i = 0;
        } else {
            Intrinsics.checkNotNullParameter(watchlistDetailViewModel, "");
            CrashReporter crashReporter2 = watchlistDetailViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0;
            Intrinsics.checkNotNull(th);
            crashReporter2.FlutterError(th);
            mutableLiveData = watchlistDetailViewModel.ICustomTabsCallbackDefault;
            i = 1;
        }
        mutableLiveData.setValue(i);
        watchlistDetailViewModel.ITrustedWebActivityService.setValue(Boolean.FALSE);
        Unit unit = Unit.INSTANCE;
        int i4 = AudioAttributesImplApi21Parcelizer + 1;
        AudioAttributesCompatParcelizer = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private final void FlutterError(Single<Pair<Boolean, InsightContent>> p0) {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<WatchlistDetail> singleDoFinally = this.IsEnabledMessageCompanion.FlutterError(p0).subscribeOn(this.ColorUtils).observeOn(this.IsEnabledMessage).doFinally(new Action() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 47;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                WatchlistDetailViewModel.ColorUtils(this.ColorUtilsCompanion);
                if (i4 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel$$ExternalSyntheticLambda2
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 75;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = WatchlistDetailViewModel.ColorUtils(this.ColorUtils, (WatchlistDetail) obj);
                int i5 = FlutterError + 77;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtils;
            }
        };
        Consumer<? super WatchlistDetail> consumer = new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 31;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                WatchlistDetailViewModel.IsEnabledMessage(function1, obj);
                if (i4 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 75;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    WatchlistDetailViewModel.Messages_gKt(this.IsEnabledMessage, (Throwable) obj);
                    throw null;
                }
                Unit unitMessages_gKt = WatchlistDetailViewModel.Messages_gKt(this.IsEnabledMessage, (Throwable) obj);
                int i4 = FlutterError + 63;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return unitMessages_gKt;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleDoFinally.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 37;
                ColorUtilsCompanion = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    WatchlistDetailViewModel.ToggleMessage(function12, obj);
                    obj2.hashCode();
                    throw null;
                }
                WatchlistDetailViewModel.ToggleMessage(function12, obj);
                int i4 = FlutterError + 21;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return;
                }
                obj2.hashCode();
                throw null;
            }
        }));
        this.WakelockPlusApiCodec.FlutterError(new SelectableTextDataBindingViewRenderer(this));
        int i2 = AudioAttributesImplApi21Parcelizer + 99;
        AudioAttributesCompatParcelizer = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void ITrustedWebActivityCallback() {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 89;
        AudioAttributesCompatParcelizer = i2 % 128;
        int i3 = i2 % 2;
        ITrustedWebActivityServiceStubProxy();
        if (i3 == 0) {
            throw null;
        }
        int i4 = AudioAttributesImplApi21Parcelizer + 35;
        AudioAttributesCompatParcelizer = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003e A[PHI: r2
      0x003e: PHI (r2v4 java.lang.String) = (r2v3 java.lang.String), (r2v6 java.lang.String) binds: [B:12:0x003c, B:9:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ITrustedWebActivityServiceDefault() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel.AudioAttributesCompatParcelizer
            int r1 = r1 + 33
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel.AudioAttributesImplApi21Parcelizer = r2
            int r1 = r1 % r0
            java.lang.String r1 = r5.ITrustedWebActivityServiceStubProxy
            if (r1 == 0) goto L54
            int r3 = r2 + 49
            int r4 = r3 % 128
            br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel.AudioAttributesCompatParcelizer = r4
            int r3 = r3 % r0
            java.lang.String r3 = r5.INotificationSideChannelDefault
            if (r3 == 0) goto L54
            int r2 = r2 + 73
            int r3 = r2 % 128
            br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel.AudioAttributesCompatParcelizer = r3
            int r2 = r2 % r0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            if (r2 != 0) goto L35
            java.lang.String r2 = r5.INotificationSideChannelDefault
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            java.lang.String r3 = r5.ITrustedWebActivityServiceStub
            r4 = 65
            int r4 = r4 / 0
            if (r3 != 0) goto L51
            goto L3e
        L35:
            java.lang.String r2 = r5.INotificationSideChannelDefault
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            java.lang.String r3 = r5.ITrustedWebActivityServiceStub
            if (r3 != 0) goto L51
        L3e:
            int r3 = br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel.AudioAttributesImplApi21Parcelizer
            int r3 = r3 + 39
            int r4 = r3 % 128
            br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel.AudioAttributesCompatParcelizer = r4
            int r3 = r3 % r0
            if (r3 == 0) goto L4c
            java.lang.String r3 = ""
            goto L51
        L4c:
            r0 = 0
            r0.hashCode()
            throw r0
        L51:
            r5.IsEnabledMessageCompanion(r1, r2, r3)
        L54:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel.ITrustedWebActivityServiceDefault():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0027 A[PHI: r1 r2
      0x0027: PHI (r1v5 io.reactivex.disposables.CompositeDisposable) = (r1v4 io.reactivex.disposables.CompositeDisposable), (r1v7 io.reactivex.disposables.CompositeDisposable) binds: [B:8:0x0025, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]
      0x0027: PHI (r2v2 br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailInteractor) = 
      (r2v1 br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailInteractor)
      (r2v9 br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailInteractor)
     binds: [B:8:0x0025, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IEngagementSignalsCallbackStub() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel.AudioAttributesImplApi21Parcelizer
            int r1 = r1 + 75
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel.AudioAttributesCompatParcelizer = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L1d
            io.reactivex.disposables.CompositeDisposable r1 = r5.getCompositeDisposable()
            br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailInteractor r2 = r5.IsEnabledMessageCompanion
            java.lang.String r3 = r5.ColorUtilsCompanion
            r4 = 16
            int r4 = r4 / 0
            if (r3 != 0) goto L36
            goto L27
        L1d:
            io.reactivex.disposables.CompositeDisposable r1 = r5.getCompositeDisposable()
            br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailInteractor r2 = r5.IsEnabledMessageCompanion
            java.lang.String r3 = r5.ColorUtilsCompanion
            if (r3 != 0) goto L36
        L27:
            int r3 = br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel.AudioAttributesImplApi21Parcelizer
            int r3 = r3 + 45
            int r4 = r3 % 128
            br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel.AudioAttributesCompatParcelizer = r4
            int r3 = r3 % r0
            if (r3 != 0) goto L34
            r3 = 3
            int r3 = r3 % r0
        L34:
            java.lang.String r3 = ""
        L36:
            io.reactivex.Single r0 = r2.IsEnabledMessage(r3)
            io.reactivex.Scheduler r2 = r5.IsEnabledMessage
            io.reactivex.Single r0 = r0.observeOn(r2)
            io.reactivex.Scheduler r2 = r5.ColorUtils
            io.reactivex.Single r0 = r0.subscribeOn(r2)
            br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel$$ExternalSyntheticLambda24 r2 = new br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel$$ExternalSyntheticLambda24
            br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel$$ExternalSyntheticLambda23 r3 = new br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel$$ExternalSyntheticLambda23
            r3.<init>()
            r2.<init>()
            io.reactivex.Single r0 = r0.doOnSubscribe(r2)
            br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel$$ExternalSyntheticLambda25 r2 = new br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel$$ExternalSyntheticLambda25
            r2.<init>()
            io.reactivex.Single r0 = r0.doFinally(r2)
            br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel$$ExternalSyntheticLambda27 r2 = new br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel$$ExternalSyntheticLambda27
            br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel$$ExternalSyntheticLambda26 r3 = new br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel$$ExternalSyntheticLambda26
            r3.<init>()
            r2.<init>()
            br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel$$ExternalSyntheticLambda28 r3 = new br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel$$ExternalSyntheticLambda28
            r3.<init>()
            br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel$$ExternalSyntheticLambda29 r4 = new br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel$$ExternalSyntheticLambda29
            r4.<init>()
            io.reactivex.disposables.Disposable r0 = r0.subscribe(r2, r4)
            r1.ColorUtilsCompanion(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel.IEngagementSignalsCallbackStub():void");
    }

    private static final void ITrustedWebActivityCallback(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 11;
        AudioAttributesCompatParcelizer = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = AudioAttributesImplApi21Parcelizer + 57;
        AudioAttributesCompatParcelizer = i3 % 128;
        int i4 = i3 % 2;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda0(Object[] objArr) {
        WatchlistDetailViewModel watchlistDetailViewModel = (WatchlistDetailViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 71;
        AudioAttributesCompatParcelizer = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(watchlistDetailViewModel, "");
            watchlistDetailViewModel.ICustomTabsService.setValue(WatchListDetailState.Loading.INSTANCE);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(watchlistDetailViewModel, "");
        watchlistDetailViewModel.ICustomTabsService.setValue(WatchListDetailState.Loading.INSTANCE);
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void WakelockPlusApiCodec(WatchlistDetailViewModel watchlistDetailViewModel) {
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 111;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(watchlistDetailViewModel, "");
            watchlistDetailViewModel.ICustomTabsService.setValue(WatchListDetailState.RemoveLoading.INSTANCE);
        } else {
            Intrinsics.checkNotNullParameter(watchlistDetailViewModel, "");
            watchlistDetailViewModel.ICustomTabsService.setValue(WatchListDetailState.RemoveLoading.INSTANCE);
            int i3 = 0 / 0;
        }
    }

    private static /* synthetic */ Object IEngagementSignalsCallbackDefault(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 121;
        AudioAttributesCompatParcelizer = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = AudioAttributesImplApi21Parcelizer + 99;
        AudioAttributesCompatParcelizer = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static final Unit IsEnabledMessage(WatchlistDetailViewModel watchlistDetailViewModel, String str) {
        Quote quote;
        String name;
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 85;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        String str2 = "";
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(watchlistDetailViewModel, "");
            IWatchlistDetailAnalytics iWatchlistDetailAnalytics = watchlistDetailViewModel.ToggleMessageCompanion;
            String str3 = watchlistDetailViewModel.ColorUtilsCompanion;
            watchlistDetailViewModel._CREATION.getValue();
            throw null;
        }
        Intrinsics.checkNotNullParameter(watchlistDetailViewModel, "");
        IWatchlistDetailAnalytics iWatchlistDetailAnalytics2 = watchlistDetailViewModel.ToggleMessageCompanion;
        String str4 = watchlistDetailViewModel.ColorUtilsCompanion;
        WatchlistDetail value = watchlistDetailViewModel._CREATION.getValue();
        if (value == null || (quote = value.getQuote()) == null || (name = quote.getName()) == null) {
            int i3 = AudioAttributesCompatParcelizer + 115;
            AudioAttributesImplApi21Parcelizer = i3 % 128;
            int i4 = i3 % 2;
        } else {
            str2 = name;
        }
        iWatchlistDetailAnalytics2.IsEnabledMessageCompanion(str4, str2);
        watchlistDetailViewModel.ITrustedWebActivityCallbackStubProxy.setValue(str);
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 15;
        AudioAttributesCompatParcelizer = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            return null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        obj2.hashCode();
        throw null;
    }

    private static final Unit _BOUNDARY(WatchlistDetailViewModel watchlistDetailViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 61;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(watchlistDetailViewModel, "");
        CrashReporter crashReporter = watchlistDetailViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0;
        Intrinsics.checkNotNull(th);
        crashReporter.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        int i4 = AudioAttributesImplApi21Parcelizer + 101;
        AudioAttributesCompatParcelizer = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void INotificationSideChannel() {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 51;
        AudioAttributesCompatParcelizer = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessageCompanion.ColorUtils();
        this.ITrustedWebActivityService.setValue(Boolean.FALSE);
        int i4 = AudioAttributesImplApi21Parcelizer + 83;
        AudioAttributesCompatParcelizer = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 58 / 0;
        }
    }

    private static final void IPostMessageService_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 109;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = AudioAttributesImplApi21Parcelizer + 83;
        AudioAttributesCompatParcelizer = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 91 / 0;
        }
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        WatchlistDetailViewModel watchlistDetailViewModel = (WatchlistDetailViewModel) objArr[0];
        Boolean bool = (Boolean) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(watchlistDetailViewModel, "");
        if (!(!bool.booleanValue())) {
            int i2 = AudioAttributesCompatParcelizer + 59;
            AudioAttributesImplApi21Parcelizer = i2 % 128;
            if (i2 % 2 != 0) {
                LiveDataExtensionsKt.ColorUtils(watchlistDetailViewModel.ITrustedWebActivityCallbackStub, Unit.INSTANCE);
                watchlistDetailViewModel.ITrustedWebActivityServiceStub();
                throw null;
            }
            LiveDataExtensionsKt.ColorUtils(watchlistDetailViewModel.ITrustedWebActivityCallbackStub, Unit.INSTANCE);
            watchlistDetailViewModel.ITrustedWebActivityServiceStub();
        }
        Unit unit = Unit.INSTANCE;
        int i3 = AudioAttributesCompatParcelizer + 85;
        AudioAttributesImplApi21Parcelizer = i3 % 128;
        int i4 = i3 % 2;
        return unit;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda1(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 77;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            return null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        throw null;
    }

    private static final Unit WakelockPlusApiCompanionExternalSyntheticLambda1(WatchlistDetailViewModel watchlistDetailViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 71;
        AudioAttributesCompatParcelizer = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(watchlistDetailViewModel, "");
            CrashReporter crashReporter = watchlistDetailViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0;
            Intrinsics.checkNotNull(th);
            crashReporter.FlutterError(th);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(watchlistDetailViewModel, "");
        CrashReporter crashReporter2 = watchlistDetailViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0;
        Intrinsics.checkNotNull(th);
        crashReporter2.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ITrustedWebActivityServiceStub() {
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 51;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        if (i2 % 2 != 0) {
            getCompositeDisposable().ColorUtilsCompanion(this.IsEnabledMessageCompanion.ToggleMessage().observeOn(this.IsEnabledMessage).subscribeOn(this.ColorUtils).subscribe());
            int i3 = 73 / 0;
        } else {
            getCompositeDisposable().ColorUtilsCompanion(this.IsEnabledMessageCompanion.ToggleMessage().observeOn(this.IsEnabledMessage).subscribeOn(this.ColorUtils).subscribe());
        }
        int i4 = AudioAttributesCompatParcelizer + 83;
        AudioAttributesImplApi21Parcelizer = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 78 / 0;
        }
    }

    private static /* synthetic */ Object _BOUNDARY(Object[] objArr) {
        WatchlistDetailViewModel watchlistDetailViewModel = (WatchlistDetailViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 11;
        AudioAttributesCompatParcelizer = i2 % 128;
        if (i2 % 2 != 0) {
            watchlistDetailViewModel.read();
            watchlistDetailViewModel.ITrustedWebActivityCallbackStubProxy();
            watchlistDetailViewModel.ITrustedWebActivityCallback_Parcel();
            return null;
        }
        watchlistDetailViewModel.read();
        watchlistDetailViewModel.ITrustedWebActivityCallbackStubProxy();
        watchlistDetailViewModel.ITrustedWebActivityCallback_Parcel();
        throw null;
    }

    private final void ITrustedWebActivityCallback_Parcel() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<ConnectionResult> singleObserveOn = this.IsEnabledMessageCompanion.FlutterError().subscribeOn(this.ColorUtils).observeOn(this.IsEnabledMessage);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 105;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                WatchlistDetailViewModel watchlistDetailViewModel = this.IsEnabledMessageCompanion;
                if (i4 != 0) {
                    return WatchlistDetailViewModel.FlutterError(watchlistDetailViewModel);
                }
                Unit unitFlutterError = WatchlistDetailViewModel.FlutterError(watchlistDetailViewModel);
                int i5 = 61 / 0;
                return unitFlutterError;
            }
        };
        Single<ConnectionResult> singleDoOnSubscribe = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel$$ExternalSyntheticLambda11
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 15;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                WatchlistDetailViewModel.WakelockPlusApiCompanion(function1, obj);
                int i5 = IsEnabledMessage + 35;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 19 / 0;
                }
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel$$ExternalSyntheticLambda22
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 105;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = WatchlistDetailViewModel.ColorUtils(this.ColorUtils, (ConnectionResult) obj);
                int i5 = ColorUtilsCompanion + 107;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitColorUtils;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Consumer<? super ConnectionResult> consumer = new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel$$ExternalSyntheticLambda33
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 63;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    WatchlistDetailViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0(function12, obj);
                    throw null;
                }
                WatchlistDetailViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0(function12, obj);
                int i4 = ColorUtilsCompanion + 75;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel$$ExternalSyntheticLambda44
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 113;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = WatchlistDetailViewModel.FlutterError(this.ColorUtils, (Throwable) obj);
                if (i4 != 0) {
                    int i5 = 37 / 0;
                }
                return unitFlutterError;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleDoOnSubscribe.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel$$ExternalSyntheticLambda45
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 27;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                WatchlistDetailViewModel.CoroutineDebuggingKt(function13, obj);
                if (i4 != 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        int i2 = AudioAttributesCompatParcelizer + 43;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void ICustomTabsServiceDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 43;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = AudioAttributesImplApi21Parcelizer + 15;
        AudioAttributesCompatParcelizer = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    private static final Unit WakelockPlusApi(WatchlistDetailViewModel watchlistDetailViewModel) {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 119;
        AudioAttributesCompatParcelizer = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(watchlistDetailViewModel, "");
            boolean z = watchlistDetailViewModel.INotificationSideChannel;
            throw null;
        }
        Intrinsics.checkNotNullParameter(watchlistDetailViewModel, "");
        if (!watchlistDetailViewModel.INotificationSideChannel) {
            int i3 = AudioAttributesCompatParcelizer + 7;
            AudioAttributesImplApi21Parcelizer = i3 % 128;
            if (i3 % 2 != 0) {
                watchlistDetailViewModel.ICustomTabsService.setValue(WatchListDetailState.Loading.INSTANCE);
                obj.hashCode();
                throw null;
            }
            watchlistDetailViewModel.ICustomTabsService.setValue(WatchListDetailState.Loading.INSTANCE);
        }
        return Unit.INSTANCE;
    }

    private static final void ICustomTabsCallbackStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 125;
        AudioAttributesCompatParcelizer = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = AudioAttributesImplApi21Parcelizer + 117;
        AudioAttributesCompatParcelizer = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit FlutterError(WatchlistDetailViewModel watchlistDetailViewModel, ConnectionResult connectionResult) {
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 117;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(watchlistDetailViewModel, "");
        if (connectionResult.getConnected()) {
            watchlistDetailViewModel.ToggleMessage.onNext(Boolean.valueOf(connectionResult.getConnected()));
            if (watchlistDetailViewModel.ArtificialStackFrames == null) {
                watchlistDetailViewModel.ITrustedWebActivityServiceStubProxy();
                int i4 = AudioAttributesCompatParcelizer + 87;
                AudioAttributesImplApi21Parcelizer = i4 % 128;
                int i5 = i4 % 2;
            } else {
                watchlistDetailViewModel.INotificationSideChannel_Parcel();
            }
        } else {
            watchlistDetailViewModel.ICustomTabsService.setValue(WatchListDetailState.RemoveLoading.INSTANCE);
        }
        return Unit.INSTANCE;
    }

    private static final void ICustomTabsService_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 11;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = AudioAttributesCompatParcelizer + 43;
        AudioAttributesImplApi21Parcelizer = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static final Unit WakelockPlusApiCompanion(WatchlistDetailViewModel watchlistDetailViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 7;
        AudioAttributesCompatParcelizer = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(watchlistDetailViewModel, "");
        watchlistDetailViewModel.ICustomTabsService.setValue(WatchListDetailState.RemoveLoading.INSTANCE);
        CrashReporter crashReporter = watchlistDetailViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0;
        Intrinsics.checkNotNull(th);
        crashReporter.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        int i4 = AudioAttributesCompatParcelizer + 107;
        AudioAttributesImplApi21Parcelizer = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private void INotificationSideChannel_Parcel() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        WatchlistDetailInteractor watchlistDetailInteractor = this.IsEnabledMessageCompanion;
        WatchlistDetail watchlistDetail = this.ArtificialStackFrames;
        Intrinsics.checkNotNull(watchlistDetail);
        Single<WatchlistDetail> singleDoFinally = watchlistDetailInteractor.IsEnabledMessageCompanion(watchlistDetail).subscribeOn(this.ColorUtils).observeOn(this.IsEnabledMessage).doFinally(new Action() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel$$ExternalSyntheticLambda30
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 115;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                WatchlistDetailViewModel.IsEnabledMessageCompanion(this.ColorUtils);
                int i5 = ColorUtilsCompanion + 97;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel$$ExternalSyntheticLambda31
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 111;
                IsEnabledMessageCompanion = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    WatchlistDetailViewModel.IsEnabledMessage(this.IsEnabledMessage, (WatchlistDetail) obj);
                    throw null;
                }
                Unit unitIsEnabledMessage = WatchlistDetailViewModel.IsEnabledMessage(this.IsEnabledMessage, (WatchlistDetail) obj);
                int i4 = ColorUtilsCompanion + 97;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return unitIsEnabledMessage;
                }
                obj2.hashCode();
                throw null;
            }
        };
        Consumer<? super WatchlistDetail> consumer = new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel$$ExternalSyntheticLambda32
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 53;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                WatchlistDetailViewModel.ColorUtilsCompanion(function1, obj);
                int i5 = ColorUtils + 17;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel$$ExternalSyntheticLambda34
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 121;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitWakelockPlusApi = WatchlistDetailViewModel.WakelockPlusApi(this.ColorUtilsCompanion, (Throwable) obj);
                if (i4 != 0) {
                    int i5 = 86 / 0;
                }
                return unitWakelockPlusApi;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleDoFinally.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel$$ExternalSyntheticLambda35
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 7;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Object[] objArr = {function12, obj};
                WatchlistDetailViewModel.IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), 1134803651, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), objArr, -1134803646);
                int i5 = FlutterError + 25;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        }));
        int i2 = AudioAttributesImplApi21Parcelizer + 99;
        AudioAttributesCompatParcelizer = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void _BOUNDARY(WatchlistDetailViewModel watchlistDetailViewModel) {
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 109;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(watchlistDetailViewModel, "");
        watchlistDetailViewModel.ICustomTabsService.setValue(WatchListDetailState.RemoveLoading.INSTANCE);
        int i4 = AudioAttributesCompatParcelizer + 29;
        AudioAttributesImplApi21Parcelizer = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void ITrustedWebActivityCallbackStubProxy(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 107;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = AudioAttributesCompatParcelizer + 15;
        AudioAttributesImplApi21Parcelizer = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static final void INotificationSideChannelDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 31;
        AudioAttributesCompatParcelizer = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = AudioAttributesCompatParcelizer + 85;
        AudioAttributesImplApi21Parcelizer = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 90 / 0;
        }
    }

    private static final Unit ToggleMessage(WatchlistDetailViewModel watchlistDetailViewModel, WatchlistDetail watchlistDetail) {
        int i = 2 % 2;
        String str = "";
        Intrinsics.checkNotNullParameter(watchlistDetailViewModel, "");
        Intrinsics.checkNotNull(watchlistDetail);
        watchlistDetailViewModel.IsEnabledMessage(watchlistDetail);
        String str2 = watchlistDetailViewModel.ITrustedWebActivityServiceStubProxy;
        Intrinsics.checkNotNull(str2);
        String str3 = watchlistDetailViewModel.INotificationSideChannelDefault;
        Intrinsics.checkNotNull(str3);
        String str4 = watchlistDetailViewModel.ITrustedWebActivityServiceStub;
        if (str4 == null) {
            int i2 = AudioAttributesCompatParcelizer + 5;
            AudioAttributesImplApi21Parcelizer = i2 % 128;
            int i3 = i2 % 2;
        } else {
            str = str4;
        }
        watchlistDetailViewModel.IsEnabledMessageCompanion(str2, str3, str);
        Unit unit = Unit.INSTANCE;
        int i4 = AudioAttributesImplApi21Parcelizer + 115;
        AudioAttributesCompatParcelizer = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 36 / 0;
        }
        return unit;
    }

    private static final Unit CoroutineDebuggingKt(WatchlistDetailViewModel watchlistDetailViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 103;
        AudioAttributesCompatParcelizer = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(watchlistDetailViewModel, "");
        CrashReporter crashReporter = watchlistDetailViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0;
        Intrinsics.checkNotNull(th);
        crashReporter.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        int i4 = AudioAttributesImplApi21Parcelizer + 93;
        AudioAttributesCompatParcelizer = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final void ITrustedWebActivityCallbackStubProxy() {
        int i = 2 % 2;
        this.INotificationSideChannelStubProxy.ColorUtilsCompanion();
        CompositeDisposable compositeDisposable = this.INotificationSideChannelStubProxy;
        Flowable<WatchlistDetail> flowableObserveOn = this.IsEnabledMessageCompanion.Messages_gKt().subscribeOn(this.ColorUtils).observeOn(this.IsEnabledMessage);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 83;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                WatchlistDetailViewModel watchlistDetailViewModel = this.FlutterError;
                WatchlistDetail watchlistDetail = (WatchlistDetail) obj;
                if (i4 != 0) {
                    return WatchlistDetailViewModel.FlutterError(watchlistDetailViewModel, watchlistDetail);
                }
                Unit unitFlutterError = WatchlistDetailViewModel.FlutterError(watchlistDetailViewModel, watchlistDetail);
                int i5 = 90 / 0;
                return unitFlutterError;
            }
        };
        Consumer<? super WatchlistDetail> consumer = new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel$$ExternalSyntheticLambda7
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 23;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                WatchlistDetailViewModel.IsEnabledMessageCompanion(function1, obj);
                int i5 = FlutterError + 123;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel$$ExternalSyntheticLambda8
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 93;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                WatchlistDetailViewModel watchlistDetailViewModel = this.ColorUtilsCompanion;
                Throwable th = (Throwable) obj;
                if (i4 == 0) {
                    return WatchlistDetailViewModel.IsEnabledMessageCompanion(watchlistDetailViewModel, th);
                }
                WatchlistDetailViewModel.IsEnabledMessageCompanion(watchlistDetailViewModel, th);
                throw null;
            }
        };
        compositeDisposable.ColorUtilsCompanion(flowableObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel$$ExternalSyntheticLambda9
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 69;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Object[] objArr = {function12, obj};
                WatchlistDetailViewModel.IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), 592633871, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), objArr, -592633865);
                int i5 = FlutterError + 69;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        }));
        int i2 = AudioAttributesImplApi21Parcelizer + 99;
        AudioAttributesCompatParcelizer = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 64 / 0;
        }
    }

    private static final void ICustomTabsServiceStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 57;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = AudioAttributesCompatParcelizer + 79;
        AudioAttributesImplApi21Parcelizer = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ICustomTabsCallback_Parcel(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 109;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = AudioAttributesCompatParcelizer + 9;
        AudioAttributesImplApi21Parcelizer = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 9 / 0;
        }
        return null;
    }

    private static /* synthetic */ Object _CREATION(Object[] objArr) {
        WatchlistDetailViewModel watchlistDetailViewModel = (WatchlistDetailViewModel) objArr[0];
        WatchlistDetail watchlistDetail = (WatchlistDetail) objArr[1];
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 17;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(watchlistDetailViewModel, "");
            Intrinsics.checkNotNull(watchlistDetail);
            watchlistDetailViewModel.IsEnabledMessage(watchlistDetail);
            Unit unit = Unit.INSTANCE;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(watchlistDetailViewModel, "");
        Intrinsics.checkNotNull(watchlistDetail);
        watchlistDetailViewModel.IsEnabledMessage(watchlistDetail);
        Unit unit2 = Unit.INSTANCE;
        int i3 = AudioAttributesCompatParcelizer + 77;
        AudioAttributesImplApi21Parcelizer = i3 % 128;
        if (i3 % 2 == 0) {
            return unit2;
        }
        throw null;
    }

    private static final Unit WakelockPlusApiCompanioncodec2(WatchlistDetailViewModel watchlistDetailViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 25;
        AudioAttributesCompatParcelizer = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(watchlistDetailViewModel, "");
            CrashReporter crashReporter = watchlistDetailViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0;
            Intrinsics.checkNotNull(th);
            crashReporter.FlutterError(th);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(watchlistDetailViewModel, "");
        CrashReporter crashReporter2 = watchlistDetailViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0;
        Intrinsics.checkNotNull(th);
        crashReporter2.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private void IsEnabledMessage(WatchlistDetail p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (this.ArtificialStackFrames != null) {
            this.ArtificialStackFrames = p0;
            this._CREATION.setValue(p0);
            this.WakelockPlusApiCompanion.onNext(p0.getQuote());
            int i2 = AudioAttributesCompatParcelizer + 111;
            AudioAttributesImplApi21Parcelizer = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 4 % 5;
            }
        }
        int i4 = AudioAttributesImplApi21Parcelizer + 85;
        AudioAttributesCompatParcelizer = i4 % 128;
        int i5 = i4 % 2;
    }

    private void read() {
        int i = 2 % 2;
        this.INotificationSideChannel_Parcel.ColorUtilsCompanion();
        CompositeDisposable compositeDisposable = this.INotificationSideChannel_Parcel;
        Observable<StockExchangeConnectionState> observableIsEnabledMessageCompanion = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel$$ExternalSyntheticLambda36
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitIsEnabledMessageCompanion;
                int i2 = 2 % 2;
                int i3 = FlutterError + 27;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    unitIsEnabledMessageCompanion = WatchlistDetailViewModel.IsEnabledMessageCompanion(this.ColorUtilsCompanion, (StockExchangeConnectionState) obj);
                    int i4 = 68 / 0;
                } else {
                    unitIsEnabledMessageCompanion = WatchlistDetailViewModel.IsEnabledMessageCompanion(this.ColorUtilsCompanion, (StockExchangeConnectionState) obj);
                }
                int i5 = FlutterError + 85;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 88 / 0;
                }
                return unitIsEnabledMessageCompanion;
            }
        };
        Consumer<? super StockExchangeConnectionState> consumer = new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel$$ExternalSyntheticLambda37
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 89;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    WatchlistDetailViewModel._CREATION(function1, obj);
                    int i4 = 9 / 0;
                } else {
                    WatchlistDetailViewModel._CREATION(function1, obj);
                }
                int i5 = ColorUtils + 77;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel$$ExternalSyntheticLambda38
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 41;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitToggleMessage = WatchlistDetailViewModel.ToggleMessage(this.FlutterError, (Throwable) obj);
                int i5 = ColorUtilsCompanion + 55;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unitToggleMessage;
            }
        };
        compositeDisposable.ColorUtilsCompanion(observableIsEnabledMessageCompanion.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel$$ExternalSyntheticLambda39
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 93;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                WatchlistDetailViewModel.WakelockPlusApi(function12, obj);
                int i5 = ColorUtils + 11;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        }));
        int i2 = AudioAttributesCompatParcelizer + 113;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void ICustomTabsServiceStubProxy(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 23;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = AudioAttributesImplApi21Parcelizer + 37;
        AudioAttributesCompatParcelizer = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit FlutterError(WatchlistDetailViewModel watchlistDetailViewModel, StockExchangeConnectionState stockExchangeConnectionState) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(watchlistDetailViewModel, "");
        if (stockExchangeConnectionState instanceof StockExchangeConnectionState.CONNECTED) {
            watchlistDetailViewModel.ICustomTabsService.setValue(WatchListDetailState.Connected.INSTANCE);
            IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), 863117433, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), new Object[]{watchlistDetailViewModel}, -863117413);
        } else if (stockExchangeConnectionState instanceof StockExchangeConnectionState.CONNECTING) {
            int i2 = AudioAttributesCompatParcelizer + 73;
            AudioAttributesImplApi21Parcelizer = i2 % 128;
            int i3 = i2 % 2;
            if (!(!watchlistDetailViewModel.INotificationSideChannel)) {
                watchlistDetailViewModel.ICustomTabsService.setValue(WatchListDetailState.Connecting.INSTANCE);
            }
        } else {
            watchlistDetailViewModel.ICustomTabsService.setValue(WatchListDetailState.Disconnect.INSTANCE);
        }
        Unit unit = Unit.INSTANCE;
        int i4 = AudioAttributesCompatParcelizer + 79;
        AudioAttributesImplApi21Parcelizer = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void IEngagementSignalsCallback(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 33;
        AudioAttributesCompatParcelizer = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
    }

    private static /* synthetic */ Object ICustomTabsService_Parcel(Object[] objArr) {
        WatchlistDetailViewModel watchlistDetailViewModel = (WatchlistDetailViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 115;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(watchlistDetailViewModel, "");
            CrashReporter crashReporter = watchlistDetailViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0;
            Intrinsics.checkNotNull(th);
            crashReporter.FlutterError(th);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(watchlistDetailViewModel, "");
        CrashReporter crashReporter2 = watchlistDetailViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0;
        Intrinsics.checkNotNull(th);
        crashReporter2.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private void IsEnabledMessageCompanion(String p0, String p1, String p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        this.ITrustedWebActivityServiceStubProxy = p0;
        this.INotificationSideChannelDefault = p1;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<ChartItem> singleObserveOn = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(p0, p1, p2).subscribeOn(this.ColorUtils).observeOn(this.IsEnabledMessage);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel$$ExternalSyntheticLambda10
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 75;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    WatchlistDetailViewModel.ToggleMessageCompanion(this.IsEnabledMessageCompanion);
                    throw null;
                }
                Unit unitToggleMessageCompanion = WatchlistDetailViewModel.ToggleMessageCompanion(this.IsEnabledMessageCompanion);
                int i4 = IsEnabledMessage + 105;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    return unitToggleMessageCompanion;
                }
                throw null;
            }
        };
        Single<ChartItem> singleDoFinally = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel$$ExternalSyntheticLambda13
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 5;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    Object[] objArr = {function1, obj};
                    WatchlistDetailViewModel.IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), 2079268310, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), objArr, -2079268293);
                    throw null;
                }
                Object[] objArr2 = {function1, obj};
                WatchlistDetailViewModel.IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), 2079268310, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), objArr2, -2079268293);
                int i4 = FlutterError + 73;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
            }
        }).doFinally(new Action() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel$$ExternalSyntheticLambda14
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 59;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    Object[] objArr = {this.ColorUtils};
                    WatchlistDetailViewModel.IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), -865302014, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), objArr, 865302025);
                    int i4 = 80 / 0;
                } else {
                    Object[] objArr2 = {this.ColorUtils};
                    WatchlistDetailViewModel.IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), -865302014, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), objArr2, 865302025);
                }
                int i5 = IsEnabledMessage + 9;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel$$ExternalSyntheticLambda15
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitMessages_gKt;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 51;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    unitMessages_gKt = WatchlistDetailViewModel.Messages_gKt(this.FlutterError);
                    int i4 = 9 / 0;
                } else {
                    unitMessages_gKt = WatchlistDetailViewModel.Messages_gKt(this.FlutterError);
                }
                int i5 = IsEnabledMessageCompanion + 49;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unitMessages_gKt;
            }
        };
        Single<ChartItem> singleDoOnError = singleDoFinally.doOnError(new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel$$ExternalSyntheticLambda16
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 9;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                WatchlistDetailViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1(function12, obj);
                int i5 = ColorUtilsCompanion + 51;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    throw null;
                }
            }
        });
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel$$ExternalSyntheticLambda17
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 27;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    WatchlistDetailViewModel.ColorUtils(this.FlutterError, (ChartItem) obj);
                    throw null;
                }
                Unit unitColorUtils = WatchlistDetailViewModel.ColorUtils(this.FlutterError, (ChartItem) obj);
                int i4 = IsEnabledMessage + 107;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return unitColorUtils;
            }
        };
        Single<ChartItem> singleDoOnSuccess = singleDoOnError.doOnSuccess(new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel$$ExternalSyntheticLambda18
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 111;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                WatchlistDetailViewModel._BOUNDARY(function13, obj);
                int i5 = FlutterError + 87;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 15 / 0;
                }
            }
        });
        final Function1 function14 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel$$ExternalSyntheticLambda19
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 59;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                WatchlistDetailViewModel watchlistDetailViewModel = this.ColorUtils;
                ChartItem chartItem = (ChartItem) obj;
                if (i4 == 0) {
                    return WatchlistDetailViewModel.ColorUtilsCompanion(watchlistDetailViewModel, chartItem);
                }
                WatchlistDetailViewModel.ColorUtilsCompanion(watchlistDetailViewModel, chartItem);
                throw null;
            }
        };
        Consumer<? super ChartItem> consumer = new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel$$ExternalSyntheticLambda20
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 103;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    Object[] objArr = {function14, obj};
                    WatchlistDetailViewModel.IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), 1870019418, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), objArr, -1870019409);
                    throw null;
                }
                Object[] objArr2 = {function14, obj};
                WatchlistDetailViewModel.IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), 1870019418, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), objArr2, -1870019409);
                int i4 = IsEnabledMessageCompanion + 59;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 79 / 0;
                }
            }
        };
        final Function1 function15 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel$$ExternalSyntheticLambda21
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 85;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = WatchlistDetailViewModel.ColorUtilsCompanion(this.ColorUtils, (Throwable) obj);
                if (i4 == 0) {
                    int i5 = 33 / 0;
                }
                return unitColorUtilsCompanion;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleDoOnSuccess.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel$$ExternalSyntheticLambda12
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 113;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Object[] objArr = {function15, obj};
                WatchlistDetailViewModel.IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), -2025582578, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), objArr, 2025582578);
                int i5 = IsEnabledMessage + 67;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        }));
        int i2 = AudioAttributesCompatParcelizer + 49;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void IEngagementSignalsCallback_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 43;
        AudioAttributesCompatParcelizer = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 94 / 0;
        }
    }

    private static final Unit ToggleMessage(WatchlistDetailViewModel watchlistDetailViewModel) {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 39;
        AudioAttributesCompatParcelizer = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(watchlistDetailViewModel, "");
        watchlistDetailViewModel.ITrustedWebActivityServiceDefault = false;
        watchlistDetailViewModel.ICustomTabsService.setValue(WatchListDetailState.DisabledScrub.INSTANCE);
        watchlistDetailViewModel.ICustomTabsService.setValue(WatchListDetailState.LoadingGraph.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = AudioAttributesImplApi21Parcelizer + 31;
        AudioAttributesCompatParcelizer = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 5 / 0;
        }
        return unit;
    }

    private static final void WakelockPlusApiCompanionExternalSyntheticLambda1(WatchlistDetailViewModel watchlistDetailViewModel) {
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 7;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(watchlistDetailViewModel, "");
        watchlistDetailViewModel.ITrustedWebActivityServiceDefault = true;
        watchlistDetailViewModel.ICustomTabsService.setValue(WatchListDetailState.EnabledScrub.INSTANCE);
        watchlistDetailViewModel.ICustomTabsService.setValue(WatchListDetailState.RemoveLoadingGraph.INSTANCE);
        int i4 = AudioAttributesImplApi21Parcelizer + 83;
        AudioAttributesCompatParcelizer = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 32 / 0;
        }
    }

    private static final void IPostMessageService(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 69;
        AudioAttributesCompatParcelizer = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = AudioAttributesImplApi21Parcelizer + 9;
        AudioAttributesCompatParcelizer = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        obj2.hashCode();
        throw null;
    }

    private static final Unit WakelockPlusApiCompanionExternalSyntheticLambda0(WatchlistDetailViewModel watchlistDetailViewModel) {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 53;
        AudioAttributesCompatParcelizer = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(watchlistDetailViewModel, "");
        watchlistDetailViewModel.IPostMessageServiceStubProxy.setValue(Boolean.TRUE);
        MutableLiveData<Boolean> mutableLiveData = watchlistDetailViewModel.IEngagementSignalsCallback_Parcel;
        Boolean bool = Boolean.FALSE;
        mutableLiveData.setValue(bool);
        watchlistDetailViewModel.IPostMessageService_Parcel.setValue(bool);
        watchlistDetailViewModel.ITrustedWebActivityCallback.setValue(watchlistDetailViewModel.WakelockPlusApiCompanioncodec2.getString(R.string.ToggleMessage));
        Unit unit = Unit.INSTANCE;
        int i4 = AudioAttributesImplApi21Parcelizer + 15;
        AudioAttributesCompatParcelizer = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void IEngagementSignalsCallbackStubProxy(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 29;
        AudioAttributesCompatParcelizer = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = AudioAttributesImplApi21Parcelizer + 39;
        AudioAttributesCompatParcelizer = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit IsEnabledMessage(WatchlistDetailViewModel watchlistDetailViewModel, ChartItem chartItem) {
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 77;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(watchlistDetailViewModel, "");
        if (!chartItem.getCandle().isEmpty()) {
            watchlistDetailViewModel.IPostMessageServiceStubProxy.setValue(Boolean.FALSE);
            watchlistDetailViewModel.IEngagementSignalsCallback_Parcel.setValue(Boolean.FALSE);
            watchlistDetailViewModel.IPostMessageService_Parcel.setValue(Boolean.TRUE);
            int i4 = AudioAttributesImplApi21Parcelizer + 123;
            AudioAttributesCompatParcelizer = i4 % 128;
            int i5 = i4 % 2;
        } else {
            watchlistDetailViewModel.IPostMessageServiceStubProxy.setValue(Boolean.TRUE);
            watchlistDetailViewModel.IEngagementSignalsCallback_Parcel.setValue(Boolean.TRUE);
            watchlistDetailViewModel.IPostMessageService_Parcel.setValue(Boolean.FALSE);
            watchlistDetailViewModel.ITrustedWebActivityCallback.setValue(watchlistDetailViewModel.WakelockPlusApiCompanioncodec2.getString(R.string.WakelockPlusApi));
        }
        return Unit.INSTANCE;
    }

    private static final void IPostMessageServiceStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 79;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = AudioAttributesImplApi21Parcelizer + 53;
        AudioAttributesCompatParcelizer = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 56 / 0;
        }
    }

    private static final Unit FlutterError(WatchlistDetailViewModel watchlistDetailViewModel, ChartItem chartItem) {
        MutableLiveData<Integer> mutableLiveData;
        int i;
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(watchlistDetailViewModel, "");
        watchlistDetailViewModel.ICustomTabsServiceStubProxy.setValue(chartItem.getCandle());
        watchlistDetailViewModel.ICustomTabsCallback_Parcel.setValue(chartItem.getVolume());
        watchlistDetailViewModel.IEngagementSignalsCallback.setValue(chartItem.getClose());
        watchlistDetailViewModel.ITrustedWebActivityService_Parcel = chartItem.getChart();
        watchlistDetailViewModel.IPostMessageServiceDefault.setValue(chartItem.getGuideListValues());
        watchlistDetailViewModel.ITrustedWebActivityCallbackDefault.setValue(chartItem.getMajorValue());
        if (chartItem.getCandle().size() <= 16) {
            int i3 = AudioAttributesCompatParcelizer + 83;
            AudioAttributesImplApi21Parcelizer = i3 % 128;
            if (i3 % 2 != 0) {
                mutableLiveData = watchlistDetailViewModel.IEngagementSignalsCallbackStub;
                i = 112;
            } else {
                mutableLiveData = watchlistDetailViewModel.IEngagementSignalsCallbackStub;
                i = 16;
            }
            mutableLiveData.setValue(i);
        } else {
            watchlistDetailViewModel.IEngagementSignalsCallbackStub.setValue(Integer.valueOf(chartItem.getCandle().size()));
        }
        watchlistDetailViewModel.ITrustedWebActivityService_Parcel();
        Unit unit = Unit.INSTANCE;
        int i4 = AudioAttributesImplApi21Parcelizer + 13;
        AudioAttributesCompatParcelizer = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void ITrustedWebActivityCallbackDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 33;
        AudioAttributesCompatParcelizer = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 84 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = AudioAttributesCompatParcelizer + 97;
        AudioAttributesImplApi21Parcelizer = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit ArtificialStackFrames(WatchlistDetailViewModel watchlistDetailViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 35;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(watchlistDetailViewModel, "");
        CrashReporter crashReporter = watchlistDetailViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0;
        Intrinsics.checkNotNull(th);
        crashReporter.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        int i4 = AudioAttributesCompatParcelizer + 47;
        AudioAttributesImplApi21Parcelizer = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static WatchlistDetail ColorUtilsCompanion(WatchlistDetail p0) {
        List<SimpleVO> optionGraphTime;
        int i = 2 % 2;
        WatchlistDetailGraphTime watchlistDetailGraphTime = p0.getWatchlistDetailGraphTime();
        if (watchlistDetailGraphTime != null && (optionGraphTime = watchlistDetailGraphTime.getOptionGraphTime()) != null) {
            Iterator<T> it = optionGraphTime.iterator();
            int i2 = AudioAttributesCompatParcelizer + 115;
            AudioAttributesImplApi21Parcelizer = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 5 % 2;
            }
            while (it.hasNext()) {
                Object value = ((SimpleVO) it.next()).getValue();
                Intrinsics.checkNotNull(value, "");
                FlutterError((SelectableTextVO) value);
                int i4 = AudioAttributesCompatParcelizer + 107;
                AudioAttributesImplApi21Parcelizer = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 2 / 2;
                }
            }
        }
        return p0;
    }

    @Override // br.com.xpinc.stock.dynamic.domain.SelectableTextControl
    public final void ColorUtilsCompanion(SelectableTextVO p0) {
        SimpleVO simpleVO;
        Object next;
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 123;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            String title = p0.getTitle();
            this.INotificationSideChannelStub = title;
            this.ToggleMessageCompanion.ColorUtilsCompanion(title);
            int i3 = 55 / 0;
            if (!this.ITrustedWebActivityServiceDefault) {
                return;
            }
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            String title2 = p0.getTitle();
            this.INotificationSideChannelStub = title2;
            this.ToggleMessageCompanion.ColorUtilsCompanion(title2);
            if (!this.ITrustedWebActivityServiceDefault) {
                return;
            }
        }
        ArrayList arrayList = new ArrayList();
        List<SimpleVO> value = this.ICustomTabsServiceDefault.getValue();
        OptionFilterVO optionFilterVO = null;
        if (value != null) {
            int i4 = AudioAttributesCompatParcelizer + 27;
            AudioAttributesImplApi21Parcelizer = i4 % 128;
            if (i4 % 2 != 0) {
                value.iterator();
                optionFilterVO.hashCode();
                throw null;
            }
            Iterator<T> it = value.iterator();
            while (it.hasNext()) {
                int i5 = AudioAttributesCompatParcelizer + 19;
                AudioAttributesImplApi21Parcelizer = i5 % 128;
                int i6 = i5 % 2;
                SimpleVO simpleVOColorUtilsCompanion = WatchListMapperKt.ColorUtilsCompanion((SimpleVO) it.next());
                Object value2 = simpleVOColorUtilsCompanion.getValue();
                Intrinsics.checkNotNull(value2, "");
                SelectableTextVO selectableTextVO = (SelectableTextVO) value2;
                selectableTextVO.setSelected(Boolean.valueOf(Intrinsics.areEqual(selectableTextVO.getTitle(), p0.getTitle())));
                FlutterError(selectableTextVO);
                arrayList.add(simpleVOColorUtilsCompanion);
            }
        }
        List<SimpleVO> list = (List) p0.getFilter();
        if (list != null) {
            Iterator<T> it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    int i7 = AudioAttributesCompatParcelizer + 93;
                    AudioAttributesImplApi21Parcelizer = i7 % 128;
                    int i8 = i7 % 2;
                    next = null;
                    break;
                }
                int i9 = AudioAttributesImplApi21Parcelizer + 29;
                AudioAttributesCompatParcelizer = i9 % 128;
                if (i9 % 2 != 0) {
                    next = it2.next();
                    if (Intrinsics.areEqual(p0.getValue(), ((SimpleVO) next).getValue())) {
                        break;
                    }
                } else {
                    next = it2.next();
                    int i10 = 41 / 0;
                    if (Intrinsics.areEqual(p0.getValue(), ((SimpleVO) next).getValue())) {
                        break;
                    }
                }
            }
            simpleVO = (SimpleVO) next;
        } else {
            simpleVO = null;
        }
        this.ICustomTabsService_Parcel.setValue(simpleVO != null ? simpleVO.getTitle() : null);
        this.ICustomTabsServiceDefault.setValue(arrayList);
        if (list != null) {
            List<SimpleVO> list2 = list;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (SimpleVO simpleVO2 : list2) {
                OptionFilterVO optionFilterVO2 = simpleVO2 instanceof OptionFilterVO ? (OptionFilterVO) simpleVO2 : null;
                if (optionFilterVO2 != null) {
                    int i11 = AudioAttributesCompatParcelizer + 1;
                    AudioAttributesImplApi21Parcelizer = i11 % 128;
                    if (i11 % 2 != 0) {
                        optionFilterVO2.setSelected(Boolean.FALSE);
                        throw null;
                    }
                    optionFilterVO2.setSelected(Boolean.FALSE);
                }
                arrayList2.add(Unit.INSTANCE);
            }
        }
        if (simpleVO instanceof OptionFilterVO) {
            int i12 = AudioAttributesCompatParcelizer + 67;
            AudioAttributesImplApi21Parcelizer = i12 % 128;
            if (i12 % 2 != 0) {
                throw null;
            }
            optionFilterVO = (OptionFilterVO) simpleVO;
        }
        if (optionFilterVO != null) {
            optionFilterVO.setSelected(Boolean.TRUE);
            int i13 = AudioAttributesImplApi21Parcelizer + 61;
            AudioAttributesCompatParcelizer = i13 % 128;
            int i14 = i13 % 2;
        }
        this.Messages_gKt.setValue(list);
        IsEnabledMessage(list);
        this.ITrustedWebActivityServiceStub = p0.getTitle();
        String value3 = p0.getValue();
        Intrinsics.checkNotNull(value3, "");
        String queryString = p0.getQueryString();
        String str = this.ITrustedWebActivityServiceStub;
        IsEnabledMessageCompanion(value3, queryString, str != null ? str : "");
    }

    private void IsEnabledMessage(List<? extends SimpleVO> p0) {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList();
        if (p0 != null) {
            int i2 = AudioAttributesImplApi21Parcelizer + 75;
            AudioAttributesCompatParcelizer = i2 % 128;
            int i3 = i2 % 2;
            int i4 = AudioAttributesImplApi21Parcelizer + 93;
            AudioAttributesCompatParcelizer = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 3 % 5;
            }
            for (SimpleVO simpleVO : p0) {
                OptionFilterVO optionFilterVO = simpleVO instanceof OptionFilterVO ? (OptionFilterVO) simpleVO : null;
                if (optionFilterVO != null) {
                    arrayList.add(GraphFilterUIModelKt.ColorUtilsCompanion(optionFilterVO));
                    int i6 = AudioAttributesCompatParcelizer + 77;
                    AudioAttributesImplApi21Parcelizer = i6 % 128;
                    int i7 = i6 % 2;
                }
            }
        }
        this.ITrustedWebActivityCallback_Parcel = arrayList;
    }

    public final List<BottomSheetOption> WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList();
        int i2 = AudioAttributesCompatParcelizer + 83;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        int i3 = i2 % 2;
        for (GraphFilterUIModel graphFilterUIModel : this.ITrustedWebActivityCallback_Parcel) {
            arrayList.add(new BottomSheetOption(graphFilterUIModel.getTitle(), null, graphFilterUIModel.getDescription(), graphFilterUIModel.getQuantity(), Intrinsics.areEqual(graphFilterUIModel.getTitle(), this.ICustomTabsService_Parcel.getValue()), null, null, 98, null));
        }
        int i4 = AudioAttributesCompatParcelizer + 91;
        AudioAttributesImplApi21Parcelizer = i4 % 128;
        int i5 = i4 % 2;
        return arrayList;
    }

    private static void FlutterError(SelectableTextVO p0) {
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 29;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (!Intrinsics.areEqual(p0.getSelected(), Boolean.TRUE)) {
            p0.setColorTextSelected(Integer.valueOf(R.attr.ColorUtilsCompanion));
            p0.setColorBackgroundSelected(Integer.valueOf(R.attr.IsEnabledMessageCompanion));
            return;
        }
        int i4 = AudioAttributesImplApi21Parcelizer + 73;
        AudioAttributesCompatParcelizer = i4 % 128;
        int i5 = i4 % 2;
        p0.setColorTextSelected(Integer.valueOf(R.attr.IsEnabledMessageCompanion));
        p0.setColorBackgroundSelected(Integer.valueOf(R.attr.ColorUtils));
    }

    public final void IsEnabledMessage(int p0) {
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer;
        int i3 = i2 + 21;
        AudioAttributesImplApi21Parcelizer = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        if (p0 >= 0) {
            int i4 = i2 + 11;
            AudioAttributesImplApi21Parcelizer = i4 % 128;
            if (i4 % 2 != 0) {
                this.ITrustedWebActivityService_Parcel.size();
                obj.hashCode();
                throw null;
            }
            if (p0 < this.ITrustedWebActivityService_Parcel.size()) {
                this.ICustomTabsServiceStub.setValue(Integer.valueOf(p0));
                int iColorUtilsCompanion = BuildConfig.ColorUtilsCompanion();
                IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), -1667488215, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), iColorUtilsCompanion, new Object[]{this}, 1667488228);
                this.IPostMessageService.setValue(this.ITrustedWebActivityService_Parcel.get(p0));
                int i5 = AudioAttributesImplApi21Parcelizer + 51;
                AudioAttributesCompatParcelizer = i5 % 128;
                int i6 = i5 % 2;
            }
        }
        int i7 = AudioAttributesCompatParcelizer + 1;
        AudioAttributesImplApi21Parcelizer = i7 % 128;
        if (i7 % 2 != 0) {
            throw null;
        }
    }

    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 49;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        int i3 = i2 % 2;
        this.ICustomTabsServiceStub.setValue(-1);
        Integer value = this.ICustomTabsCallback.getValue();
        if (value != null) {
            int i4 = AudioAttributesImplApi21Parcelizer + 13;
            AudioAttributesCompatParcelizer = i4 % 128;
            int i5 = i4 % 2;
            if (value.intValue() == 0) {
                return;
            }
        }
        this.ICustomTabsService.setValue(WatchListDetailState.EndFlipperAnimation.INSTANCE);
        this.ICustomTabsCallback.setValue(0);
        int i6 = AudioAttributesImplApi21Parcelizer + 63;
        AudioAttributesCompatParcelizer = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void FlutterError(int p0) {
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 61;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        int i3 = i2 % 2;
        this.IEngagementSignalsCallbackDefault.setValue(Integer.valueOf(p0));
        this.IPostMessageService.setValue(this.ITrustedWebActivityService_Parcel.get(p0));
        int iColorUtilsCompanion = BuildConfig.ColorUtilsCompanion();
        IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), -1667488215, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), iColorUtilsCompanion, new Object[]{this}, 1667488228);
        int i4 = AudioAttributesCompatParcelizer + 29;
        AudioAttributesImplApi21Parcelizer = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ArtificialStackFrames(java.lang.Object[] r5) {
        /*
            r0 = 0
            r5 = r5[r0]
            br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel r5 = (br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel) r5
            r0 = 2
            int r1 = r0 % r0
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r1 = r5.CoroutineDebuggingKt
            java.lang.Object r1 = r1.getValue()
            java.lang.Integer r1 = (java.lang.Integer) r1
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L4f
            int r1 = r1.intValue()
            if (r1 != 0) goto L4f
            int r1 = br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel.AudioAttributesCompatParcelizer
            int r1 = r1 + 69
            int r4 = r1 % 128
            br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel.AudioAttributesImplApi21Parcelizer = r4
            int r1 = r1 % r0
            if (r1 != 0) goto L46
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r1 = r5.ICustomTabsCallback
            java.lang.Object r1 = r1.getValue()
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 == 0) goto L35
            int r1 = r1.intValue()
            if (r1 == r2) goto L4f
        L35:
            androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchListDetailState> r0 = r5.ICustomTabsService
            br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchListDetailState$StartFlipperAnimation r1 = br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchListDetailState.StartFlipperAnimation.INSTANCE
            r0.setValue(r1)
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r5 = r5.ICustomTabsCallback
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r5.setValue(r0)
            return r3
        L46:
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r5 = r5.ICustomTabsCallback
            java.lang.Object r5 = r5.getValue()
            java.lang.Integer r5 = (java.lang.Integer) r5
            throw r3
        L4f:
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r1 = r5.CoroutineDebuggingKt
            java.lang.Object r1 = r1.getValue()
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 == 0) goto L91
            int r1 = r1.intValue()
            if (r1 != r2) goto L91
            int r1 = br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel.AudioAttributesCompatParcelizer
            int r1 = r1 + 23
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel.AudioAttributesImplApi21Parcelizer = r2
            int r1 = r1 % r0
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r1 = r5.ICustomTabsCallback
            java.lang.Object r1 = r1.getValue()
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 == 0) goto L81
            int r2 = br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel.AudioAttributesCompatParcelizer
            int r2 = r2 + 61
            int r4 = r2 % 128
            br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel.AudioAttributesImplApi21Parcelizer = r4
            int r2 = r2 % r0
            int r1 = r1.intValue()
            if (r1 == r0) goto L91
        L81:
            androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchListDetailState> r1 = r5.ICustomTabsService
            br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchListDetailState$StartFlipperAnimation r2 = br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchListDetailState.StartFlipperAnimation.INSTANCE
            r1.setValue(r2)
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r5 = r5.ICustomTabsCallback
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            r5.setValue(r1)
        L91:
            int r5 = br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel.AudioAttributesImplApi21Parcelizer
            int r5 = r5 + 111
            int r1 = r5 % 128
            br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel.AudioAttributesCompatParcelizer = r1
            int r5 = r5 % r0
            if (r5 == 0) goto L9d
            return r3
        L9d:
            r3.hashCode()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel.ArtificialStackFrames(java.lang.Object[]):java.lang.Object");
    }

    private static /* synthetic */ Object ICustomTabsCallback(Object[] objArr) {
        WatchlistDetailViewModel watchlistDetailViewModel = (WatchlistDetailViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 37;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        int i3 = i2 % 2;
        watchlistDetailViewModel.IEngagementSignalsCallbackDefault.setValue(-1);
        Integer value = watchlistDetailViewModel.ICustomTabsCallback.getValue();
        if (value == null || value.intValue() != 0) {
            watchlistDetailViewModel.ICustomTabsService.setValue(WatchListDetailState.EndFlipperAnimation.INSTANCE);
            watchlistDetailViewModel.ICustomTabsCallback.setValue(0);
        }
        int i4 = AudioAttributesCompatParcelizer + 83;
        AudioAttributesImplApi21Parcelizer = i4 % 128;
        Object obj = null;
        if (i4 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    public final void IPostMessageService_Parcel() {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 121;
        AudioAttributesCompatParcelizer = i2 % 128;
        if (i2 % 2 == 0) {
            this.WakelockPlusApi.setValue(LoadingSelectionViewModelState.Success.INSTANCE);
            this.ICustomTabsService.setValue(WatchListDetailState.ShowFilter.INSTANCE);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.WakelockPlusApi.setValue(LoadingSelectionViewModelState.Success.INSTANCE);
        this.ICustomTabsService.setValue(WatchListDetailState.ShowFilter.INSTANCE);
        int i3 = AudioAttributesImplApi21Parcelizer + 89;
        AudioAttributesCompatParcelizer = i3 % 128;
        int i4 = i3 % 2;
    }

    private static /* synthetic */ Object ICustomTabsCallbackStubProxy(Object[] objArr) {
        WatchlistDetailViewModel watchlistDetailViewModel = (WatchlistDetailViewModel) objArr[0];
        String str = (String) objArr[1];
        String str2 = (String) objArr[2];
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 75;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        Object obj = null;
        String str3 = "";
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            String str4 = watchlistDetailViewModel.ITrustedWebActivityServiceStub;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        String str5 = watchlistDetailViewModel.ITrustedWebActivityServiceStub;
        if (str5 == null) {
            int i3 = AudioAttributesImplApi21Parcelizer + 69;
            AudioAttributesCompatParcelizer = i3 % 128;
            int i4 = i3 % 2;
        } else {
            str3 = str5;
        }
        watchlistDetailViewModel.IsEnabledMessageCompanion(str, str2, str3);
        return null;
    }

    public final void ColorUtils(String p0) {
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 67;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ToggleMessageCompanion.IsEnabledMessageCompanion(p0);
        int i4 = AudioAttributesCompatParcelizer + 11;
        AudioAttributesImplApi21Parcelizer = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void IEngagementSignalsCallback_Parcel() {
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 105;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        if (i2 % 2 == 0) {
            this.ICustomTabsService.setValue(WatchListDetailState.ShowChartFilter.INSTANCE);
        } else {
            this.ICustomTabsService.setValue(WatchListDetailState.ShowChartFilter.INSTANCE);
            throw null;
        }
    }

    public final void IPostMessageServiceStub() {
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 15;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        int i3 = i2 % 2;
        this.ToggleMessageCompanion.ColorUtils(AnalyticsGraphType.IsEnabledMessageCompanion);
        this.CoroutineDebuggingKt.setValue(1);
        this._BOUNDARY.setValue(ResourceExtensionsKt.ColorUtils(this.WakelockPlusApiCompanioncodec2, R.drawable.FlutterError));
        this.ICustomTabsCallbackStubProxy.setValue(Boolean.TRUE);
        ITrustedWebActivityService_Parcel();
        int i4 = AudioAttributesCompatParcelizer + 21;
        AudioAttributesImplApi21Parcelizer = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void IPostMessageServiceDefault() {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 31;
        AudioAttributesCompatParcelizer = i2 % 128;
        int i3 = i2 % 2;
        this.ToggleMessageCompanion.ColorUtils(AnalyticsGraphType.ColorUtilsCompanion);
        this.CoroutineDebuggingKt.setValue(0);
        this._BOUNDARY.setValue(ResourceExtensionsKt.ColorUtils(this.WakelockPlusApiCompanioncodec2, R.drawable.WakelockPlusApi));
        this.ICustomTabsCallbackStubProxy.setValue(Boolean.TRUE);
        ITrustedWebActivityService_Parcel();
        int i4 = AudioAttributesImplApi21Parcelizer + 47;
        AudioAttributesCompatParcelizer = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003a A[PHI: r2
      0x003a: PHI (r2v7 br.com.xpinc.stock.analysis.watchlistdetail.data.model.InsightCustom) = 
      (r2v6 br.com.xpinc.stock.analysis.watchlistdetail.data.model.InsightCustom)
      (r2v8 br.com.xpinc.stock.analysis.watchlistdetail.data.model.InsightCustom)
     binds: [B:12:0x0038, B:9:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IPostMessageServiceStubProxy() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel.AudioAttributesImplApi21Parcelizer
            int r1 = r1 + 35
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel.AudioAttributesCompatParcelizer = r2
            int r1 = r1 % r0
            androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchListDetailState> r1 = r5.ICustomTabsService
            androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.analysis.watchlistdetail.domain.model.WatchlistDetail> r2 = r5._CREATION
            java.lang.Object r2 = r2.getValue()
            br.com.xpinc.stock.analysis.watchlistdetail.domain.model.WatchlistDetail r2 = (br.com.xpinc.stock.analysis.watchlistdetail.domain.model.WatchlistDetail) r2
            if (r2 == 0) goto L48
            br.com.xpinc.stock.analysis.watchlistdetail.data.model.InsightContent r2 = r2.getInsight()
            if (r2 == 0) goto L48
            int r3 = br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel.AudioAttributesImplApi21Parcelizer
            int r3 = r3 + 125
            int r4 = r3 % 128
            br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel.AudioAttributesCompatParcelizer = r4
            int r3 = r3 % r0
            if (r3 != 0) goto L34
            br.com.xpinc.stock.analysis.watchlistdetail.data.model.InsightCustom r2 = r2.getCustomData()
            r3 = 80
            int r3 = r3 / 0
            if (r2 == 0) goto L48
            goto L3a
        L34:
            br.com.xpinc.stock.analysis.watchlistdetail.data.model.InsightCustom r2 = r2.getCustomData()
            if (r2 == 0) goto L48
        L3a:
            int r3 = br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel.AudioAttributesImplApi21Parcelizer
            int r3 = r3 + 77
            int r4 = r3 % 128
            br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel.AudioAttributesCompatParcelizer = r4
            int r3 = r3 % r0
            java.lang.String r0 = r2.getRecommendation()
            goto L49
        L48:
            r0 = 0
        L49:
            br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchListDetailState$OpenStockTrading r2 = new br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchListDetailState$OpenStockTrading
            r2.<init>(r0)
            r1.setValue(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel.IPostMessageServiceStubProxy():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessage(java.lang.String r20) {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel.IsEnabledMessage(java.lang.String):void");
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel, androidx.view.ViewModel
    public final void onCleared() {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 13;
        AudioAttributesCompatParcelizer = i2 % 128;
        int i3 = i2 % 2;
        getCompositeDisposable().ColorUtilsCompanion();
        super.onCleared();
        int i4 = AudioAttributesImplApi21Parcelizer + 83;
        AudioAttributesCompatParcelizer = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void ColorUtils(float p0) {
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer;
        int i3 = i2 + 55;
        AudioAttributesImplApi21Parcelizer = i3 % 128;
        int i4 = i3 % 2;
        double d = p0;
        if (d > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            int i5 = i2 + 69;
            AudioAttributesImplApi21Parcelizer = i5 % 128;
            int i6 = i5 % 2;
            if (d < 0.97d) {
                int i7 = i2 + 63;
                AudioAttributesImplApi21Parcelizer = i7 % 128;
                int i8 = i7 % 2;
                this.IsEnabledMessageCompanion.ColorUtilsCompanion();
                int i9 = AudioAttributesCompatParcelizer + 103;
                AudioAttributesImplApi21Parcelizer = i9 % 128;
                int i10 = i9 % 2;
                return;
            }
        }
        this.IsEnabledMessageCompanion.ToggleMessageCompanion();
    }

    public final void ITrustedWebActivityCallbackDefault() {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 65;
        AudioAttributesCompatParcelizer = i2 % 128;
        int i3 = i2 % 2;
        this.ICustomTabsCallbackStub.setValue(Boolean.FALSE);
        int i4 = AudioAttributesCompatParcelizer + 21;
        AudioAttributesImplApi21Parcelizer = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void ColorUtils(int p0) {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 25;
        AudioAttributesCompatParcelizer = i2 % 128;
        int i3 = i2 % 2;
        this.read = Integer.valueOf(p0);
        int i4 = AudioAttributesImplApi21Parcelizer + 63;
        AudioAttributesCompatParcelizer = i4 % 128;
        int i5 = i4 % 2;
    }

    private String RemoteActionCompatParcelizer() {
        int i = 2 % 2;
        if (this.RemoteActionCompatParcelizer) {
            return "Detalhes Produto";
        }
        Integer num = this.read;
        if (num != null && num.intValue() == 0) {
            int i2 = AudioAttributesCompatParcelizer + 53;
            AudioAttributesImplApi21Parcelizer = i2 % 128;
            int i3 = i2 % 2;
            return "Analises XP";
        }
        if (num != null) {
            int i4 = AudioAttributesImplApi21Parcelizer + 63;
            AudioAttributesCompatParcelizer = i4 % 128;
            if (i4 % 2 != 0 ? num.intValue() == 1 : num.intValue() == 1) {
                int i5 = AudioAttributesCompatParcelizer + 71;
                AudioAttributesImplApi21Parcelizer = i5 % 128;
                int i6 = i5 % 2;
                return "Caracteristicas";
            }
        }
        if (num == null || num.intValue() != 2) {
            return (num == null || num.intValue() != 3) ? "Detalhes Produto" : "Noticias";
        }
        int i7 = AudioAttributesCompatParcelizer + 51;
        AudioAttributesImplApi21Parcelizer = i7 % 128;
        if (i7 % 2 == 0) {
            return "Livro de Ofertas";
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IEngagementSignalsCallback(Object[] objArr) {
        WatchlistDetailViewModel watchlistDetailViewModel = (WatchlistDetailViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 43;
        AudioAttributesCompatParcelizer = i2 % 128;
        if (i2 % 2 == 0) {
            watchlistDetailViewModel.ToggleMessageCompanion.FlutterError(watchlistDetailViewModel.ColorUtilsCompanion);
            int i3 = 69 / 0;
        } else {
            watchlistDetailViewModel.ToggleMessageCompanion.FlutterError(watchlistDetailViewModel.ColorUtilsCompanion);
        }
        int i4 = AudioAttributesCompatParcelizer + 31;
        AudioAttributesImplApi21Parcelizer = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private final void ITrustedWebActivityService_Parcel() {
        int i = 2 % 2;
        String str = this.INotificationSideChannelStub;
        String value = this.ICustomTabsService_Parcel.getValue();
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(Global.COLON);
        sb.append((Object) value);
        String string = sb.toString();
        IWatchlistDetailAnalytics iWatchlistDetailAnalytics = this.ToggleMessageCompanion;
        String str2 = this.ColorUtilsCompanion;
        Integer value2 = this.CoroutineDebuggingKt.getValue();
        Integer numValueOf = null;
        if (value2 != null) {
            int i2 = AudioAttributesImplApi21Parcelizer + 15;
            AudioAttributesCompatParcelizer = i2 % 128;
            if (i2 % 2 == 0) {
                Integer.valueOf(value2.intValue());
                throw null;
            }
            numValueOf = Integer.valueOf(value2.intValue());
        } else {
            int i3 = AudioAttributesCompatParcelizer + 87;
            AudioAttributesImplApi21Parcelizer = i3 % 128;
            int i4 = i3 % 2;
        }
        iWatchlistDetailAnalytics.IsEnabledMessageCompanion(str2, ColorUtilsCompanion(numValueOf), string);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001f, code lost:
    
        if (r4.intValue() == 0) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0021, code lost:
    
        r4 = r3.WakelockPlusApiCompanioncodec2.getString(br.com.xpinc.stock.analysis.watchlistdetail.R.string.IsEnabledMessage);
        kotlin.jvm.internal.Intrinsics.checkNotNull(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:?, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0018, code lost:
    
        if (r4.intValue() == 0) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.String ColorUtilsCompanion(java.lang.Integer r4) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            if (r4 == 0) goto L2d
            int r1 = br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel.AudioAttributesCompatParcelizer
            int r1 = r1 + 107
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel.AudioAttributesImplApi21Parcelizer = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L1b
            int r4 = r4.intValue()
            r1 = 27
            int r1 = r1 / 0
            if (r4 != 0) goto L2d
            goto L21
        L1b:
            int r4 = r4.intValue()
            if (r4 != 0) goto L2d
        L21:
            android.content.res.Resources r4 = r3.WakelockPlusApiCompanioncodec2
            int r0 = br.com.xpinc.stock.analysis.watchlistdetail.R.string.IsEnabledMessage
            java.lang.String r4 = r4.getString(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            goto L41
        L2d:
            android.content.res.Resources r4 = r3.WakelockPlusApiCompanioncodec2
            int r1 = br.com.xpinc.stock.analysis.watchlistdetail.R.string.WakelockPlusApiCompanionExternalSyntheticLambda0
            java.lang.String r4 = r4.getString(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            int r1 = br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel.AudioAttributesImplApi21Parcelizer
            int r1 = r1 + 107
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel.AudioAttributesCompatParcelizer = r2
            int r1 = r1 % r0
        L41:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel.ColorUtilsCompanion(java.lang.Integer):java.lang.String");
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchlistDetailViewModel$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object IPostMessageService(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 87;
        AudioAttributesCompatParcelizer = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            int iColorUtilsCompanion = BuildConfig.ColorUtilsCompanion();
            IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), -643746209, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), iColorUtilsCompanion, new Object[]{function1, obj}, 643746217);
            return null;
        }
        int iColorUtilsCompanion2 = BuildConfig.ColorUtilsCompanion();
        IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), -643746209, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), iColorUtilsCompanion2, new Object[]{function1, obj}, 643746217);
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IEngagementSignalsCallback_Parcel(Object[] objArr) {
        WatchlistDetailViewModel watchlistDetailViewModel = (WatchlistDetailViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 93;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<String> mutableLiveData = watchlistDetailViewModel.ITrustedWebActivityCallback;
        if (i3 == 0) {
            return mutableLiveData;
        }
        throw null;
    }

    private static /* synthetic */ Object IEngagementSignalsCallbackStub(Object[] objArr) {
        WatchlistDetailViewModel watchlistDetailViewModel = (WatchlistDetailViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer;
        int i3 = i2 + 65;
        AudioAttributesImplApi21Parcelizer = i3 % 128;
        int i4 = i3 % 2;
        MutableLiveData<Integer> mutableLiveData = watchlistDetailViewModel.IEngagementSignalsCallbackDefault;
        int i5 = i2 + 29;
        AudioAttributesImplApi21Parcelizer = i5 % 128;
        if (i5 % 2 == 0) {
            return mutableLiveData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ICustomTabsServiceStub(Object[] objArr) {
        WatchlistDetailViewModel watchlistDetailViewModel = (WatchlistDetailViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer;
        int i3 = i2 + 5;
        AudioAttributesImplApi21Parcelizer = i3 % 128;
        int i4 = i3 % 2;
        MutableLiveData<Boolean> mutableLiveData = watchlistDetailViewModel.ITrustedWebActivityService;
        if (i4 != 0) {
            throw null;
        }
        int i5 = i2 + 13;
        AudioAttributesImplApi21Parcelizer = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    private static /* synthetic */ Object ICustomTabsServiceStubProxy(Object[] objArr) {
        WatchlistDetailViewModel watchlistDetailViewModel = (WatchlistDetailViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 19;
        int i3 = i2 % 128;
        AudioAttributesCompatParcelizer = i3;
        int i4 = i2 % 2;
        Object obj = null;
        MutableLiveData<ChartDescription> mutableLiveData = watchlistDetailViewModel.IPostMessageService;
        if (i4 == 0) {
            obj.hashCode();
            throw null;
        }
        int i5 = i3 + 17;
        AudioAttributesImplApi21Parcelizer = i5 % 128;
        if (i5 % 2 == 0) {
            return mutableLiveData;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ICustomTabsServiceDefault(Object[] objArr) {
        WatchlistDetailViewModel watchlistDetailViewModel = (WatchlistDetailViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 29;
        int i3 = i2 % 128;
        AudioAttributesImplApi21Parcelizer = i3;
        int i4 = i2 % 2;
        MutableLiveData<float[]> mutableLiveData = watchlistDetailViewModel.IEngagementSignalsCallback;
        if (i4 != 0) {
            throw null;
        }
        int i5 = i3 + 49;
        AudioAttributesCompatParcelizer = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    private static /* synthetic */ Object ICustomTabsService(Object[] objArr) {
        WatchlistDetailViewModel watchlistDetailViewModel = (WatchlistDetailViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 25;
        AudioAttributesCompatParcelizer = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCodec(watchlistDetailViewModel);
        int i4 = AudioAttributesCompatParcelizer + 3;
        AudioAttributesImplApi21Parcelizer = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static /* synthetic */ Object ICustomTabsCallbackStub(Object[] objArr) {
        WatchlistDetailViewModel watchlistDetailViewModel = (WatchlistDetailViewModel) objArr[0];
        Boolean bool = (Boolean) objArr[1];
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 63;
        AudioAttributesCompatParcelizer = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtilsCompanion = BuildConfig.ColorUtilsCompanion();
        Unit unit = (Unit) IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), -184616113, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), iColorUtilsCompanion, new Object[]{watchlistDetailViewModel, bool}, 184616123);
        int i4 = AudioAttributesCompatParcelizer + 51;
        AudioAttributesImplApi21Parcelizer = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object CoroutineDebuggingKt(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 45;
        AudioAttributesCompatParcelizer = i2 % 128;
        int i3 = i2 % 2;
        IEngagementSignalsCallback_Parcel(function1, obj);
        if (i3 != 0) {
            return null;
        }
        int i4 = 65 / 0;
        return null;
    }

    private static /* synthetic */ Object WakelockPlusApiCodec(Object[] objArr) {
        WatchlistDetailViewModel watchlistDetailViewModel = (WatchlistDetailViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 109;
        int i3 = i2 % 128;
        AudioAttributesImplApi21Parcelizer = i3;
        int i4 = i2 % 2;
        MutableLiveData<Boolean> mutableLiveData = watchlistDetailViewModel.IEngagementSignalsCallback_Parcel;
        int i5 = i3 + 11;
        AudioAttributesCompatParcelizer = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanioncodec2(Object[] objArr) {
        WatchlistDetailViewModel watchlistDetailViewModel = (WatchlistDetailViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 57;
        AudioAttributesCompatParcelizer = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanionExternalSyntheticLambda1(watchlistDetailViewModel);
        if (i3 == 0) {
            throw null;
        }
        int i4 = AudioAttributesCompatParcelizer + 63;
        AudioAttributesImplApi21Parcelizer = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 41;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        int i3 = i2 % 2;
        IPostMessageServiceStub(function1, obj);
        if (i3 == 0) {
            return null;
        }
        throw null;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 63;
        AudioAttributesCompatParcelizer = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtilsCompanion = BuildConfig.ColorUtilsCompanion();
        IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), -647694701, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), iColorUtilsCompanion, new Object[]{function1, obj}, 647694726);
        int i4 = AudioAttributesCompatParcelizer + 47;
        AudioAttributesImplApi21Parcelizer = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 19 / 0;
        }
        return null;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 51;
        AudioAttributesCompatParcelizer = i2 % 128;
        int i3 = i2 % 2;
        INotificationSideChannelDefault(function1, obj);
        if (i3 == 0) {
            int i4 = 35 / 0;
        }
        int i5 = AudioAttributesImplApi21Parcelizer + 91;
        AudioAttributesCompatParcelizer = i5 % 128;
        Object obj2 = null;
        if (i5 % 2 != 0) {
            return null;
        }
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        WatchlistDetailViewModel watchlistDetailViewModel = (WatchlistDetailViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 25;
        AudioAttributesCompatParcelizer = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<Integer> mutableLiveData = watchlistDetailViewModel.CoroutineDebuggingKt;
        if (i3 == 0) {
            int i4 = 65 / 0;
        }
        return mutableLiveData;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        WatchlistDetailViewModel watchlistDetailViewModel = (WatchlistDetailViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 41;
        int i3 = i2 % 128;
        AudioAttributesImplApi21Parcelizer = i3;
        int i4 = i2 % 2;
        MutableLiveData<Boolean> mutableLiveData = watchlistDetailViewModel.IEngagementSignalsCallbackStubProxy;
        int i5 = i3 + 61;
        AudioAttributesCompatParcelizer = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 93;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        int i3 = i2 % 2;
        ITrustedWebActivityCallbackDefault(function1, obj);
        int i4 = AudioAttributesCompatParcelizer + 75;
        AudioAttributesImplApi21Parcelizer = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    public final void ITrustedWebActivityService() {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer;
        int i3 = i2 + 77;
        AudioAttributesCompatParcelizer = i3 % 128;
        int i4 = i3 % 2;
        this.RemoteActionCompatParcelizer = false;
        int i5 = i2 + 79;
        AudioAttributesCompatParcelizer = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final void ITrustedWebActivityCallbackStub() {
        int iColorUtilsCompanion = BuildConfig.ColorUtilsCompanion();
        IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), -1024961771, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), iColorUtilsCompanion, new Object[]{this}, 1024961800);
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onStop() {
        int iColorUtilsCompanion = BuildConfig.ColorUtilsCompanion();
        IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), 399250599, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), iColorUtilsCompanion, new Object[]{this}, -399250597);
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onStart() {
        int iColorUtilsCompanion = BuildConfig.ColorUtilsCompanion();
        IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), 1729902595, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), iColorUtilsCompanion, new Object[]{this}, -1729902577);
    }

    public final void ColorUtilsCompanion(String p0, String p1) {
        int iColorUtilsCompanion = BuildConfig.ColorUtilsCompanion();
        IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), -1950165116, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), iColorUtilsCompanion, new Object[]{this, p0, p1}, 1950165139);
    }

    public final MutableLiveData<Boolean> IEngagementSignalsCallbackStubProxy() {
        Object[] objArr = {this};
        return (MutableLiveData) IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), -1929540116, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), objArr, 1929540146);
    }

    public final MutableLiveData<Boolean> IPostMessageService() {
        Object[] objArr = {this};
        return (MutableLiveData) IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), -973934537, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), objArr, 973934551);
    }

    public final MutableLiveData<WatchlistDetail> IEngagementSignalsCallback() {
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 113;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<WatchlistDetail> mutableLiveData = this._CREATION;
        if (i3 != 0) {
            int i4 = 85 / 0;
        }
        return mutableLiveData;
    }

    public final MutableLiveData<List<SimpleVO>> ICustomTabsServiceStub() {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer;
        int i3 = i2 + 61;
        AudioAttributesCompatParcelizer = i3 % 128;
        int i4 = i3 % 2;
        MutableLiveData<List<SimpleVO>> mutableLiveData = this.ICustomTabsServiceDefault;
        int i5 = i2 + 37;
        AudioAttributesCompatParcelizer = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<Integer> ICustomTabsServiceStubProxy() {
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer;
        int i3 = i2 + 107;
        AudioAttributesImplApi21Parcelizer = i3 % 128;
        int i4 = i3 % 2;
        MutableLiveData<Integer> mutableLiveData = this.ICustomTabsCallback;
        int i5 = i2 + 77;
        AudioAttributesImplApi21Parcelizer = i5 % 128;
        if (i5 % 2 == 0) {
            return mutableLiveData;
        }
        throw null;
    }

    public final MutableLiveData<Integer> ICustomTabsService_Parcel() {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 9;
        int i3 = i2 % 128;
        AudioAttributesCompatParcelizer = i3;
        int i4 = i2 % 2;
        MutableLiveData<Integer> mutableLiveData = this.ICustomTabsCallbackDefault;
        int i5 = i3 + 11;
        AudioAttributesImplApi21Parcelizer = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<WatchListDetailState> IEngagementSignalsCallbackDefault() {
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer;
        int i3 = i2 + 35;
        AudioAttributesImplApi21Parcelizer = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        MutableLiveData<WatchListDetailState> mutableLiveData = this.ICustomTabsService;
        int i4 = i2 + 95;
        AudioAttributesImplApi21Parcelizer = i4 % 128;
        if (i4 % 2 == 0) {
            return mutableLiveData;
        }
        throw null;
    }

    public final MutableLiveData<Boolean> ICustomTabsServiceDefault() {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 59;
        int i3 = i2 % 128;
        AudioAttributesCompatParcelizer = i3;
        int i4 = i2 % 2;
        MutableLiveData<Boolean> mutableLiveData = this.ICustomTabsCallbackStubProxy;
        int i5 = i3 + 73;
        AudioAttributesImplApi21Parcelizer = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<Unit> ICustomTabsService() {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer;
        int i3 = i2 + 89;
        AudioAttributesCompatParcelizer = i3 % 128;
        int i4 = i3 % 2;
        MutableLiveData<Unit> mutableLiveData = this.ITrustedWebActivityCallbackStub;
        int i5 = i2 + 83;
        AudioAttributesCompatParcelizer = i5 % 128;
        if (i5 % 2 != 0) {
            return mutableLiveData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final SingleLiveEvent<String> ICustomTabsCallbackStubProxy() {
        SingleLiveEvent<String> singleLiveEvent;
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer;
        int i3 = i2 + 107;
        AudioAttributesImplApi21Parcelizer = i3 % 128;
        if (i3 % 2 != 0) {
            singleLiveEvent = this.ITrustedWebActivityCallbackStubProxy;
            int i4 = 21 / 0;
        } else {
            singleLiveEvent = this.ITrustedWebActivityCallbackStubProxy;
        }
        int i5 = i2 + 3;
        AudioAttributesImplApi21Parcelizer = i5 % 128;
        if (i5 % 2 == 0) {
            return singleLiveEvent;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final MutableLiveData<Integer> ICustomTabsCallbackStub() {
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer;
        int i3 = i2 + 47;
        AudioAttributesImplApi21Parcelizer = i3 % 128;
        int i4 = i3 % 2;
        MutableLiveData<Integer> mutableLiveData = this.IEngagementSignalsCallbackStub;
        int i5 = i2 + 57;
        AudioAttributesImplApi21Parcelizer = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 92 / 0;
        }
        return mutableLiveData;
    }

    public final MutableLiveData<Boolean> ICustomTabsCallback_Parcel() {
        Object[] objArr = {this};
        return (MutableLiveData) IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), -1212527664, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), objArr, 1212527665);
    }

    public final MutableLiveData<float[]> ICustomTabsCallbackDefault() {
        Object[] objArr = {this};
        return (MutableLiveData) IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), 810876589, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), objArr, -810876565);
    }

    public final MutableLiveData<Boolean> CoroutineDebuggingKt() {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer;
        int i3 = i2 + 51;
        AudioAttributesCompatParcelizer = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        MutableLiveData<Boolean> mutableLiveData = this.ICustomTabsCallbackStub;
        int i4 = i2 + 109;
        AudioAttributesCompatParcelizer = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<Integer> _CREATION() {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 85;
        int i3 = i2 % 128;
        AudioAttributesCompatParcelizer = i3;
        int i4 = i2 % 2;
        MutableLiveData<Integer> mutableLiveData = this.IPostMessageServiceStub;
        int i5 = i3 + 7;
        AudioAttributesImplApi21Parcelizer = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<List<String>> _BOUNDARY() {
        Object[] objArr = {this};
        return (MutableLiveData) IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), 962603521, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), objArr, -962603514);
    }

    public final MutableLiveData<String> ICustomTabsCallback() {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer;
        int i3 = i2 + 95;
        AudioAttributesCompatParcelizer = i3 % 128;
        int i4 = i3 % 2;
        MutableLiveData<String> mutableLiveData = this.ITrustedWebActivityCallbackDefault;
        int i5 = i2 + 37;
        AudioAttributesCompatParcelizer = i5 % 128;
        if (i5 % 2 != 0) {
            return mutableLiveData;
        }
        throw null;
    }

    public final MutableLiveData<Integer> WakelockPlusApiCompanionExternalSyntheticLambda0() {
        Object[] objArr = {this};
        return (MutableLiveData) IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), 1218767536, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), objArr, -1218767505);
    }

    public final MutableLiveData<String> WakelockPlusApiCodec() {
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer;
        int i3 = i2 + 81;
        AudioAttributesImplApi21Parcelizer = i3 % 128;
        int i4 = i3 % 2;
        MutableLiveData<String> mutableLiveData = this.ICustomTabsService_Parcel;
        int i5 = i2 + 79;
        AudioAttributesImplApi21Parcelizer = i5 % 128;
        if (i5 % 2 == 0) {
            return mutableLiveData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Dynamic ArtificialStackFrames() {
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 107;
        int i3 = i2 % 128;
        AudioAttributesImplApi21Parcelizer = i3;
        int i4 = i2 % 2;
        Dynamic dynamic = this.WakelockPlusApiCodec;
        int i5 = i3 + 25;
        AudioAttributesCompatParcelizer = i5 % 128;
        int i6 = i5 % 2;
        return dynamic;
    }

    public final MutableLiveData<Integer> WakelockPlusApiCompanioncodec2() {
        Object[] objArr = {this};
        return (MutableLiveData) IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), -2090635876, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), objArr, 2090635879);
    }

    public final MutableLiveData<String> ToggleMessage() {
        Object[] objArr = {this};
        return (MutableLiveData) IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), 960995731, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), objArr, -960995699);
    }

    public final MutableLiveData<Drawable> Messages_gKt() {
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 39;
        int i3 = i2 % 128;
        AudioAttributesImplApi21Parcelizer = i3;
        int i4 = i2 % 2;
        MutableLiveData<Drawable> mutableLiveData = this._BOUNDARY;
        int i5 = i3 + 69;
        AudioAttributesCompatParcelizer = i5 % 128;
        if (i5 % 2 != 0) {
            return mutableLiveData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final MutableLiveData<Boolean> ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 65;
        int i3 = i2 % 128;
        AudioAttributesCompatParcelizer = i3;
        int i4 = i2 % 2;
        MutableLiveData<Boolean> mutableLiveData = this.IPostMessageServiceStubProxy;
        int i5 = i3 + 45;
        AudioAttributesImplApi21Parcelizer = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 23 / 0;
        }
        return mutableLiveData;
    }

    public final MutableLiveData<Boolean> WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 69;
        AudioAttributesCompatParcelizer = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IPostMessageService_Parcel;
        }
        throw null;
    }

    public final MutableLiveData<ChartDescription> WakelockPlusApiCompanion() {
        Object[] objArr = {this};
        return (MutableLiveData) IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), 1042450194, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), objArr, -1042450167);
    }

    public final MutableLiveData<List<Candle>> IsEnabledMessage() {
        MutableLiveData<List<Candle>> mutableLiveData;
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 67;
        int i3 = i2 % 128;
        AudioAttributesImplApi21Parcelizer = i3;
        if (i2 % 2 != 0) {
            mutableLiveData = this.ICustomTabsServiceStubProxy;
            int i4 = 73 / 0;
        } else {
            mutableLiveData = this.ICustomTabsServiceStubProxy;
        }
        int i5 = i3 + 17;
        AudioAttributesCompatParcelizer = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<float[]> FlutterError() {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 43;
        AudioAttributesCompatParcelizer = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<float[]> mutableLiveData = this.ICustomTabsCallback_Parcel;
        if (i3 == 0) {
            int i4 = 87 / 0;
        }
        return mutableLiveData;
    }

    public final MutableLiveData<Integer> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer;
        int i3 = i2 + 97;
        AudioAttributesCompatParcelizer = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        MutableLiveData<Integer> mutableLiveData = this.ICustomTabsServiceStub;
        int i4 = i2 + 71;
        AudioAttributesCompatParcelizer = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveData;
    }

    public final void ColorUtilsCompanion() {
        int iColorUtilsCompanion = BuildConfig.ColorUtilsCompanion();
        IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), 1895289712, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), iColorUtilsCompanion, new Object[]{this}, -1895289696);
    }

    private final void INotificationSideChannelStubProxy() {
        int iColorUtilsCompanion = BuildConfig.ColorUtilsCompanion();
        IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), -1667488215, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), iColorUtilsCompanion, new Object[]{this}, 1667488228);
    }

    private final void INotificationSideChannelDefault() {
        int iColorUtilsCompanion = BuildConfig.ColorUtilsCompanion();
        IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), 863117433, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), iColorUtilsCompanion, new Object[]{this}, -863117413);
    }

    private static final void ITrustedWebActivityCallback_Parcel(Function1 function1, Object obj) {
        int iColorUtilsCompanion = BuildConfig.ColorUtilsCompanion();
        IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), -643746209, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), iColorUtilsCompanion, new Object[]{function1, obj}, 643746217);
    }

    private static final void ITrustedWebActivityService(Function1 function1, Object obj) {
        int iColorUtilsCompanion = BuildConfig.ColorUtilsCompanion();
        IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), -703393814, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), iColorUtilsCompanion, new Object[]{function1, obj}, 703393840);
    }

    private static final Unit WakelockPlusApiCompanioncodec2(WatchlistDetailViewModel watchlistDetailViewModel) {
        Object[] objArr = {watchlistDetailViewModel};
        return (Unit) IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), 1434987375, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), objArr, -1434987363);
    }

    private static final void IPostMessageServiceStubProxy(Function1 function1, Object obj) {
        int iColorUtilsCompanion = BuildConfig.ColorUtilsCompanion();
        IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), 2066861858, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), iColorUtilsCompanion, new Object[]{function1, obj}, -2066861843);
    }

    private static final Unit FlutterError(WatchlistDetailViewModel watchlistDetailViewModel, Boolean bool) {
        Object[] objArr = {watchlistDetailViewModel, bool};
        return (Unit) IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), -184616113, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), objArr, 184616123);
    }

    private static final Unit WakelockPlusApiCompanionExternalSyntheticLambda0(WatchlistDetailViewModel watchlistDetailViewModel, Throwable th) {
        Object[] objArr = {watchlistDetailViewModel, th};
        return (Unit) IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), -514936362, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), objArr, 514936366);
    }

    private static final void IEngagementSignalsCallbackDefault(Function1 function1, Object obj) {
        int iColorUtilsCompanion = BuildConfig.ColorUtilsCompanion();
        IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), -647694701, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), iColorUtilsCompanion, new Object[]{function1, obj}, 647694726);
    }

    private static final Unit IsEnabledMessageCompanion(WatchlistDetailViewModel watchlistDetailViewModel, WatchlistDetail watchlistDetail) {
        Object[] objArr = {watchlistDetailViewModel, watchlistDetail};
        return (Unit) IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), 721459904, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), objArr, -721459885);
    }

    private static final Unit WakelockPlusApiCodec(WatchlistDetailViewModel watchlistDetailViewModel, Throwable th) {
        Object[] objArr = {watchlistDetailViewModel, th};
        return (Unit) IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), -1640239608, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), objArr, 1640239636);
    }

    static {
        int i = IconCompatParcelizer + 117;
        write = i % 128;
        if (i % 2 == 0) {
            int i2 = 7 / 0;
        }
    }

    public static /* synthetic */ Unit ColorUtils(WatchlistDetailViewModel watchlistDetailViewModel, WatchlistDetail watchlistDetail) {
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 105;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(watchlistDetailViewModel, watchlistDetail);
        int i4 = AudioAttributesImplApi21Parcelizer + 5;
        AudioAttributesCompatParcelizer = i4 % 128;
        if (i4 % 2 != 0) {
            return unitColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit Messages_gKt(WatchlistDetailViewModel watchlistDetailViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 23;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        int i3 = i2 % 2;
        Unit unitICustomTabsCallbackDefault = ICustomTabsCallbackDefault(watchlistDetailViewModel, th);
        if (i3 != 0) {
            int i4 = 18 / 0;
        }
        return unitICustomTabsCallbackDefault;
    }

    public static /* synthetic */ void WakelockPlusApiCompanion(WatchlistDetailViewModel watchlistDetailViewModel) {
        int iColorUtilsCompanion = BuildConfig.ColorUtilsCompanion();
        IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), 2105598076, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), iColorUtilsCompanion, new Object[]{watchlistDetailViewModel}, -2105598054);
    }

    public static /* synthetic */ Unit Messages_gKt(WatchlistDetailViewModel watchlistDetailViewModel) {
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 43;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        if (i2 % 2 != 0) {
            WakelockPlusApiCompanionExternalSyntheticLambda0(watchlistDetailViewModel);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitWakelockPlusApiCompanionExternalSyntheticLambda0 = WakelockPlusApiCompanionExternalSyntheticLambda0(watchlistDetailViewModel);
        int i3 = AudioAttributesImplApi21Parcelizer + 121;
        AudioAttributesCompatParcelizer = i3 % 128;
        int i4 = i3 % 2;
        return unitWakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    public static /* synthetic */ Unit WakelockPlusApi(WatchlistDetailViewModel watchlistDetailViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 105;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        if (i2 % 2 != 0) {
            CoroutineDebuggingKt(watchlistDetailViewModel, th);
            throw null;
        }
        Unit unitCoroutineDebuggingKt = CoroutineDebuggingKt(watchlistDetailViewModel, th);
        int i3 = AudioAttributesCompatParcelizer + 117;
        AudioAttributesImplApi21Parcelizer = i3 % 128;
        if (i3 % 2 == 0) {
            return unitCoroutineDebuggingKt;
        }
        throw null;
    }

    public static /* synthetic */ void ICustomTabsCallback_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 117;
        AudioAttributesCompatParcelizer = i2 % 128;
        int i3 = i2 % 2;
        IEngagementSignalsCallbackStub(function1, obj);
        if (i3 == 0) {
            int i4 = 70 / 0;
        }
        int i5 = AudioAttributesCompatParcelizer + 7;
        AudioAttributesImplApi21Parcelizer = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit FlutterError(WatchlistDetailViewModel watchlistDetailViewModel, WatchlistDetail watchlistDetail) {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 21;
        AudioAttributesCompatParcelizer = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtilsCompanion = BuildConfig.ColorUtilsCompanion();
        Unit unit = (Unit) IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), 721459904, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), iColorUtilsCompanion, new Object[]{watchlistDetailViewModel, watchlistDetail}, -721459885);
        int i4 = AudioAttributesImplApi21Parcelizer + 15;
        AudioAttributesCompatParcelizer = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ void ICustomTabsCallbackStubProxy(Function1 function1, Object obj) {
        int iColorUtilsCompanion = BuildConfig.ColorUtilsCompanion();
        IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), 2079268310, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), iColorUtilsCompanion, new Object[]{function1, obj}, -2079268293);
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(WatchlistDetailViewModel watchlistDetailViewModel, StockExchangeConnectionState stockExchangeConnectionState) {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 87;
        AudioAttributesCompatParcelizer = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(watchlistDetailViewModel, stockExchangeConnectionState);
            throw null;
        }
        Unit unitFlutterError = FlutterError(watchlistDetailViewModel, stockExchangeConnectionState);
        int i3 = AudioAttributesImplApi21Parcelizer + 3;
        AudioAttributesCompatParcelizer = i3 % 128;
        int i4 = i3 % 2;
        return unitFlutterError;
    }

    public static /* synthetic */ void ICustomTabsService(Function1 function1, Object obj) {
        int iColorUtilsCompanion = BuildConfig.ColorUtilsCompanion();
        IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), -2025582578, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), iColorUtilsCompanion, new Object[]{function1, obj}, 2025582578);
    }

    public static /* synthetic */ Unit ToggleMessage(WatchlistDetailViewModel watchlistDetailViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 23;
        AudioAttributesCompatParcelizer = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtilsCompanion = BuildConfig.ColorUtilsCompanion();
        Unit unit = (Unit) IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), -1640239608, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), iColorUtilsCompanion, new Object[]{watchlistDetailViewModel, th}, 1640239636);
        int i4 = AudioAttributesImplApi21Parcelizer + 59;
        AudioAttributesCompatParcelizer = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void ICustomTabsCallback(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 71;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtilsCompanion = BuildConfig.ColorUtilsCompanion();
        IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), 2066861858, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), iColorUtilsCompanion, new Object[]{function1, obj}, -2066861843);
        int i4 = AudioAttributesImplApi21Parcelizer + 117;
        AudioAttributesCompatParcelizer = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessage(WatchlistDetailViewModel watchlistDetailViewModel, WatchlistDetail watchlistDetail) {
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 65;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessage = ToggleMessage(watchlistDetailViewModel, watchlistDetail);
        int i4 = AudioAttributesCompatParcelizer + 37;
        AudioAttributesImplApi21Parcelizer = i4 % 128;
        int i5 = i4 % 2;
        return unitToggleMessage;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(WatchlistDetailViewModel watchlistDetailViewModel, String str) {
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 25;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(watchlistDetailViewModel, str);
        int i4 = AudioAttributesImplApi21Parcelizer + 31;
        AudioAttributesCompatParcelizer = i4 % 128;
        if (i4 % 2 != 0) {
            return unitIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ToggleMessageCompanion(WatchlistDetailViewModel watchlistDetailViewModel) {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 11;
        AudioAttributesCompatParcelizer = i2 % 128;
        if (i2 % 2 != 0) {
            return ToggleMessage(watchlistDetailViewModel);
        }
        ToggleMessage(watchlistDetailViewModel);
        throw null;
    }

    public static /* synthetic */ void _CREATION(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 97;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsServiceStubProxy(function1, obj);
        int i4 = AudioAttributesImplApi21Parcelizer + 53;
        AudioAttributesCompatParcelizer = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(WatchlistDetailViewModel watchlistDetailViewModel, ChartItem chartItem) {
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 51;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(watchlistDetailViewModel, chartItem);
        int i4 = AudioAttributesCompatParcelizer + 51;
        AudioAttributesImplApi21Parcelizer = i4 % 128;
        if (i4 % 2 == 0) {
            return unitFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void CoroutineDebuggingKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 37;
        AudioAttributesCompatParcelizer = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsService_Parcel(function1, obj);
        if (i3 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ void _BOUNDARY(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 39;
        AudioAttributesCompatParcelizer = i2 % 128;
        int i3 = i2 % 2;
        IEngagementSignalsCallbackStubProxy(function1, obj);
        if (i3 == 0) {
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        int i4 = AudioAttributesImplApi21Parcelizer + 91;
        AudioAttributesCompatParcelizer = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ToggleMessageCompanion(WatchlistDetailViewModel watchlistDetailViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 37;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1(watchlistDetailViewModel, th);
        int i4 = AudioAttributesCompatParcelizer + 81;
        AudioAttributesImplApi21Parcelizer = i4 % 128;
        int i5 = i4 % 2;
        return unitWakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    public static /* synthetic */ void ICustomTabsCallbackDefault(Function1 function1, Object obj) {
        int iColorUtilsCompanion = BuildConfig.ColorUtilsCompanion();
        IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), 1134803651, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), iColorUtilsCompanion, new Object[]{function1, obj}, -1134803646);
    }

    public static /* synthetic */ void WakelockPlusApiCompanionExternalSyntheticLambda1(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 115;
        AudioAttributesCompatParcelizer = i2 % 128;
        int i3 = i2 % 2;
        IPostMessageService(function1, obj);
        if (i3 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ void ArtificialStackFrames(Function1 function1, Object obj) {
        int iColorUtilsCompanion = BuildConfig.ColorUtilsCompanion();
        IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), 1870019418, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), iColorUtilsCompanion, new Object[]{function1, obj}, -1870019409);
    }

    public static /* synthetic */ void WakelockPlusApiCompanionExternalSyntheticLambda0(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 3;
        AudioAttributesCompatParcelizer = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsCallbackStub(function1, obj);
        if (i3 == 0) {
            int i4 = 67 / 0;
        }
        int i5 = AudioAttributesImplApi21Parcelizer + 11;
        AudioAttributesCompatParcelizer = i5 % 128;
        int i6 = i5 % 2;
    }

    public static /* synthetic */ Unit ColorUtils(WatchlistDetailViewModel watchlistDetailViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 19;
        AudioAttributesCompatParcelizer = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtilsCompanion = BuildConfig.ColorUtilsCompanion();
        Unit unit = (Unit) IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), -514936362, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), iColorUtilsCompanion, new Object[]{watchlistDetailViewModel, th}, 514936366);
        int i4 = AudioAttributesCompatParcelizer + 63;
        AudioAttributesImplApi21Parcelizer = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ void WakelockPlusApiCompanioncodec2(Function1 function1, Object obj) {
        int iColorUtilsCompanion = BuildConfig.ColorUtilsCompanion();
        IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), 1499099834, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), iColorUtilsCompanion, new Object[]{function1, obj}, -1499099801);
    }

    public static /* synthetic */ Unit FlutterError(WatchlistDetailViewModel watchlistDetailViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 37;
        AudioAttributesCompatParcelizer = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanion = WakelockPlusApiCompanion(watchlistDetailViewModel, th);
        int i4 = AudioAttributesImplApi21Parcelizer + 23;
        AudioAttributesCompatParcelizer = i4 % 128;
        int i5 = i4 % 2;
        return unitWakelockPlusApiCompanion;
    }

    public static /* synthetic */ Unit FlutterError(WatchlistDetailViewModel watchlistDetailViewModel) {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 93;
        AudioAttributesCompatParcelizer = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApi = WakelockPlusApi(watchlistDetailViewModel);
        int i4 = AudioAttributesCompatParcelizer + 67;
        AudioAttributesImplApi21Parcelizer = i4 % 128;
        int i5 = i4 % 2;
        return unitWakelockPlusApi;
    }

    public static /* synthetic */ void WakelockPlusApiCodec(Function1 function1, Object obj) {
        int iColorUtilsCompanion = BuildConfig.ColorUtilsCompanion();
        IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), 592633871, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), iColorUtilsCompanion, new Object[]{function1, obj}, -592633865);
    }

    public static /* synthetic */ Unit IsEnabledMessage(WatchlistDetailViewModel watchlistDetailViewModel) {
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 5;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtilsCompanion = BuildConfig.ColorUtilsCompanion();
        Unit unit = (Unit) IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), 1434987375, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), iColorUtilsCompanion, new Object[]{watchlistDetailViewModel}, -1434987363);
        int i4 = AudioAttributesImplApi21Parcelizer + 25;
        AudioAttributesCompatParcelizer = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ void ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 13;
        AudioAttributesCompatParcelizer = i2 % 128;
        int i3 = i2 % 2;
        ITrustedWebActivityCallback(function1, obj);
        int i4 = AudioAttributesCompatParcelizer + 87;
        AudioAttributesImplApi21Parcelizer = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 111;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        int i3 = i2 % 2;
        IPostMessageService_Parcel(function1, obj);
        int i4 = AudioAttributesImplApi21Parcelizer + 47;
        AudioAttributesCompatParcelizer = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ColorUtils(WatchlistDetailViewModel watchlistDetailViewModel, Boolean bool) {
        Object[] objArr = {watchlistDetailViewModel, bool};
        return (Unit) IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), -599959325, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), objArr, 599959346);
    }

    public static /* synthetic */ void WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 89;
        AudioAttributesCompatParcelizer = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsServiceDefault(function1, obj);
        int i4 = AudioAttributesCompatParcelizer + 55;
        AudioAttributesImplApi21Parcelizer = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(WatchlistDetailViewModel watchlistDetailViewModel) {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 63;
        AudioAttributesCompatParcelizer = i2 % 128;
        int i3 = i2 % 2;
        _BOUNDARY(watchlistDetailViewModel);
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = AudioAttributesCompatParcelizer + 93;
        AudioAttributesImplApi21Parcelizer = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 97;
        AudioAttributesCompatParcelizer = i2 % 128;
        int i3 = i2 % 2;
        IEngagementSignalsCallback(function1, obj);
        if (i3 == 0) {
            throw null;
        }
        int i4 = AudioAttributesCompatParcelizer + 7;
        AudioAttributesImplApi21Parcelizer = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ColorUtils(WatchlistDetailViewModel watchlistDetailViewModel, ChartItem chartItem) {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 121;
        AudioAttributesCompatParcelizer = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage(watchlistDetailViewModel, chartItem);
        }
        IsEnabledMessage(watchlistDetailViewModel, chartItem);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 23;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        int i3 = i2 % 2;
        ITrustedWebActivityServiceDefault(function1, obj);
        if (i3 != 0) {
            throw null;
        }
        int i4 = AudioAttributesImplApi21Parcelizer + 5;
        AudioAttributesCompatParcelizer = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessage(WatchlistDetailViewModel watchlistDetailViewModel, Pair pair) {
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 5;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(watchlistDetailViewModel, pair);
        int i4 = AudioAttributesImplApi21Parcelizer + 57;
        AudioAttributesCompatParcelizer = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 65;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        int i3 = i2 % 2;
        ITrustedWebActivityCallbackStub(function1, obj);
        int i4 = AudioAttributesImplApi21Parcelizer + 89;
        AudioAttributesCompatParcelizer = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(WatchlistDetailViewModel watchlistDetailViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 103;
        AudioAttributesCompatParcelizer = i2 % 128;
        int i3 = i2 % 2;
        Unit unitArtificialStackFrames = ArtificialStackFrames(watchlistDetailViewModel, th);
        int i4 = AudioAttributesImplApi21Parcelizer + 75;
        AudioAttributesCompatParcelizer = i4 % 128;
        if (i4 % 2 != 0) {
            return unitArtificialStackFrames;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(WatchlistDetailViewModel watchlistDetailViewModel, ConnectionResult connectionResult) {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 61;
        AudioAttributesCompatParcelizer = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(watchlistDetailViewModel, connectionResult);
        int i4 = AudioAttributesCompatParcelizer + 89;
        AudioAttributesImplApi21Parcelizer = i4 % 128;
        int i5 = i4 % 2;
        return unitFlutterError;
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 7;
        AudioAttributesCompatParcelizer = i2 % 128;
        int i3 = i2 % 2;
        ITrustedWebActivityCallbackStubProxy(function1, obj);
        int i4 = AudioAttributesCompatParcelizer + 97;
        AudioAttributesImplApi21Parcelizer = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 99 / 0;
        }
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 103;
        AudioAttributesCompatParcelizer = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsServiceStub(function1, obj);
        if (i3 == 0) {
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        int i4 = AudioAttributesImplApi21Parcelizer + 11;
        AudioAttributesCompatParcelizer = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(WatchlistDetailViewModel watchlistDetailViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 93;
        AudioAttributesCompatParcelizer = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2(watchlistDetailViewModel, th);
        int i4 = AudioAttributesImplApi21Parcelizer + 35;
        AudioAttributesCompatParcelizer = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 6 / 0;
        }
        return unitWakelockPlusApiCompanioncodec2;
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 27;
        AudioAttributesCompatParcelizer = i2 % 128;
        int i3 = i2 % 2;
        IPostMessageServiceDefault(function1, obj);
        if (i3 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ void ColorUtils(WatchlistDetailViewModel watchlistDetailViewModel) {
        int i = 2 % 2;
        int i2 = AudioAttributesImplApi21Parcelizer + 101;
        AudioAttributesCompatParcelizer = i2 % 128;
        int i3 = i2 % 2;
        ArtificialStackFrames(watchlistDetailViewModel);
        int i4 = AudioAttributesImplApi21Parcelizer + 105;
        AudioAttributesCompatParcelizer = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 52 / 0;
        }
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 125;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtilsCompanion = BuildConfig.ColorUtilsCompanion();
        IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), -703393814, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), iColorUtilsCompanion, new Object[]{function1, obj}, 703393840);
        int i4 = AudioAttributesImplApi21Parcelizer + 39;
        AudioAttributesCompatParcelizer = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 27 / 0;
        }
    }

    public static /* synthetic */ void ColorUtilsCompanion(WatchlistDetailViewModel watchlistDetailViewModel) {
        int iColorUtilsCompanion = BuildConfig.ColorUtilsCompanion();
        IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), -865302014, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), iColorUtilsCompanion, new Object[]{watchlistDetailViewModel}, 865302025);
    }

    public static /* synthetic */ Unit IsEnabledMessage(WatchlistDetailViewModel watchlistDetailViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = AudioAttributesCompatParcelizer + 109;
        AudioAttributesImplApi21Parcelizer = i2 % 128;
        int i3 = i2 % 2;
        Unit unit_BOUNDARY = _BOUNDARY(watchlistDetailViewModel, th);
        int i4 = AudioAttributesCompatParcelizer + 77;
        AudioAttributesImplApi21Parcelizer = i4 % 128;
        if (i4 % 2 == 0) {
            return unit_BOUNDARY;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
