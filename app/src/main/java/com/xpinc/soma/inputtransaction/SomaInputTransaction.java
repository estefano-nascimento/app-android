package com.xpinc.soma.inputtransaction;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.ViewGroupKt;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.exoplayer2.core.ExoPlayer;
import com.dynatrace.android.agent.AdkSettings;
import com.dynatrace.android.callback.Callback;
import com.google.firebase.dynamiclinks.DynamicLink;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.xpinc.soma.buttons.SomaValueActionButton;
import com.xpinc.soma.buttons.model.Action;
import com.xpinc.soma.drawableutils.UtilsKt;
import com.xpinc.soma.inputtransaction.databinding.ValueEditTextBinding;
import com.xpinc.soma.inputtransaction.watcher.ClearValueWatcher;
import com.xpinc.soma.textfield.SomaCurrencyEditText;
import com.xpinc.soma.textfield.SomaCurrencyEditText$generalWatcher$1;
import com.xpinc.soma.textfield.watcher.MinMaxValueWatcher;
import com.xpinc.soma.textfield.watcher.NumberFormatterWatcher;
import com.xpinc.soma.textfield.watcher.QuantityValueWatcher;
import com.xpinc.soma.textfield.watcher.RoundType;
import com.xpinc.soma.textfield.watcher.WatcherHandler;
import com.xpinc.soma.utils.DoubleExtentionKt;
import com.xpinc.soma.utils.ImageViewExtensionsKt;
import com.xpinc.soma.utils.LocaleExtentionKt;
import com.xpinc.soma.utils.ViewExtentionKt;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated(message = "Use SomaTransactions instead")
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0007\n\u0002\bP\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 º\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0006»\u0001¼\u0001º\u0001B/\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0013\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u000fJ\u0017\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0011\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0018\u0010\u000fJ\u000f\u0010\u0016\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0016\u0010\u000fJ#\u0010\u001c\u001a\u00020\r2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\r0\u0019H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ2\u0010#\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u001e2\u001b\b\u0002\u0010\"\u001a\u0015\u0012\t\u0012\u00070 ¢\u0006\u0002\b!\u0012\u0004\u0012\u00020\r\u0018\u00010\u0019¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\r2\u0006\u0010&\u001a\u00020%H\u0007¢\u0006\u0004\b'\u0010(J\u0015\u0010*\u001a\u00020\r2\u0006\u0010)\u001a\u00020\u0012¢\u0006\u0004\b*\u0010\u0014J\u0015\u0010*\u001a\u00020\r2\u0006\u0010)\u001a\u00020\b¢\u0006\u0004\b*\u0010+R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\u0011\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\u0018\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010/R\u0014\u0010\u0013\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u00102R\u0014\u0010\u0016\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0015\u0010,\u001a\u0002068CX\u0082\u0084\u0002¢\u0006\u0006\n\u0004\b7\u00108R\u0015\u0010\u0010\u001a\u0002098CX\u0082\u0084\u0002¢\u0006\u0006\n\u0004\b\u0010\u00108R\u0015\u0010.\u001a\u00020:8CX\u0082\u0084\u0002¢\u0006\u0006\n\u0004\b;\u00108R\u0014\u0010;\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010=R\u0014\u00100\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010?R\u0018\u00107\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010@R\u0016\u00104\u001a\u00020A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010BR$\u0010C\u001a\u0004\u0018\u00010\u00158\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010\u0017R0\u0010H\u001a\u0010\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\r\u0018\u00010\u00198\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010\u001dR\"\u0010M\u001a\u00020 8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\"\u0010T\u001a\u00020S8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR*\u0010Z\u001a\u00020\b2\u0006\u0010)\u001a\u00020\b8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bZ\u0010/\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010+R*\u0010^\u001a\u00020\b2\u0006\u0010)\u001a\u00020\b8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b^\u0010/\u001a\u0004\b_\u0010\\\"\u0004\b`\u0010+R*\u0010a\u001a\u00020\b2\u0006\u0010)\u001a\u00020\b8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\ba\u0010/\u001a\u0004\bb\u0010\\\"\u0004\bc\u0010+R*\u0010d\u001a\u00020\b2\u0006\u0010)\u001a\u00020\b8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bd\u0010/\u001a\u0004\be\u0010\\\"\u0004\bf\u0010+R*\u0010g\u001a\u00020S2\u0006\u0010)\u001a\u00020S8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bg\u0010U\u001a\u0004\bh\u0010W\"\u0004\bi\u0010YR*\u0010j\u001a\u00020S2\u0006\u0010)\u001a\u00020S8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bj\u0010U\u001a\u0004\bk\u0010W\"\u0004\bl\u0010YR*\u0010m\u001a\u00020\b2\u0006\u0010)\u001a\u00020\b8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bm\u0010/\u001a\u0004\bn\u0010\\\"\u0004\bo\u0010+R*\u0010p\u001a\u00020\b2\u0006\u0010)\u001a\u00020\b8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bp\u0010/\u001a\u0004\bq\u0010\\\"\u0004\br\u0010+R*\u0010s\u001a\u00020\b2\u0006\u0010)\u001a\u00020\b8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bs\u0010/\u001a\u0004\bt\u0010\\\"\u0004\bu\u0010+R*\u0010v\u001a\u00020S2\u0006\u0010)\u001a\u00020S8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bv\u0010U\u001a\u0004\bw\u0010W\"\u0004\bx\u0010YR*\u0010y\u001a\u00020S2\u0006\u0010)\u001a\u00020S8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\by\u0010U\u001a\u0004\bz\u0010W\"\u0004\b{\u0010YR*\u0010|\u001a\u00020S2\u0006\u0010)\u001a\u00020S8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b|\u0010U\u001a\u0004\b}\u0010W\"\u0004\b~\u0010YR,\u0010\u007f\u001a\u00020S2\u0006\u0010)\u001a\u00020S8\u0007@GX\u0087\u000e¢\u0006\u0014\n\u0004\b\u007f\u0010U\u001a\u0005\b\u0080\u0001\u0010W\"\u0005\b\u0081\u0001\u0010YR.\u0010\u0082\u0001\u001a\u00020S2\u0006\u0010)\u001a\u00020S8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b\u0082\u0001\u0010U\u001a\u0005\b\u0083\u0001\u0010W\"\u0005\b\u0084\u0001\u0010YR.\u0010\u0085\u0001\u001a\u00020S2\u0006\u0010)\u001a\u00020S8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b\u0085\u0001\u0010U\u001a\u0005\b\u0086\u0001\u0010W\"\u0005\b\u0087\u0001\u0010YR&\u0010\u0088\u0001\u001a\u00020\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0015\n\u0005\b\u0088\u0001\u0010/\u001a\u0005\b\u0089\u0001\u0010\\\"\u0005\b\u008a\u0001\u0010+R&\u0010\u008b\u0001\u001a\u00020\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0015\n\u0005\b\u008b\u0001\u0010/\u001a\u0005\b\u008c\u0001\u0010\\\"\u0005\b\u008d\u0001\u0010+R3\u0010\u008e\u0001\u001a\u0004\u0018\u00010%2\b\u0010)\u001a\u0004\u0018\u00010%8\u0007@GX\u0087\u000e¢\u0006\u0016\n\u0005\b\u008e\u0001\u0010@\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001\"\u0005\b\u0091\u0001\u0010(R.\u0010\u0092\u0001\u001a\u00020\b2\u0006\u0010)\u001a\u00020\b8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b\u0092\u0001\u0010/\u001a\u0005\b\u0093\u0001\u0010\\\"\u0005\b\u0094\u0001\u0010+R.\u0010\u0095\u0001\u001a\u00020\b2\u0006\u0010)\u001a\u00020\b8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b\u0095\u0001\u0010/\u001a\u0005\b\u0096\u0001\u0010\\\"\u0005\b\u0097\u0001\u0010+R&\u0010\u0098\u0001\u001a\u00020\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0015\n\u0005\b\u0098\u0001\u0010/\u001a\u0005\b\u0099\u0001\u0010\\\"\u0005\b\u009a\u0001\u0010+R&\u0010\u009b\u0001\u001a\u00020\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0015\n\u0005\b\u009b\u0001\u0010/\u001a\u0005\b\u009c\u0001\u0010\\\"\u0005\b\u009d\u0001\u0010+R.\u0010\u009e\u0001\u001a\u00020\b2\u0006\u0010)\u001a\u00020\b8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b\u009e\u0001\u0010/\u001a\u0005\b\u009f\u0001\u0010\\\"\u0005\b \u0001\u0010+R&\u0010¡\u0001\u001a\u00020\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0015\n\u0005\b¡\u0001\u0010/\u001a\u0005\b¢\u0001\u0010\\\"\u0005\b£\u0001\u0010+R*\u0010¥\u0001\u001a\u00030¤\u00018\u0007@\u0007X\u0087\u000e¢\u0006\u0018\n\u0006\b¥\u0001\u0010¦\u0001\u001a\u0006\b§\u0001\u0010¨\u0001\"\u0006\b©\u0001\u0010ª\u0001R2\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\r\u0018\u00010\u00198\u0007@\u0007X\u0087\u000e¢\u0006\u0014\n\u0004\b\u001b\u0010I\u001a\u0005\b«\u0001\u0010K\"\u0005\b¬\u0001\u0010\u001dR&\u0010\u00ad\u0001\u001a\u00020 8\u0007@\u0007X\u0087\u000e¢\u0006\u0015\n\u0005\b\u00ad\u0001\u0010N\u001a\u0005\b®\u0001\u0010P\"\u0005\b¯\u0001\u0010RRS\u0010±\u0001\u001a,\u0012\t\u0012\u00070\u0012¢\u0006\u0002\b!\u0012\t\u0012\u00070\u0012¢\u0006\u0002\b!\u0012\t\u0012\u00070\u0012¢\u0006\u0002\b!\u0012\u0004\u0012\u00020 \u0018\u00010°\u00018\u0007@\u0007X\u0087\u000e¢\u0006\u0018\n\u0006\b±\u0001\u0010²\u0001\u001a\u0006\b³\u0001\u0010´\u0001\"\u0006\bµ\u0001\u0010¶\u0001R&\u0010·\u0001\u001a\u00020\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0015\n\u0005\b·\u0001\u0010/\u001a\u0005\b¸\u0001\u0010\\\"\u0005\b¹\u0001\u0010+"}, d2 = {"Lcom/xpinc/soma/inputtransaction/SomaInputTransaction;", "Landroid/widget/LinearLayout;", "Lcom/xpinc/soma/textfield/watcher/QuantityValueWatcher$ValuesListener;", "Lcom/xpinc/soma/textfield/watcher/MinMaxValueWatcher$ErrorListener;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "ColorUtils", "()V", "Messages_gKt", "ColorUtilsCompanion", "", "IsEnabledMessageCompanion", "(D)V", "", "FlutterError", "(Ljava/lang/String;)V", "IsEnabledMessage", "Lkotlin/Function1;", "Lcom/xpinc/soma/buttons/model/Action;", "actionListener", "setActionClickListener", "(Lkotlin/jvm/functions/Function1;)V", "Lcom/xpinc/soma/inputtransaction/SomaInputTransaction$Options;", "options", "", "Lkotlin/ParameterName;", "block", "setup", "(Lcom/xpinc/soma/inputtransaction/SomaInputTransaction$Options;Lkotlin/jvm/functions/Function1;)V", "Landroid/graphics/drawable/Drawable;", "drawable", "setClearIcon", "(Landroid/graphics/drawable/Drawable;)V", "value", "setValue", "(I)V", "ToggleMessageCompanion", "Landroid/util/AttributeSet;", "WakelockPlusApiCompanion", "I", "ToggleMessage", "Lcom/xpinc/soma/inputtransaction/databinding/ValueEditTextBinding;", "Lcom/xpinc/soma/inputtransaction/databinding/ValueEditTextBinding;", "Ljava/text/NumberFormat;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Ljava/text/NumberFormat;", "Lcom/xpinc/soma/textfield/watcher/QuantityValueWatcher;", "WakelockPlusApiCompanioncodec2", "Lkotlin/Lazy;", "Lcom/xpinc/soma/textfield/watcher/MinMaxValueWatcher;", "Lcom/xpinc/soma/inputtransaction/watcher/ClearValueWatcher;", "WakelockPlusApi", "Landroid/os/Handler;", "Landroid/os/Handler;", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "Landroid/graphics/drawable/Drawable;", "Landroid/content/res/ColorStateList;", "Landroid/content/res/ColorStateList;", "messageError", "Ljava/lang/String;", "getMessageError", "()Ljava/lang/String;", "setMessageError", "validateListener", "Lkotlin/jvm/functions/Function1;", "getValidateListener", "()Lkotlin/jvm/functions/Function1;", "setValidateListener", "hasScroll", "Z", "getHasScroll", "()Z", "setHasScroll", "(Z)V", "", "actionMargin", CoreConstants.Wrapper.Type.FLUTTER, "getActionMargin", "()F", "setActionMargin", "(F)V", "actionBackgroundColor", "getActionBackgroundColor", "()I", "setActionBackgroundColor", "actionBackgroundColorPressed", "getActionBackgroundColorPressed", "setActionBackgroundColorPressed", "actionTextColor", "getActionTextColor", "setActionTextColor", "actionTextColorPressed", "getActionTextColorPressed", "setActionTextColorPressed", "actionHeight", "getActionHeight", "setActionHeight", "actionBorderRadius", "getActionBorderRadius", "setActionBorderRadius", "actionTextStyle", "getActionTextStyle", "setActionTextStyle", "symbolTextStyle", "getSymbolTextStyle", "setSymbolTextStyle", "dividerColor", "getDividerColor", "setDividerColor", "dividerMarginTop", "getDividerMarginTop", "setDividerMarginTop", "dividerHeight", "getDividerHeight", "setDividerHeight", "valueMarginTop", "getValueMarginTop", "setValueMarginTop", "messageMarginTop", "getMessageMarginTop", "setMessageMarginTop", "actionsMarginTop", "getActionsMarginTop", "setActionsMarginTop", "actionsMarginBottom", "getActionsMarginBottom", "setActionsMarginBottom", "infoMessageColor", "getInfoMessageColor", "setInfoMessageColor", "successMessageColor", "getSuccessMessageColor", "setSuccessMessageColor", "clearValueIcon", "getClearValueIcon", "()Landroid/graphics/drawable/Drawable;", "setClearValueIcon", "clearValueIconColor", "getClearValueIconColor", "setClearValueIconColor", "symbolColor", "getSymbolColor", "setSymbolColor", "valueColor", "getValueColor", "setValueColor", "errorColor", "getErrorColor", "setErrorColor", "titleColor", "getTitleColor", "setTitleColor", "messageColor", "getMessageColor", "setMessageColor", "Ljava/util/Locale;", "locale", "Ljava/util/Locale;", "getLocale", "()Ljava/util/Locale;", "setLocale", "(Ljava/util/Locale;)V", "getActionListener", "setActionListener", "ignoreMaxValidation", "getIgnoreMaxValidation", "setIgnoreMaxValidation", "Lkotlin/Function3;", "customValidation", "Lkotlin/jvm/functions/Function3;", "getCustomValidation", "()Lkotlin/jvm/functions/Function3;", "setCustomValidation", "(Lkotlin/jvm/functions/Function3;)V", "actionButtonStyle", "getActionButtonStyle", "setActionButtonStyle", "Companion", "Options", "ValueError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaInputTransaction extends LinearLayout implements QuantityValueWatcher.ValuesListener, MinMaxValueWatcher.ErrorListener {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public final Runnable ToggleMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public final ValueEditTextBinding IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private ColorStateList WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public final Handler WakelockPlusApi;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private Drawable WakelockPlusApiCompanioncodec2;
    private final Lazy Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final int IsEnabledMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final AttributeSet ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final Lazy WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final NumberFormat FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final Lazy ToggleMessageCompanion;
    private int actionBackgroundColor;
    private int actionBackgroundColorPressed;
    private float actionBorderRadius;
    private int actionButtonStyle;
    private float actionHeight;
    private Function1<? super Action, Unit> actionListener;
    private float actionMargin;
    private int actionTextColor;
    private int actionTextColorPressed;
    private int actionTextStyle;
    private float actionsMarginBottom;
    private float actionsMarginTop;
    private Drawable clearValueIcon;
    private int clearValueIconColor;
    private Function3<? super Double, ? super Double, ? super Double, Boolean> customValidation;
    private int dividerColor;
    private float dividerHeight;
    private float dividerMarginTop;
    private int errorColor;
    private boolean hasScroll;
    private boolean ignoreMaxValidation;
    private int infoMessageColor;
    private Locale locale;
    private int messageColor;
    public String messageError;
    private float messageMarginTop;
    private int successMessageColor;
    private int symbolColor;
    private int symbolTextStyle;
    private int titleColor;
    private Function1<? super Boolean, Unit> validateListener;
    private int valueColor;
    private float valueMarginTop;

    public static final /* synthetic */ void FlutterError(SomaInputTransaction somaInputTransaction) {
        Object obj;
        String label;
        String label2;
        String label3;
        LinearLayout linearLayout = somaInputTransaction.IsEnabledMessageCompanion.ColorUtils;
        String str = "";
        Intrinsics.checkNotNullExpressionValue(linearLayout, "");
        List<View> listIsEnabledMessage = ViewExtentionKt.IsEnabledMessage((ViewGroup) linearLayout);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listIsEnabledMessage, 10));
        for (View view : listIsEnabledMessage) {
            Intrinsics.checkNotNull(view, "");
            arrayList.add((SomaValueActionButton) view);
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                Action action = ((SomaValueActionButton) next).getAction();
                int length = (action == null || (label2 = action.getLabel()) == null) ? 0 : label2.length();
                do {
                    Object next2 = it.next();
                    Action action2 = ((SomaValueActionButton) next2).getAction();
                    int length2 = (action2 == null || (label = action2.getLabel()) == null) ? 0 : label.length();
                    if (length < length2) {
                        next = next2;
                        length = length2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        SomaValueActionButton somaValueActionButton = (SomaValueActionButton) obj;
        if (somaValueActionButton != null) {
            TextPaint paint = somaValueActionButton.getPaint();
            Action action3 = somaValueActionButton.getAction();
            if (action3 != null && (label3 = action3.getLabel()) != null) {
                str = label3;
            }
            float fMeasureText = paint.measureText(str);
            float f = somaInputTransaction.actionMargin;
            float fFloor = (float) Math.floor(somaInputTransaction.getMeasuredWidth() / ((fMeasureText + f) + (f * 2.0f)));
            float childCount = somaInputTransaction.IsEnabledMessageCompanion.ColorUtils.getChildCount();
            if (childCount > fFloor) {
                int i = (int) (childCount - fFloor);
                if (i == 1) {
                    somaInputTransaction.IsEnabledMessageCompanion.ColorUtils.removeViewAt(1);
                    return;
                }
                for (int i2 = 1; i2 < i; i2++) {
                    somaInputTransaction.IsEnabledMessageCompanion.ColorUtils.removeViewAt(i2);
                }
                int childCount2 = somaInputTransaction.IsEnabledMessageCompanion.ColorUtils.getChildCount();
                if (childCount2 >= 3) {
                    somaInputTransaction.IsEnabledMessageCompanion.ColorUtils.removeViewAt(childCount2 - 2);
                } else if (childCount2 > 1) {
                    somaInputTransaction.IsEnabledMessageCompanion.ColorUtils.removeViewAt(childCount2 - 1);
                }
            }
        }
    }

    public /* synthetic */ SomaInputTransaction(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? R.style.ColorUtilsCompanion : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaInputTransaction(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtils = attributeSet;
        this.ColorUtilsCompanion = i;
        this.IsEnabledMessage = i2;
        ValueEditTextBinding valueEditTextBindingColorUtilsCompanion = ValueEditTextBinding.ColorUtilsCompanion(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(valueEditTextBindingColorUtilsCompanion, "");
        this.IsEnabledMessageCompanion = valueEditTextBindingColorUtilsCompanion;
        Lazy lazy = LazyKt.lazy(new Function0() { // from class: com.xpinc.soma.inputtransaction.SomaInputTransaction$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaInputTransaction.ColorUtils(this.ColorUtils);
            }
        });
        this.ToggleMessageCompanion = lazy;
        Lazy lazy2 = LazyKt.lazy(new Function0() { // from class: com.xpinc.soma.inputtransaction.SomaInputTransaction$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaInputTransaction.IsEnabledMessageCompanion(this.ColorUtils);
            }
        });
        this.Messages_gKt = lazy2;
        Lazy lazy3 = LazyKt.lazy(new Function0() { // from class: com.xpinc.soma.inputtransaction.SomaInputTransaction$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaInputTransaction.IsEnabledMessage(this.ColorUtils);
            }
        });
        this.WakelockPlusApiCompanion = lazy3;
        this.WakelockPlusApi = new Handler(Looper.getMainLooper());
        this.ToggleMessage = new Runnable() { // from class: com.xpinc.soma.inputtransaction.SomaInputTransaction$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                SomaInputTransaction.ColorUtilsCompanion(this.IsEnabledMessage);
            }
        };
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(0);
        Intrinsics.checkNotNullExpressionValue(colorStateListValueOf, "");
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = colorStateListValueOf;
        this.messageError = "";
        this.locale = new Locale(DynamicLink.ItunesConnectAnalyticsParameters.KEY_ITUNES_CONNECT_PT, "BR");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.IMediaControllerCallbackStubProxy, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        this.errorColor = typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatMediaControllerImplBase, 0);
        this.messageColor = typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatTransportControlsApi24, 0);
        setTitleColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatCallbackCallbackHandler, 0));
        ((MinMaxValueWatcher) lazy2.getValue()).WakelockPlusApi = typedArrayObtainStyledAttributes.getString(R.styleable.MediaSessionCompat);
        ((MinMaxValueWatcher) lazy2.getValue()).Messages_gKt = typedArrayObtainStyledAttributes.getString(R.styleable.MediaControllerCompatTransportControlsBase);
        ((QuantityValueWatcher) lazy.getValue()).IsEnabledMessage = typedArrayObtainStyledAttributes.getString(R.styleable.MediaSessionCompatMediaSessionImplApi191);
        ((QuantityValueWatcher) lazy.getValue()).IsEnabledMessageCompanion = typedArrayObtainStyledAttributes.getResourceId(R.styleable.MediaSessionCompatCallbackMediaSessionCallbackApi21, 0);
        this.messageError = typedArrayObtainStyledAttributes.getString(R.styleable.MediaControllerCompatTransportControlsApi23);
        this.hasScroll = typedArrayObtainStyledAttributes.getBoolean(R.styleable.MediaControllerCompatPlaybackInfo, false);
        this.actionMargin = typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatCallbackMediaControllerCallbackApi21, 0.0f);
        setActionBackgroundColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaControllerCallback_Parcel, 0));
        setActionBackgroundColorPressed(typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaSessionStub, 0));
        setActionTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatCallbackMessageHandler, 0));
        setActionTextColorPressed(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatCallback, 0));
        setActionHeight(typedArrayObtainStyledAttributes.getDimension(R.styleable.IMediaSessionDefault, 0.0f));
        setActionBorderRadius(typedArrayObtainStyledAttributes.getDimension(R.styleable.IMediaSession, 0.0f));
        setActionTextStyle(typedArrayObtainStyledAttributes.getResourceId(R.styleable.IMediaSession_Parcel, 0));
        setSymbolTextStyle(typedArrayObtainStyledAttributes.getResourceId(R.styleable.MediaSessionCompat1, 0));
        setDividerColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatMediaControllerImplApi21ExtraCallback, 0));
        setDividerMarginTop(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatMediaControllerImplApi29, 0.0f));
        setDividerHeight(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatMediaControllerImplApi21, 0.0f));
        setValueMarginTop(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompatMediaSessionImplApi181, 0.0f));
        setMessageMarginTop(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatTransportControlsApi29, 0.0f));
        setActionsMarginTop(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatMediaControllerImpl, 0.0f));
        setActionsMarginBottom(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompat, 0.0f));
        this.infoMessageColor = typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatTransportControlsApi21, 0);
        this.successMessageColor = typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatMediaSessionImpl, 0);
        setClearValueIcon(typedArrayObtainStyledAttributes.getDrawable(R.styleable.MediaControllerCompatMediaControllerImplApi21ExtraBinderRequestResultReceiver));
        setClearValueIconColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatCallbackStubCompat, 0));
        setSymbolColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatCallback, 0));
        this.valueColor = typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatMediaSessionImplApi19, 0);
        this.ignoreMaxValidation = typedArrayObtainStyledAttributes.getBoolean(R.styleable.MediaControllerCompatTransportControls, false);
        this.actionButtonStyle = typedArrayObtainStyledAttributes.getResourceId(R.styleable.IMediaSessionStubProxy, R.style.FlutterError);
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
        NumberFormat numberFormat = NumberFormat.getInstance(this.locale);
        this.FlutterError = numberFormat;
        numberFormat.setMinimumFractionDigits(2);
        Intrinsics.checkNotNull(numberFormat, "");
        DecimalFormat decimalFormat = (DecimalFormat) numberFormat;
        DecimalFormatSymbols decimalFormatSymbols = decimalFormat.getDecimalFormatSymbols();
        decimalFormatSymbols.setCurrencySymbol("");
        decimalFormat.setDecimalFormatSymbols(decimalFormatSymbols);
        this.infoMessageColor = valueEditTextBindingColorUtilsCompanion.IsEnabledMessage.getTextColors().getDefaultColor();
        setSymbolColor(valueEditTextBindingColorUtilsCompanion.FlutterError.getTextColors().getDefaultColor());
        this.valueColor = valueEditTextBindingColorUtilsCompanion.WakelockPlusApiCompanion.getTextColors().getDefaultColor();
        valueEditTextBindingColorUtilsCompanion.FlutterError.setText(LocaleExtentionKt.ColorUtils(this.locale));
        valueEditTextBindingColorUtilsCompanion.IsEnabledMessageCompanion.setHapticFeedbackEnabled(true);
        valueEditTextBindingColorUtilsCompanion.IsEnabledMessageCompanion.setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.inputtransaction.SomaInputTransaction$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SomaInputTransaction.ColorUtilsCompanion(this.FlutterError, view);
            }
        });
        SomaCurrencyEditText.FlutterError(valueEditTextBindingColorUtilsCompanion.WakelockPlusApiCompanion, (QuantityValueWatcher) lazy.getValue());
        SomaCurrencyEditText.FlutterError(valueEditTextBindingColorUtilsCompanion.WakelockPlusApiCompanion, (MinMaxValueWatcher) lazy2.getValue());
        SomaCurrencyEditText.FlutterError(valueEditTextBindingColorUtilsCompanion.WakelockPlusApiCompanion, (ClearValueWatcher) lazy3.getValue());
    }

    public final void setActionBackgroundColor(int i) {
        LinearLayout linearLayout;
        this.actionBackgroundColor = i;
        ColorUtils();
        if (this.hasScroll) {
            linearLayout = this.IsEnabledMessageCompanion.Messages_gKt;
        } else {
            linearLayout = this.IsEnabledMessageCompanion.ColorUtils;
        }
        Intrinsics.checkNotNull(linearLayout);
        for (View view : ViewGroupKt.IsEnabledMessageCompanion(linearLayout)) {
            if (view instanceof SomaValueActionButton) {
                ((SomaValueActionButton) view).setBackground(this.WakelockPlusApiCompanioncodec2);
            }
        }
    }

    public final void setActionBackgroundColorPressed(int i) {
        LinearLayout linearLayout;
        this.actionBackgroundColorPressed = i;
        ColorUtils();
        if (this.hasScroll) {
            linearLayout = this.IsEnabledMessageCompanion.Messages_gKt;
        } else {
            linearLayout = this.IsEnabledMessageCompanion.ColorUtils;
        }
        Intrinsics.checkNotNull(linearLayout);
        for (View view : ViewGroupKt.IsEnabledMessageCompanion(linearLayout)) {
            if (view instanceof SomaValueActionButton) {
                ((SomaValueActionButton) view).setBackground(this.WakelockPlusApiCompanioncodec2);
            }
        }
    }

    public final void setActionTextColor(int i) {
        LinearLayout linearLayout;
        this.actionTextColor = i;
        Messages_gKt();
        if (this.hasScroll) {
            linearLayout = this.IsEnabledMessageCompanion.Messages_gKt;
        } else {
            linearLayout = this.IsEnabledMessageCompanion.ColorUtils;
        }
        Intrinsics.checkNotNull(linearLayout);
        for (View view : ViewGroupKt.IsEnabledMessageCompanion(linearLayout)) {
            if (view instanceof SomaValueActionButton) {
                ((SomaValueActionButton) view).setTextColor(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
            }
        }
    }

    public final void setActionTextColorPressed(int i) {
        LinearLayout linearLayout;
        this.actionTextColorPressed = i;
        Messages_gKt();
        if (this.hasScroll) {
            linearLayout = this.IsEnabledMessageCompanion.Messages_gKt;
        } else {
            linearLayout = this.IsEnabledMessageCompanion.ColorUtils;
        }
        Intrinsics.checkNotNull(linearLayout);
        for (View view : ViewGroupKt.IsEnabledMessageCompanion(linearLayout)) {
            if (view instanceof SomaValueActionButton) {
                ((SomaValueActionButton) view).setTextColor(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
            }
        }
    }

    public final void setActionHeight(float f) {
        LinearLayout linearLayout;
        this.actionHeight = f;
        if (this.hasScroll) {
            linearLayout = this.IsEnabledMessageCompanion.Messages_gKt;
        } else {
            linearLayout = this.IsEnabledMessageCompanion.ColorUtils;
        }
        Intrinsics.checkNotNull(linearLayout);
        for (View view : ViewGroupKt.IsEnabledMessageCompanion(linearLayout)) {
            if (view instanceof SomaValueActionButton) {
                SomaValueActionButton somaValueActionButton = (SomaValueActionButton) view;
                int i = (int) f;
                somaValueActionButton.getLayoutParams().height = i;
                somaValueActionButton.getLayoutParams().width = i;
            }
        }
    }

    public final void setActionBorderRadius(float f) {
        LinearLayout linearLayout;
        this.actionBorderRadius = f;
        ColorUtils();
        if (this.hasScroll) {
            linearLayout = this.IsEnabledMessageCompanion.Messages_gKt;
        } else {
            linearLayout = this.IsEnabledMessageCompanion.ColorUtils;
        }
        Intrinsics.checkNotNull(linearLayout);
        for (View view : ViewGroupKt.IsEnabledMessageCompanion(linearLayout)) {
            if (view instanceof SomaValueActionButton) {
                ((SomaValueActionButton) view).setBackground(this.WakelockPlusApiCompanioncodec2);
            }
        }
    }

    public final void setActionTextStyle(int i) {
        LinearLayout linearLayout;
        this.actionTextStyle = i;
        if (this.hasScroll) {
            linearLayout = this.IsEnabledMessageCompanion.Messages_gKt;
        } else {
            linearLayout = this.IsEnabledMessageCompanion.ColorUtils;
        }
        Intrinsics.checkNotNull(linearLayout);
        for (View view : ViewGroupKt.IsEnabledMessageCompanion(linearLayout)) {
            if (view instanceof SomaValueActionButton) {
                ((SomaValueActionButton) view).setTextAppearance(getContext(), i);
            }
        }
    }

    public final void setSymbolTextStyle(int i) {
        this.symbolTextStyle = i;
        this.IsEnabledMessageCompanion.FlutterError.setTextAppearance(getContext(), i);
    }

    public final void setDividerColor(int i) {
        this.dividerColor = i;
        this.IsEnabledMessageCompanion.ToggleMessage.setBackgroundColor(i);
        this.IsEnabledMessageCompanion.ColorUtilsCompanion.setBackgroundColor(i);
    }

    public final void setDividerMarginTop(float f) {
        this.dividerMarginTop = f;
        ViewGroup.LayoutParams layoutParams = this.IsEnabledMessageCompanion.ToggleMessage.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        int i = (int) f;
        ((LinearLayout.LayoutParams) layoutParams).topMargin = i;
        ViewGroup.LayoutParams layoutParams2 = this.IsEnabledMessageCompanion.ColorUtilsCompanion.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "");
        ((LinearLayout.LayoutParams) layoutParams2).topMargin = i;
    }

    public final void setDividerHeight(float f) {
        this.dividerHeight = f;
        ViewGroup.LayoutParams layoutParams = this.IsEnabledMessageCompanion.ToggleMessage.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        int i = (int) f;
        ((LinearLayout.LayoutParams) layoutParams).height = i;
        ViewGroup.LayoutParams layoutParams2 = this.IsEnabledMessageCompanion.ColorUtilsCompanion.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "");
        ((LinearLayout.LayoutParams) layoutParams2).height = i;
    }

    public final void setValueMarginTop(float f) {
        this.valueMarginTop = f;
        ViewGroup.LayoutParams layoutParams = this.IsEnabledMessageCompanion.WakelockPlusApi.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        ((LinearLayout.LayoutParams) layoutParams).topMargin = (int) f;
    }

    public final void setMessageMarginTop(float f) {
        this.messageMarginTop = f;
        ViewGroup.LayoutParams layoutParams = this.IsEnabledMessageCompanion.IsEnabledMessage.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        ((LinearLayout.LayoutParams) layoutParams).topMargin = (int) f;
    }

    public final void setActionsMarginTop(float f) {
        this.actionsMarginTop = f;
        ViewGroup.LayoutParams layoutParams = this.IsEnabledMessageCompanion.ColorUtils.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        ((LinearLayout.LayoutParams) layoutParams).topMargin = (int) f;
    }

    public final void setActionsMarginBottom(float f) {
        this.actionsMarginBottom = f;
        ViewGroup.LayoutParams layoutParams = this.IsEnabledMessageCompanion.ColorUtils.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        ((LinearLayout.LayoutParams) layoutParams).bottomMargin = (int) f;
    }

    public final void setClearValueIcon(Drawable drawable) {
        this.clearValueIcon = drawable;
        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.setImageDrawable(drawable);
    }

    public final void setClearValueIconColor(int i) {
        this.clearValueIconColor = i;
        AppCompatImageView appCompatImageView = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
        ImageViewExtensionsKt.IsEnabledMessage(appCompatImageView, i);
    }

    public final void setSymbolColor(int i) {
        this.symbolColor = i;
        this.IsEnabledMessageCompanion.FlutterError.setTextColor(i);
    }

    public final void setTitleColor(int i) {
        this.titleColor = i;
        this.IsEnabledMessageCompanion.ToggleMessageCompanion.setTextColor(i);
    }

    private final void ColorUtils() {
        GradientDrawable gradientDrawableColorUtilsCompanion = UtilsKt.ColorUtilsCompanion(this.actionBorderRadius, this.actionBackgroundColor, null, null, 51);
        GradientDrawable gradientDrawableColorUtilsCompanion2 = UtilsKt.ColorUtilsCompanion(this.actionBorderRadius, this.actionBackgroundColorPressed, null, null, 51);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_hovered}, gradientDrawableColorUtilsCompanion2);
        stateListDrawable.addState(new int[0], gradientDrawableColorUtilsCompanion);
        this.WakelockPlusApiCompanioncodec2 = stateListDrawable;
    }

    private final void Messages_gKt() {
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new ColorStateList(new int[][]{new int[]{android.R.attr.state_hovered}, new int[0]}, new int[]{this.actionTextColorPressed, this.actionTextColor});
    }

    public final void ColorUtilsCompanion() {
        this.IsEnabledMessageCompanion.IsEnabledMessage.setTextColor(this.infoMessageColor);
        this.IsEnabledMessageCompanion.WakelockPlusApiCompanion.setTextColor(this.valueColor);
        this.IsEnabledMessageCompanion.FlutterError.setTextColor(-16777216);
    }

    @Override // com.xpinc.soma.textfield.watcher.QuantityValueWatcher.ValuesListener
    public final void IsEnabledMessageCompanion(double d) {
        ((QuantityValueWatcher) this.ToggleMessageCompanion.getValue()).WakelockPlusApiCompanionExternalSyntheticLambda1 = false;
        ((QuantityValueWatcher) this.ToggleMessageCompanion.getValue()).WakelockPlusApiCodec = 1200L;
        NumberFormatterWatcher numberFormatterWatcher = this.IsEnabledMessageCompanion.WakelockPlusApiCompanion.ColorUtilsCompanion;
        if ((numberFormatterWatcher != null ? numberFormatterWatcher.ColorUtils(String.valueOf(numberFormatterWatcher.ColorUtilsCompanion.getText())) : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) != d) {
            NumberFormatterWatcher numberFormatterWatcher2 = this.IsEnabledMessageCompanion.WakelockPlusApiCompanion.ColorUtilsCompanion;
            if (numberFormatterWatcher2 != null) {
                numberFormatterWatcher2.IsEnabledMessage(d);
            }
            final SomaCurrencyEditText somaCurrencyEditText = this.IsEnabledMessageCompanion.WakelockPlusApiCompanion;
            somaCurrencyEditText.ColorUtilsCompanion();
            for (final WatcherHandler watcherHandler : CollectionsKt.sortedWith(CollectionsKt.sortedWith(somaCurrencyEditText.IsEnabledMessageCompanion, new Comparator() { // from class: com.xpinc.soma.textfield.SomaCurrencyEditText$triggerDebouncedWatchers$$inlined$sortedBy$1
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(((WatcherHandler) t).IsEnabledMessage().IsEnabledMessage), Integer.valueOf(((WatcherHandler) t2).IsEnabledMessage().IsEnabledMessage));
                }
            }), new Comparator() { // from class: com.xpinc.soma.textfield.SomaCurrencyEditText$triggerDebouncedWatchers$$inlined$sortedBy$2
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Long.valueOf(((WatcherHandler) t).getWakelockPlusApiCodec()), Long.valueOf(((WatcherHandler) t2).getWakelockPlusApiCodec()));
                }
            })) {
                SomaCurrencyEditText$generalWatcher$1 somaCurrencyEditText$generalWatcher$1 = somaCurrencyEditText.IsEnabledMessage;
                Function0 function0 = new Function0() { // from class: com.xpinc.soma.textfield.SomaCurrencyEditText$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SomaCurrencyEditText.ColorUtils(watcherHandler, somaCurrencyEditText);
                    }
                };
                somaCurrencyEditText.removeTextChangedListener(somaCurrencyEditText$generalWatcher$1);
                function0.invoke();
                somaCurrencyEditText.addTextChangedListener(somaCurrencyEditText$generalWatcher$1);
                somaCurrencyEditText.IsEnabledMessageCompanion(watcherHandler, false);
            }
        }
    }

    @Override // com.xpinc.soma.textfield.watcher.QuantityValueWatcher.ValuesListener
    public final void IsEnabledMessageCompanion() {
        ((QuantityValueWatcher) this.ToggleMessageCompanion.getValue()).WakelockPlusApiCompanionExternalSyntheticLambda1 = false;
    }

    @Override // com.xpinc.soma.textfield.watcher.QuantityValueWatcher.ValuesListener
    public final void FlutterError(String p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        this.WakelockPlusApi.removeCallbacks(this.ToggleMessage);
        IsEnabledMessage(p0);
        this.IsEnabledMessageCompanion.IsEnabledMessage.setTextColor(this.infoMessageColor);
        this.WakelockPlusApi.postDelayed(this.ToggleMessage, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
    }

    @Override // com.xpinc.soma.textfield.watcher.MinMaxValueWatcher.ErrorListener
    public final void ColorUtilsCompanion(String p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        Function3<? super Double, ? super Double, ? super Double, Boolean> function3 = this.customValidation;
        boolean zBooleanValue = true;
        if (function3 != null) {
            NumberFormatterWatcher numberFormatterWatcher = this.IsEnabledMessageCompanion.WakelockPlusApiCompanion.ColorUtilsCompanion;
            zBooleanValue = true ^ function3.invoke(Double.valueOf(numberFormatterWatcher != null ? numberFormatterWatcher.ColorUtils(String.valueOf(numberFormatterWatcher.ColorUtilsCompanion.getText())) : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE), Double.valueOf(((MinMaxValueWatcher) this.Messages_gKt.getValue()).IsEnabledMessage), Double.valueOf(((MinMaxValueWatcher) this.Messages_gKt.getValue()).FlutterError)).booleanValue();
        }
        if (zBooleanValue) {
            this.messageError = p0;
            IsEnabledMessage(p0);
            IsEnabledMessage();
        } else {
            this.IsEnabledMessageCompanion.IsEnabledMessage.setText("");
            this.IsEnabledMessageCompanion.IsEnabledMessage.setVisibility(4);
            ColorUtilsCompanion();
        }
        Function1<? super Boolean, Unit> function1 = this.validateListener;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(zBooleanValue));
        }
    }

    private void IsEnabledMessage(String p0) {
        this.IsEnabledMessageCompanion.IsEnabledMessage.setText(p0);
        this.IsEnabledMessageCompanion.IsEnabledMessage.setVisibility(0);
        this.IsEnabledMessageCompanion.IsEnabledMessage.setTextColor(this.messageColor);
    }

    private final void IsEnabledMessage() {
        this.IsEnabledMessageCompanion.IsEnabledMessage.setTextColor(this.errorColor);
        this.IsEnabledMessageCompanion.WakelockPlusApiCompanion.setTextColor(this.errorColor);
        this.IsEnabledMessageCompanion.FlutterError.setTextColor(this.errorColor);
    }

    @Override // com.xpinc.soma.textfield.watcher.MinMaxValueWatcher.ErrorListener
    public final void FlutterError() {
        this.IsEnabledMessageCompanion.IsEnabledMessage.setText("");
        this.IsEnabledMessageCompanion.IsEnabledMessage.setVisibility(4);
        ColorUtilsCompanion();
        Function3<? super Double, ? super Double, ? super Double, Boolean> function3 = this.customValidation;
        double dColorUtils = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        boolean zBooleanValue = true;
        if (function3 != null) {
            NumberFormatterWatcher numberFormatterWatcher = this.IsEnabledMessageCompanion.WakelockPlusApiCompanion.ColorUtilsCompanion;
            if (numberFormatterWatcher != null) {
                dColorUtils = numberFormatterWatcher.ColorUtils(String.valueOf(numberFormatterWatcher.ColorUtilsCompanion.getText()));
            }
            zBooleanValue = true ^ function3.invoke(Double.valueOf(dColorUtils), Double.valueOf(((MinMaxValueWatcher) this.Messages_gKt.getValue()).IsEnabledMessage), Double.valueOf(((MinMaxValueWatcher) this.Messages_gKt.getValue()).FlutterError)).booleanValue();
        } else {
            NumberFormatterWatcher numberFormatterWatcher2 = this.IsEnabledMessageCompanion.WakelockPlusApiCompanion.ColorUtilsCompanion;
            if ((numberFormatterWatcher2 != null ? numberFormatterWatcher2.ColorUtils(String.valueOf(numberFormatterWatcher2.ColorUtilsCompanion.getText())) : 0.0d) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                zBooleanValue = false;
            }
        }
        Function1<? super Boolean, Unit> function1 = this.validateListener;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(zBooleanValue));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void setup$default(SomaInputTransaction somaInputTransaction, Options options, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = null;
        }
        somaInputTransaction.setup(options, function1);
    }

    @Deprecated(message = "This fun will be removed son", replaceWith = @ReplaceWith(expression = "Please set the value on the clearValueIcon attribute instead", imports = {}))
    public final void setClearIcon(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "");
        setClearValueIcon(drawable);
    }

    public final void setValue(double value) {
        this.IsEnabledMessageCompanion.WakelockPlusApiCompanion.setText(String.valueOf(value));
    }

    public final void setValue(int value) {
        this.IsEnabledMessageCompanion.WakelockPlusApiCompanion.setText(String.valueOf(value));
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001B»\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eR\u0018\u0010!\u001a\u0004\u0018\u00010\u00028\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010$\u001a\u0004\u0018\u00010\u00048\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010'\u001a\u0004\u0018\u00010\u00068\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010*\u001a\u0004\u0018\u00010\b8\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010+\u001a\u0004\u0018\u00010\b8\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b+\u0010)R\u0018\u0010-\u001a\u0004\u0018\u00010\u000b8\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b$\u0010,R\u0018\u0010\"\u001a\u0004\u0018\u00010\u000b8\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b.\u0010,R\u0018\u0010%\u001a\u0004\u0018\u00010\u000b8\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b/\u0010,R\u0018\u0010/\u001a\u0004\u0018\u00010\u00028\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b-\u0010 R\u0018\u0010.\u001a\u0004\u0018\u00010\u00028\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b!\u0010 R\u0018\u00101\u001a\u0004\u0018\u00010\b8\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b0\u0010)R\u0018\u0010(\u001a\u0004\u0018\u00010\b8\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b'\u0010)R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00068\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b1\u0010&R\u0018\u00102\u001a\u0004\u0018\u00010\u00028\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b*\u0010 R\u0018\u00100\u001a\u0004\u0018\u00010\u00028\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b2\u0010 "}, d2 = {"Lcom/xpinc/soma/inputtransaction/SomaInputTransaction$Options;", "", "", "p0", "Lcom/xpinc/soma/textfield/watcher/RoundType;", "p1", "", "p2", "", "p3", "p4", "Lcom/xpinc/soma/inputtransaction/SomaInputTransaction$ValueError;", "p5", "p6", "p7", "p8", "p9", "p10", "p11", "p12", "p13", "p14", "<init>", "(Ljava/lang/Integer;Lcom/xpinc/soma/textfield/watcher/RoundType;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Lcom/xpinc/soma/inputtransaction/SomaInputTransaction$ValueError;Lcom/xpinc/soma/inputtransaction/SomaInputTransaction$ValueError;Lcom/xpinc/soma/inputtransaction/SomaInputTransaction$ValueError;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ArtificialStackFrames", "Ljava/lang/Integer;", "IsEnabledMessage", "ToggleMessageCompanion", "Lcom/xpinc/soma/textfield/watcher/RoundType;", "ColorUtilsCompanion", "WakelockPlusApiCompanion", "Ljava/lang/String;", "FlutterError", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Ljava/lang/Double;", "IsEnabledMessageCompanion", "ColorUtils", "Lcom/xpinc/soma/inputtransaction/SomaInputTransaction$ValueError;", "Messages_gKt", "WakelockPlusApi", "ToggleMessage", "WakelockPlusApiCompanioncodec2", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCodec"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Options {

        /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
        Integer IsEnabledMessage;
        Double ColorUtils;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        ValueError Messages_gKt;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        Double WakelockPlusApiCompanionExternalSyntheticLambda1;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        Integer WakelockPlusApi;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        Integer WakelockPlusApiCodec;

        /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
        Integer ToggleMessage;

        /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
        ValueError WakelockPlusApiCompanion;

        /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
        RoundType ColorUtilsCompanion;

        /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
        ValueError ToggleMessageCompanion;

        /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
        Integer WakelockPlusApiCompanioncodec2;

        /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
        String FlutterError;

        /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
        String ArtificialStackFrames;

        /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
        Double IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
        Double WakelockPlusApiCompanionExternalSyntheticLambda0;

        private Options(Integer num, RoundType roundType, String str, Double d, Double d2, ValueError valueError, ValueError valueError2, ValueError valueError3, Integer num2, Integer num3, Double d3, Double d4, String str2, Integer num4, Integer num5) {
            this.IsEnabledMessage = num;
            this.ColorUtilsCompanion = roundType;
            this.FlutterError = str;
            this.IsEnabledMessageCompanion = d;
            this.ColorUtils = d2;
            this.Messages_gKt = valueError;
            this.ToggleMessageCompanion = valueError2;
            this.WakelockPlusApiCompanion = valueError3;
            this.ToggleMessage = num2;
            this.WakelockPlusApi = num3;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = d3;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = d4;
            this.ArtificialStackFrames = str2;
            this.WakelockPlusApiCodec = num4;
            this.WakelockPlusApiCompanioncodec2 = num5;
        }

        public /* synthetic */ Options(Integer num, RoundType roundType, String str, Double d, Double d2, ValueError valueError, ValueError valueError2, ValueError valueError3, Integer num2, Integer num3, Double d3, Double d4, String str2, Integer num4, Integer num5, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : roundType, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : d, (i & 16) != 0 ? null : d2, (i & 32) != 0 ? null : valueError, (i & 64) != 0 ? null : valueError2, (i & 128) != 0 ? null : valueError3, (i & 256) != 0 ? null : num2, (i & 512) != 0 ? null : num3, (i & 1024) != 0 ? null : d3, (i & 2048) != 0 ? null : d4, (i & 4096) != 0 ? null : str2, (i & 8192) != 0 ? null : num4, (i & 16384) == 0 ? num5 : null);
        }

        public final String toString() {
            Integer num = this.IsEnabledMessage;
            RoundType roundType = this.ColorUtilsCompanion;
            String str = this.FlutterError;
            Double d = this.IsEnabledMessageCompanion;
            Double d2 = this.ColorUtils;
            ValueError valueError = this.Messages_gKt;
            ValueError valueError2 = this.ToggleMessageCompanion;
            ValueError valueError3 = this.WakelockPlusApiCompanion;
            Integer num2 = this.ToggleMessage;
            Integer num3 = this.WakelockPlusApi;
            Double d3 = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            Double d4 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            String str2 = this.ArtificialStackFrames;
            Integer num4 = this.WakelockPlusApiCodec;
            Integer num5 = this.WakelockPlusApiCompanioncodec2;
            StringBuilder sb = new StringBuilder("Options(IsEnabledMessage=");
            sb.append(num);
            sb.append(", ColorUtilsCompanion=");
            sb.append(roundType);
            sb.append(", FlutterError=");
            sb.append(str);
            sb.append(", IsEnabledMessageCompanion=");
            sb.append(d);
            sb.append(", ColorUtils=");
            sb.append(d2);
            sb.append(", Messages_gKt=");
            sb.append(valueError);
            sb.append(", ToggleMessageCompanion=");
            sb.append(valueError2);
            sb.append(", WakelockPlusApiCompanion=");
            sb.append(valueError3);
            sb.append(", ToggleMessage=");
            sb.append(num2);
            sb.append(", WakelockPlusApi=");
            sb.append(num3);
            sb.append(", WakelockPlusApiCompanionExternalSyntheticLambda0=");
            sb.append(d3);
            sb.append(", WakelockPlusApiCompanionExternalSyntheticLambda1=");
            sb.append(d4);
            sb.append(", ArtificialStackFrames=");
            sb.append(str2);
            sb.append(", WakelockPlusApiCodec=");
            sb.append(num4);
            sb.append(", WakelockPlusApiCompanioncodec2=");
            sb.append(num5);
            sb.append(")");
            return sb.toString();
        }

        public final int hashCode() {
            Integer num = this.IsEnabledMessage;
            int iHashCode = num == null ? 0 : num.hashCode();
            RoundType roundType = this.ColorUtilsCompanion;
            int iHashCode2 = roundType == null ? 0 : roundType.hashCode();
            String str = this.FlutterError;
            int iHashCode3 = str == null ? 0 : str.hashCode();
            Double d = this.IsEnabledMessageCompanion;
            int iHashCode4 = d == null ? 0 : d.hashCode();
            Double d2 = this.ColorUtils;
            int iHashCode5 = d2 == null ? 0 : d2.hashCode();
            ValueError valueError = this.Messages_gKt;
            int iHashCode6 = valueError == null ? 0 : valueError.hashCode();
            ValueError valueError2 = this.ToggleMessageCompanion;
            int iHashCode7 = valueError2 == null ? 0 : valueError2.hashCode();
            ValueError valueError3 = this.WakelockPlusApiCompanion;
            int iHashCode8 = valueError3 == null ? 0 : valueError3.hashCode();
            Integer num2 = this.ToggleMessage;
            int iHashCode9 = num2 == null ? 0 : num2.hashCode();
            Integer num3 = this.WakelockPlusApi;
            int iHashCode10 = num3 == null ? 0 : num3.hashCode();
            Double d3 = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            int iHashCode11 = d3 == null ? 0 : d3.hashCode();
            Double d4 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            int iHashCode12 = d4 == null ? 0 : d4.hashCode();
            String str2 = this.ArtificialStackFrames;
            int iHashCode13 = str2 == null ? 0 : str2.hashCode();
            Integer num4 = this.WakelockPlusApiCodec;
            int iHashCode14 = num4 == null ? 0 : num4.hashCode();
            Integer num5 = this.WakelockPlusApiCompanioncodec2;
            return (((((((((((((((((((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iHashCode8) * 31) + iHashCode9) * 31) + iHashCode10) * 31) + iHashCode11) * 31) + iHashCode12) * 31) + iHashCode13) * 31) + iHashCode14) * 31) + (num5 != null ? num5.hashCode() : 0);
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof Options)) {
                return false;
            }
            Options options = (Options) p0;
            return Intrinsics.areEqual(this.IsEnabledMessage, options.IsEnabledMessage) && this.ColorUtilsCompanion == options.ColorUtilsCompanion && Intrinsics.areEqual(this.FlutterError, options.FlutterError) && Intrinsics.areEqual((Object) this.IsEnabledMessageCompanion, (Object) options.IsEnabledMessageCompanion) && Intrinsics.areEqual((Object) this.ColorUtils, (Object) options.ColorUtils) && Intrinsics.areEqual(this.Messages_gKt, options.Messages_gKt) && Intrinsics.areEqual(this.ToggleMessageCompanion, options.ToggleMessageCompanion) && Intrinsics.areEqual(this.WakelockPlusApiCompanion, options.WakelockPlusApiCompanion) && Intrinsics.areEqual(this.ToggleMessage, options.ToggleMessage) && Intrinsics.areEqual(this.WakelockPlusApi, options.WakelockPlusApi) && Intrinsics.areEqual((Object) this.WakelockPlusApiCompanionExternalSyntheticLambda0, (Object) options.WakelockPlusApiCompanionExternalSyntheticLambda0) && Intrinsics.areEqual((Object) this.WakelockPlusApiCompanionExternalSyntheticLambda1, (Object) options.WakelockPlusApiCompanionExternalSyntheticLambda1) && Intrinsics.areEqual(this.ArtificialStackFrames, options.ArtificialStackFrames) && Intrinsics.areEqual(this.WakelockPlusApiCodec, options.WakelockPlusApiCodec) && Intrinsics.areEqual(this.WakelockPlusApiCompanioncodec2, options.WakelockPlusApiCompanioncodec2);
        }

        public Options() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
        }
    }

    public static /* synthetic */ MinMaxValueWatcher IsEnabledMessageCompanion(SomaInputTransaction somaInputTransaction) {
        Intrinsics.checkNotNullParameter(somaInputTransaction, "");
        MinMaxValueWatcher minMaxValueWatcher = new MinMaxValueWatcher();
        minMaxValueWatcher.WakelockPlusApiCompanion = somaInputTransaction;
        return minMaxValueWatcher;
    }

    public static /* synthetic */ ClearValueWatcher IsEnabledMessage(SomaInputTransaction somaInputTransaction) {
        Intrinsics.checkNotNullParameter(somaInputTransaction, "");
        AppCompatImageView appCompatImageView = somaInputTransaction.IsEnabledMessageCompanion.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
        return new ClearValueWatcher(appCompatImageView, somaInputTransaction);
    }

    public static /* synthetic */ Unit IsEnabledMessage(SomaInputTransaction somaInputTransaction, Action action, View view) {
        Intrinsics.checkNotNullParameter(somaInputTransaction, "");
        Intrinsics.checkNotNullParameter(action, "");
        Intrinsics.checkNotNullParameter(view, "");
        ((QuantityValueWatcher) somaInputTransaction.ToggleMessageCompanion.getValue()).WakelockPlusApiCodec = 500L;
        ((QuantityValueWatcher) somaInputTransaction.ToggleMessageCompanion.getValue()).WakelockPlusApiCompanionExternalSyntheticLambda1 = false;
        switch (WhenMappings.$EnumSwitchMapping$0[action.getOperation().ordinal()]) {
            case 1:
                SomaCurrencyEditText somaCurrencyEditText = somaInputTransaction.IsEnabledMessageCompanion.WakelockPlusApiCompanion;
                double value = action.getValue();
                NumberFormatterWatcher numberFormatterWatcher = somaCurrencyEditText.ColorUtilsCompanion;
                if (numberFormatterWatcher != null) {
                    numberFormatterWatcher.IsEnabledMessageCompanion(value);
                }
                break;
            case 2:
                SomaCurrencyEditText somaCurrencyEditText2 = somaInputTransaction.IsEnabledMessageCompanion.WakelockPlusApiCompanion;
                double value2 = action.getValue();
                NumberFormatterWatcher numberFormatterWatcher2 = somaCurrencyEditText2.ColorUtilsCompanion;
                if (numberFormatterWatcher2 != null) {
                    numberFormatterWatcher2.ColorUtils(value2);
                }
                break;
            case 3:
                SomaCurrencyEditText somaCurrencyEditText3 = somaInputTransaction.IsEnabledMessageCompanion.WakelockPlusApiCompanion;
                double value3 = action.getValue();
                NumberFormatterWatcher numberFormatterWatcher3 = somaCurrencyEditText3.ColorUtilsCompanion;
                if (numberFormatterWatcher3 != null) {
                    numberFormatterWatcher3.FlutterError(value3);
                }
                break;
            case 4:
                SomaCurrencyEditText somaCurrencyEditText4 = somaInputTransaction.IsEnabledMessageCompanion.WakelockPlusApiCompanion;
                double value4 = action.getValue();
                NumberFormatterWatcher numberFormatterWatcher4 = somaCurrencyEditText4.ColorUtilsCompanion;
                if (numberFormatterWatcher4 != null) {
                    numberFormatterWatcher4.IsEnabledMessage(value4);
                }
                break;
            case 5:
                ((QuantityValueWatcher) somaInputTransaction.ToggleMessageCompanion.getValue()).WakelockPlusApiCompanionExternalSyntheticLambda1 = true;
                SomaCurrencyEditText somaCurrencyEditText5 = somaInputTransaction.IsEnabledMessageCompanion.WakelockPlusApiCompanion;
                double value5 = action.getValue();
                NumberFormatterWatcher numberFormatterWatcher5 = somaCurrencyEditText5.ColorUtilsCompanion;
                if (numberFormatterWatcher5 != null) {
                    numberFormatterWatcher5.IsEnabledMessage(value5);
                }
                break;
            case 6:
                LinearLayout linearLayout = somaInputTransaction.IsEnabledMessageCompanion.Messages_gKt;
                Intrinsics.checkNotNullExpressionValue(linearLayout, "");
                LinearLayout linearLayout2 = linearLayout;
                int childCount = linearLayout2.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = linearLayout2.getChildAt(i);
                    Intrinsics.checkExpressionValueIsNotNull(childAt, "");
                    childAt.setSelected(false);
                }
                view.setSelected(true);
                SomaCurrencyEditText somaCurrencyEditText6 = somaInputTransaction.IsEnabledMessageCompanion.WakelockPlusApiCompanion;
                double value6 = action.getValue();
                NumberFormatterWatcher numberFormatterWatcher6 = somaCurrencyEditText6.ColorUtilsCompanion;
                if (numberFormatterWatcher6 != null) {
                    numberFormatterWatcher6.IsEnabledMessage(value6);
                }
                break;
            default:
                Reflection.getOrCreateKotlinClass(somaInputTransaction.getClass()).getSimpleName();
                break;
        }
        Function1<? super Action, Unit> function1 = somaInputTransaction.actionListener;
        if (function1 != null) {
            function1.invoke(action);
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void ColorUtilsCompanion(SomaInputTransaction somaInputTransaction, View view) {
        Callback.onClick_enter(view);
        try {
            Intrinsics.checkNotNullParameter(somaInputTransaction, "");
            somaInputTransaction.IsEnabledMessageCompanion.IsEnabledMessageCompanion.performHapticFeedback(3);
            somaInputTransaction.WakelockPlusApi.removeCallbacks(somaInputTransaction.ToggleMessage);
            somaInputTransaction.IsEnabledMessageCompanion.WakelockPlusApiCompanion.setText(AdkSettings.PLATFORM_TYPE_MOBILE);
        } finally {
            Callback.onClick_exit();
        }
    }

    public static /* synthetic */ QuantityValueWatcher ColorUtils(SomaInputTransaction somaInputTransaction) {
        Intrinsics.checkNotNullParameter(somaInputTransaction, "");
        Resources resources = somaInputTransaction.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "");
        QuantityValueWatcher quantityValueWatcher = new QuantityValueWatcher(resources);
        quantityValueWatcher.Messages_gKt = somaInputTransaction;
        return quantityValueWatcher;
    }

    public static /* synthetic */ void ColorUtilsCompanion(SomaInputTransaction somaInputTransaction) {
        Intrinsics.checkNotNullParameter(somaInputTransaction, "");
        String str = somaInputTransaction.messageError;
        if (str == null || str.length() == 0) {
            somaInputTransaction.IsEnabledMessageCompanion.IsEnabledMessage.setText("");
            somaInputTransaction.IsEnabledMessageCompanion.IsEnabledMessage.setVisibility(4);
            somaInputTransaction.ColorUtilsCompanion();
        } else {
            String str2 = somaInputTransaction.messageError;
            somaInputTransaction.messageError = str2;
            somaInputTransaction.IsEnabledMessage(str2);
            somaInputTransaction.IsEnabledMessage();
        }
    }

    public final void setup(Options options, Function1<? super Boolean, Unit> block) {
        Double d;
        String str;
        Double d2;
        String str2;
        Double d3;
        String str3;
        Intrinsics.checkNotNullParameter(options, "");
        this.validateListener = block;
        ValueError valueError = options.ToggleMessageCompanion;
        if (valueError != null && (str3 = valueError.IsEnabledMessageCompanion) != null) {
            ((MinMaxValueWatcher) this.Messages_gKt.getValue()).WakelockPlusApi = str3;
        }
        ValueError valueError2 = options.ToggleMessageCompanion;
        if (valueError2 != null && (d3 = valueError2.FlutterError) != null) {
            double dDoubleValue = d3.doubleValue();
            MinMaxValueWatcher minMaxValueWatcher = (MinMaxValueWatcher) this.Messages_gKt.getValue();
            minMaxValueWatcher.IsEnabledMessage = dDoubleValue;
            minMaxValueWatcher.IsEnabledMessageCompanion = DoubleExtentionKt.FlutterError(Double.valueOf(dDoubleValue));
        }
        ValueError valueError3 = options.Messages_gKt;
        if (valueError3 != null && (str2 = valueError3.IsEnabledMessageCompanion) != null) {
            ((MinMaxValueWatcher) this.Messages_gKt.getValue()).Messages_gKt = str2;
        }
        ValueError valueError4 = options.Messages_gKt;
        if (valueError4 != null && (d2 = valueError4.FlutterError) != null) {
            double dDoubleValue2 = d2.doubleValue();
            MinMaxValueWatcher minMaxValueWatcher2 = (MinMaxValueWatcher) this.Messages_gKt.getValue();
            minMaxValueWatcher2.FlutterError = dDoubleValue2;
            minMaxValueWatcher2.ColorUtils = true;
            ((QuantityValueWatcher) this.ToggleMessageCompanion.getValue()).ToggleMessageCompanion = dDoubleValue2;
        }
        Double d4 = options.ColorUtils;
        if (d4 != null) {
            ((QuantityValueWatcher) this.ToggleMessageCompanion.getValue()).ToggleMessage = Double.valueOf(d4.doubleValue());
        }
        ValueError valueError5 = options.WakelockPlusApiCompanion;
        if (valueError5 != null && (str = valueError5.IsEnabledMessageCompanion) != null) {
            ((MinMaxValueWatcher) this.Messages_gKt.getValue()).ToggleMessageCompanion = str;
        }
        ValueError valueError6 = options.WakelockPlusApiCompanion;
        if (valueError6 != null && (d = valueError6.FlutterError) != null) {
            double dDoubleValue3 = d.doubleValue();
            MinMaxValueWatcher minMaxValueWatcher3 = (MinMaxValueWatcher) this.Messages_gKt.getValue();
            minMaxValueWatcher3.ColorUtilsCompanion = dDoubleValue3;
            minMaxValueWatcher3.ToggleMessage = DoubleExtentionKt.FlutterError(Double.valueOf(dDoubleValue3));
        }
        Integer num = options.ToggleMessage;
        if (num != null) {
            this.FlutterError.setMinimumFractionDigits(num.intValue());
        }
        Double d5 = options.WakelockPlusApiCompanionExternalSyntheticLambda0;
        if (d5 != null) {
            double dDoubleValue4 = d5.doubleValue();
            ((QuantityValueWatcher) this.ToggleMessageCompanion.getValue()).ColorUtils = dDoubleValue4;
            if (DoubleExtentionKt.IsEnabledMessageCompanion(dDoubleValue4)) {
                this.FlutterError.setMinimumFractionDigits(0);
            }
        }
        Double d6 = options.IsEnabledMessageCompanion;
        if (d6 != null) {
            ((QuantityValueWatcher) this.ToggleMessageCompanion.getValue()).ColorUtilsCompanion = d6.doubleValue();
        }
        RoundType roundType = options.ColorUtilsCompanion;
        if (roundType != null) {
            QuantityValueWatcher quantityValueWatcher = (QuantityValueWatcher) this.ToggleMessageCompanion.getValue();
            Intrinsics.checkNotNullParameter(roundType, "");
            quantityValueWatcher.WakelockPlusApiCompanion = roundType;
        }
        Integer num2 = options.IsEnabledMessage;
        if (num2 != null) {
            int iIntValue = num2.intValue();
            if (iIntValue == 0) {
                SomaCurrencyEditText somaCurrencyEditText = this.IsEnabledMessageCompanion.WakelockPlusApiCompanion;
                QuantityValueWatcher quantityValueWatcher2 = (QuantityValueWatcher) this.ToggleMessageCompanion.getValue();
                Intrinsics.checkNotNullParameter(quantityValueWatcher2, "");
                somaCurrencyEditText.IsEnabledMessageCompanion(quantityValueWatcher2);
                SomaCurrencyEditText.FlutterError(somaCurrencyEditText, quantityValueWatcher2);
                this.IsEnabledMessageCompanion.WakelockPlusApiCompanion.settFormat(0, 2);
            } else if (iIntValue == 1) {
                this.IsEnabledMessageCompanion.WakelockPlusApiCompanion.IsEnabledMessageCompanion((QuantityValueWatcher) this.ToggleMessageCompanion.getValue());
                this.IsEnabledMessageCompanion.WakelockPlusApiCompanion.settFormat(0, 2);
            } else if (iIntValue == 2) {
                this.IsEnabledMessageCompanion.WakelockPlusApiCompanion.IsEnabledMessageCompanion((QuantityValueWatcher) this.ToggleMessageCompanion.getValue());
                this.IsEnabledMessageCompanion.WakelockPlusApiCompanion.settFormat(0, 0);
            } else {
                this.IsEnabledMessageCompanion.WakelockPlusApiCompanion.IsEnabledMessageCompanion((QuantityValueWatcher) this.ToggleMessageCompanion.getValue());
                Integer num3 = options.WakelockPlusApi;
                if (num3 != null) {
                    this.IsEnabledMessageCompanion.WakelockPlusApiCompanion.settFormat(0, num3.intValue());
                }
            }
        }
        String str4 = options.FlutterError;
        if (str4 != null) {
            this.IsEnabledMessageCompanion.FlutterError.setText(str4);
        }
        Double d7 = options.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (d7 != null) {
            double dDoubleValue5 = d7.doubleValue();
            NumberFormatterWatcher numberFormatterWatcher = this.IsEnabledMessageCompanion.WakelockPlusApiCompanion.ColorUtilsCompanion;
            if (numberFormatterWatcher != null) {
                numberFormatterWatcher.IsEnabledMessage(dDoubleValue5);
            }
        }
        Integer num4 = options.WakelockPlusApiCodec;
        if (num4 != null) {
            this.infoMessageColor = num4.intValue();
        }
        String str5 = options.ArtificialStackFrames;
        if (str5 != null) {
            ((QuantityValueWatcher) this.ToggleMessageCompanion.getValue()).IsEnabledMessage = str5;
        }
        AppCompatTextView appCompatTextView = this.IsEnabledMessageCompanion.ToggleMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(appCompatTextView, "");
        appCompatTextView.setVisibility(options.WakelockPlusApiCompanioncodec2 == null ? 8 : 0);
        Integer num5 = options.WakelockPlusApiCompanioncodec2;
        if (num5 != null) {
            this.IsEnabledMessageCompanion.ToggleMessageCompanion.setText(getContext().getText(num5.intValue()));
        }
    }

    public final void setValueColor(int i) {
        this.valueColor = i;
    }

    public final void setValidateListener(Function1<? super Boolean, Unit> function1) {
        this.validateListener = function1;
    }

    public final void setSuccessMessageColor(int i) {
        this.successMessageColor = i;
    }

    public final void setMessageError(String str) {
        this.messageError = str;
    }

    public final void setMessageColor(int i) {
        this.messageColor = i;
    }

    public final void setLocale(Locale locale) {
        Intrinsics.checkNotNullParameter(locale, "");
        this.locale = locale;
    }

    public final void setInfoMessageColor(int i) {
        this.infoMessageColor = i;
    }

    public final void setIgnoreMaxValidation(boolean z) {
        this.ignoreMaxValidation = z;
    }

    public final void setHasScroll(boolean z) {
        this.hasScroll = z;
    }

    public final void setErrorColor(int i) {
        this.errorColor = i;
    }

    public final void setCustomValidation(Function3<? super Double, ? super Double, ? super Double, Boolean> function3) {
        this.customValidation = function3;
    }

    public final void setActionMargin(float f) {
        this.actionMargin = f;
    }

    public final void setActionListener(Function1<? super Action, Unit> function1) {
        this.actionListener = function1;
    }

    @Deprecated(message = "This fun will be removed son", replaceWith = @ReplaceWith(expression = "Please set the value on the actionListener attribute instead", imports = {}))
    public final void setActionClickListener(Function1<? super Action, Unit> actionListener) {
        Intrinsics.checkNotNullParameter(actionListener, "");
        this.actionListener = actionListener;
    }

    public final void setActionButtonStyle(int i) {
        this.actionButtonStyle = i;
    }

    public final float getValueMarginTop() {
        return this.valueMarginTop;
    }

    public final int getValueColor() {
        return this.valueColor;
    }

    public final Function1<Boolean, Unit> getValidateListener() {
        return this.validateListener;
    }

    public final int getTitleColor() {
        return this.titleColor;
    }

    public final int getSymbolTextStyle() {
        return this.symbolTextStyle;
    }

    public final int getSymbolColor() {
        return this.symbolColor;
    }

    public final int getSuccessMessageColor() {
        return this.successMessageColor;
    }

    public final float getMessageMarginTop() {
        return this.messageMarginTop;
    }

    public final String getMessageError() {
        return this.messageError;
    }

    public final int getMessageColor() {
        return this.messageColor;
    }

    public final Locale getLocale() {
        return this.locale;
    }

    public final int getInfoMessageColor() {
        return this.infoMessageColor;
    }

    public final boolean getIgnoreMaxValidation() {
        return this.ignoreMaxValidation;
    }

    public final boolean getHasScroll() {
        return this.hasScroll;
    }

    public final int getErrorColor() {
        return this.errorColor;
    }

    public final float getDividerMarginTop() {
        return this.dividerMarginTop;
    }

    public final float getDividerHeight() {
        return this.dividerHeight;
    }

    public final int getDividerColor() {
        return this.dividerColor;
    }

    public final Function3<Double, Double, Double, Boolean> getCustomValidation() {
        return this.customValidation;
    }

    public final int getClearValueIconColor() {
        return this.clearValueIconColor;
    }

    public final Drawable getClearValueIcon() {
        return this.clearValueIcon;
    }

    public final float getActionsMarginTop() {
        return this.actionsMarginTop;
    }

    public final float getActionsMarginBottom() {
        return this.actionsMarginBottom;
    }

    public final int getActionTextStyle() {
        return this.actionTextStyle;
    }

    public final int getActionTextColorPressed() {
        return this.actionTextColorPressed;
    }

    public final int getActionTextColor() {
        return this.actionTextColor;
    }

    public final float getActionMargin() {
        return this.actionMargin;
    }

    public final Function1<Action, Unit> getActionListener() {
        return this.actionListener;
    }

    public final float getActionHeight() {
        return this.actionHeight;
    }

    public final int getActionButtonStyle() {
        return this.actionButtonStyle;
    }

    public final float getActionBorderRadius() {
        return this.actionBorderRadius;
    }

    public final int getActionBackgroundColorPressed() {
        return this.actionBackgroundColorPressed;
    }

    public final int getActionBackgroundColor() {
        return this.actionBackgroundColor;
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\f8\u0007¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\t8\u0007¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lcom/xpinc/soma/inputtransaction/SomaInputTransaction$ValueError;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "", "ColorUtils", "Ljava/lang/Double;", "FlutterError", "Ljava/lang/String;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ValueError {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        final Double FlutterError;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        final String IsEnabledMessageCompanion;

        public final String toString() {
            Double d = this.FlutterError;
            String str = this.IsEnabledMessageCompanion;
            StringBuilder sb = new StringBuilder("ValueError(FlutterError=");
            sb.append(d);
            sb.append(", IsEnabledMessageCompanion=");
            sb.append(str);
            sb.append(")");
            return sb.toString();
        }

        public final int hashCode() {
            Double d = this.FlutterError;
            int iHashCode = d == null ? 0 : d.hashCode();
            String str = this.IsEnabledMessageCompanion;
            return (iHashCode * 31) + (str != null ? str.hashCode() : 0);
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof ValueError)) {
                return false;
            }
            ValueError valueError = (ValueError) p0;
            return Intrinsics.areEqual((Object) this.FlutterError, (Object) valueError.FlutterError) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, valueError.IsEnabledMessageCompanion);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaInputTransaction(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaInputTransaction(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Action.Operation.values().length];
            try {
                iArr[Action.Operation.PLUS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Action.Operation.MINUS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Action.Operation.DIVIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Action.Operation.REPLACE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Action.Operation.REPLACELIMITEDBY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Action.Operation.SELECT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaInputTransaction(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
