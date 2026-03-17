package com.appsamurai.storyly.verticalfeed.core;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.net.UrlQuerySanitizer;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.provider.FontRequest;
import androidx.emoji2.text.EmojiCompat;
import androidx.emoji2.text.FontRequestEmojiCompatConfig;
import androidx.fragment.app.FragmentActivity;
import com.appsamurai.storyly.PlayMode;
import com.appsamurai.storyly.R;
import com.appsamurai.storyly.Story;
import com.appsamurai.storyly.StoryComponent;
import com.appsamurai.storyly.StoryGroup;
import com.appsamurai.storyly.StoryGroupListOrientation;
import com.appsamurai.storyly.ad.StorylyAdViewProvider;
import com.appsamurai.storyly.analytics.StorylyEvent;
import com.appsamurai.storyly.data.i0;
import com.appsamurai.storyly.data.m0;
import com.appsamurai.storyly.data.managers.product.STRCart;
import com.appsamurai.storyly.data.managers.product.STRCartEventResult;
import com.appsamurai.storyly.data.managers.product.STRCartItem;
import com.appsamurai.storyly.data.managers.product.STRProductInformation;
import com.appsamurai.storyly.data.managers.product.STRProductItem;
import com.appsamurai.storyly.data.managers.product.STRWishlistEventResult;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.appsamurai.storyly.storylylist.g0;
import com.appsamurai.storyly.storylypresenter.StorylyDialogFragment;
import com.appsamurai.storyly.verticalfeed.StorylyVerticalFeedInit;
import com.appsamurai.storyly.verticalfeed.StorylyVerticalFeedView;
import com.appsamurai.storyly.verticalfeed.VFPlayMode;
import com.appsamurai.storyly.verticalfeed.core.STRVerticalFeedView;
import com.appsamurai.storyly.verticalfeed.listener.StorylyVerticalFeedListener;
import com.appsamurai.storyly.verticalfeed.listener.StorylyVerticalFeedProductListener;
import com.appsamurai.storyly.verticalfeed.reelslist.ReelsListRecyclerView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Ú\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u00002\u00020\u0001:\u0004ð\u0001ñ\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\fJ\u000f\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\fJ;\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00132\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001a\u001a\u00020\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ5\u0010#\u001a\u00020\n2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\nH\u0002¢\u0006\u0004\b%\u0010\fJ'\u0010'\u001a\u00020\n2\u0006\u0010&\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\n2\u0006\u0010)\u001a\u00020\u0006H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\nH\u0002¢\u0006\u0004\b,\u0010\fJK\u00104\u001a\u00020\n2\u0006\u0010-\u001a\u00020\u00062\u0010\b\u0002\u0010.\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c2\n\b\u0002\u00100\u001a\u0004\u0018\u00010/2\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u00103\u001a\u000202H\u0002¢\u0006\u0004\b4\u00105J5\u0010>\u001a\u00020\n2\u0006\u00107\u001a\u0002062\b\u00109\u001a\u0004\u0018\u0001082\b\u0010;\u001a\u0004\u0018\u00010:2\b\u0010=\u001a\u0004\u0018\u00010<H\u0002¢\u0006\u0004\b>\u0010?JY\u0010H\u001a\u00020\n2\u0006\u00107\u001a\u0002062\u0016\u0010B\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010A\u0012\u0004\u0012\u00020\n\u0018\u00010@2\u0014\u0010D\u001a\u0010\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020\n\u0018\u00010@2\b\u0010E\u001a\u0004\u0018\u00010A2\b\u0010G\u001a\u0004\u0018\u00010FH\u0002¢\u0006\u0004\bH\u0010IJ\u0017\u0010L\u001a\u00020\n2\u0006\u0010K\u001a\u00020JH\u0002¢\u0006\u0004\bL\u0010MJ1\u0010Q\u001a\u0002022\u0006\u0010N\u001a\u00020J2\b\u0010O\u001a\u0004\u0018\u00010J2\u0006\u00100\u001a\u00020/2\u0006\u0010P\u001a\u000202H\u0002¢\u0006\u0004\bQ\u0010RJ/\u0010W\u001a\u00020\n2\u0006\u0010S\u001a\u00020\u00062\u0006\u0010T\u001a\u00020\u00062\u0006\u0010U\u001a\u00020\u00062\u0006\u0010V\u001a\u00020\u0006H\u0014¢\u0006\u0004\bW\u0010XJ\u000f\u0010Y\u001a\u00020\nH\u0014¢\u0006\u0004\bY\u0010\fJ\u0017\u0010[\u001a\u00020\n2\u0006\u0010Z\u001a\u000202H\u0016¢\u0006\u0004\b[\u0010\\J\u0011\u0010^\u001a\u0004\u0018\u00010]H\u0014¢\u0006\u0004\b^\u0010_J\u0019\u0010a\u001a\u00020\n2\b\u0010`\u001a\u0004\u0018\u00010]H\u0014¢\u0006\u0004\ba\u0010bJ\u0019\u0010c\u001a\u00020\n2\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\bc\u0010dJ\u0019\u0010e\u001a\u00020\n2\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\be\u0010dJ\u0019\u0010f\u001a\u00020\n2\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\bf\u0010dJ\r\u0010g\u001a\u00020\n¢\u0006\u0004\bg\u0010\fJ+\u0010Q\u001a\u0002022\u0006\u0010h\u001a\u00020J2\n\b\u0002\u0010i\u001a\u0004\u0018\u00010J2\b\b\u0002\u00100\u001a\u00020/¢\u0006\u0004\bQ\u0010jJ\u0015\u0010Q\u001a\u0002022\u0006\u0010l\u001a\u00020k¢\u0006\u0004\bQ\u0010mJ\u0015\u0010p\u001a\u00020\n2\u0006\u0010o\u001a\u00020n¢\u0006\u0004\bp\u0010qJ\r\u0010r\u001a\u00020\n¢\u0006\u0004\br\u0010\fJ\r\u0010s\u001a\u00020\n¢\u0006\u0004\bs\u0010\fJ\r\u0010t\u001a\u00020\n¢\u0006\u0004\bt\u0010\fJ\u001b\u0010w\u001a\u00020\n2\f\u0010v\u001a\b\u0012\u0004\u0012\u00020u0\u001c¢\u0006\u0004\bw\u0010xJ\u0015\u0010y\u001a\u00020\n2\u0006\u0010E\u001a\u00020A¢\u0006\u0004\by\u0010zJ\u001b\u0010{\u001a\u00020\n2\f\u0010v\u001a\b\u0012\u0004\u0012\u00020u0\u001c¢\u0006\u0004\b{\u0010xJ\u0015\u0010}\u001a\u00020\n2\u0006\u0010|\u001a\u00020J¢\u0006\u0004\b}\u0010MJ\u000f\u0010~\u001a\u00020\nH\u0014¢\u0006\u0004\b~\u0010\fR3\u0010\u0087\u0001\u001a\u00020\u007f2\u0007\u0010\u0080\u0001\u001a\u00020\u007f8G@GX\u0086\u008e\u0002¢\u0006\u0018\n\u0006\b\u0081\u0001\u0010\u0082\u0001\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001\"\u0006\b\u0085\u0001\u0010\u0086\u0001R,\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u0088\u00018\u0007@\u0007X\u0087\u000e¢\u0006\u0018\n\u0006\b\u0089\u0001\u0010\u008a\u0001\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001\"\u0006\b\u008d\u0001\u0010\u008e\u0001R,\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u008f\u00018\u0007@\u0007X\u0087\u000e¢\u0006\u0018\n\u0006\b\u0090\u0001\u0010\u0091\u0001\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001\"\u0006\b\u0094\u0001\u0010\u0095\u0001R,\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0096\u00018\u0007@\u0007X\u0087\u000e¢\u0006\u0018\n\u0006\b\u0097\u0001\u0010\u0098\u0001\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001\"\u0006\b\u009b\u0001\u0010\u009c\u0001R!\u0010¢\u0001\u001a\u00030\u009d\u00018CX\u0083\u0084\u0002¢\u0006\u0010\n\u0006\b\u009e\u0001\u0010\u009f\u0001\u001a\u0006\b \u0001\u0010¡\u0001R!\u0010§\u0001\u001a\u00030£\u00018CX\u0083\u0084\u0002¢\u0006\u0010\n\u0006\b¤\u0001\u0010\u009f\u0001\u001a\u0006\b¥\u0001\u0010¦\u0001R!\u0010¬\u0001\u001a\u00030¨\u00018CX\u0083\u0084\u0002¢\u0006\u0010\n\u0006\b©\u0001\u0010\u009f\u0001\u001a\u0006\bª\u0001\u0010«\u0001R!\u0010±\u0001\u001a\u00030\u00ad\u00018CX\u0083\u0084\u0002¢\u0006\u0010\n\u0006\b®\u0001\u0010\u009f\u0001\u001a\u0006\b¯\u0001\u0010°\u0001R!\u0010¶\u0001\u001a\u00030²\u00018CX\u0083\u0084\u0002¢\u0006\u0010\n\u0006\b³\u0001\u0010\u009f\u0001\u001a\u0006\b´\u0001\u0010µ\u0001R!\u0010»\u0001\u001a\u00030·\u00018CX\u0083\u0084\u0002¢\u0006\u0010\n\u0006\b¸\u0001\u0010\u009f\u0001\u001a\u0006\b¹\u0001\u0010º\u0001R!\u0010À\u0001\u001a\u00030¼\u00018CX\u0083\u0084\u0002¢\u0006\u0010\n\u0006\b½\u0001\u0010\u009f\u0001\u001a\u0006\b¾\u0001\u0010¿\u0001R!\u0010Å\u0001\u001a\u00030Á\u00018CX\u0083\u0084\u0002¢\u0006\u0010\n\u0006\bÂ\u0001\u0010\u009f\u0001\u001a\u0006\bÃ\u0001\u0010Ä\u0001R\u001c\u0010Ç\u0001\u001a\u0005\u0018\u00010Æ\u00018\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\bÇ\u0001\u0010È\u0001R\u001b\u0010É\u0001\u001a\u0004\u0018\u00010k8\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\bÉ\u0001\u0010Ê\u0001R\u001c\u0010Ì\u0001\u001a\u0005\u0018\u00010Ë\u00018\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\bÌ\u0001\u0010Í\u0001R9\u0010Ô\u0001\u001a\u0005\u0018\u00010Î\u00012\n\u0010\u0080\u0001\u001a\u0005\u0018\u00010Î\u00018C@CX\u0083\u008e\u0002¢\u0006\u0018\n\u0006\bÏ\u0001\u0010\u0082\u0001\u001a\u0006\bÐ\u0001\u0010Ñ\u0001\"\u0006\bÒ\u0001\u0010Ó\u0001R3\u0010×\u0001\u001a\f\u0012\u0005\u0012\u00030Ö\u0001\u0018\u00010Õ\u00018\u0007@\u0007X\u0087\u000e¢\u0006\u0018\n\u0006\b×\u0001\u0010Ø\u0001\u001a\u0006\bÙ\u0001\u0010Ú\u0001\"\u0006\bÛ\u0001\u0010Ü\u0001R\u001c\u0010Þ\u0001\u001a\u0005\u0018\u00010Ý\u00018\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\bÞ\u0001\u0010ß\u0001R\u001c\u0010á\u0001\u001a\u0005\u0018\u00010à\u00018\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\bá\u0001\u0010â\u0001R\u0019\u0010ã\u0001\u001a\u0002028\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\bã\u0001\u0010ä\u0001R\u0019\u0010å\u0001\u001a\u0002028\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\bå\u0001\u0010ä\u0001R\u001b\u0010æ\u0001\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\bæ\u0001\u0010ç\u0001R\u001b\u0010è\u0001\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\bè\u0001\u0010ç\u0001R!\u0010í\u0001\u001a\u00030é\u00018CX\u0083\u0084\u0002¢\u0006\u0010\n\u0006\bê\u0001\u0010\u009f\u0001\u001a\u0006\bë\u0001\u0010ì\u0001R\u001a\u0010ï\u0001\u001a\u0005\u0018\u00010Î\u00018CX\u0082\u0004¢\u0006\b\u001a\u0006\bî\u0001\u0010Ñ\u0001"}, d2 = {"Lcom/appsamurai/storyly/verticalfeed/core/STRVerticalFeedView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "resolveSize", "()V", "setupView", "setupEmojiCompat", "setupDialog", "onStorylyDismissed", "Lcom/appsamurai/storyly/data/managers/processing/f;", "requestType", "Lkotlin/Function0;", "onStart", "onEnd", "fetchData", "(Lcom/appsamurai/storyly/data/managers/processing/f;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Lcom/appsamurai/storyly/data/f0;", "reelsData", "updateData", "(Lcom/appsamurai/storyly/data/f0;Lcom/appsamurai/storyly/data/managers/processing/f;)V", "", "Lcom/appsamurai/storyly/data/i0;", "groupItems", "Lcom/appsamurai/storyly/data/managers/network/f;", "source", "", "startTime", "loadData", "(Ljava/util/List;Lcom/appsamurai/storyly/data/managers/processing/f;Lcom/appsamurai/storyly/data/managers/network/f;J)V", "trackOnScreenEvent", "responseDataSource", "trackLoadCompletedEvent", "(Lcom/appsamurai/storyly/data/managers/network/f;JLcom/appsamurai/storyly/data/managers/processing/f;)V", "groupIndex", "updateOrientation", "(I)V", "revertOrientation", "selectedIndex", "storylyGroupItems", "Lcom/appsamurai/storyly/verticalfeed/VFPlayMode;", "play", "animationResId", "", "isPaused", "showPreview", "(ILjava/util/List;Lcom/appsamurai/storyly/verticalfeed/VFPlayMode;Ljava/lang/Integer;Z)V", "Lcom/appsamurai/storyly/analytics/StorylyEvent;", "event", "Lcom/appsamurai/storyly/StoryGroup;", "storyGroup", "Lcom/appsamurai/storyly/Story;", "story", "Lcom/appsamurai/storyly/StoryComponent;", "storyComponent", "onVerticalFeedEvent", "(Lcom/appsamurai/storyly/analytics/StorylyEvent;Lcom/appsamurai/storyly/StoryGroup;Lcom/appsamurai/storyly/Story;Lcom/appsamurai/storyly/StoryComponent;)V", "Lkotlin/Function1;", "Lcom/appsamurai/storyly/data/managers/product/STRCart;", "onSuccess", "Lcom/appsamurai/storyly/data/managers/product/STRCartEventResult;", "onFail", "cart", "Lcom/appsamurai/storyly/data/managers/product/STRCartItem;", "change", "onVerticalFeedProductEvent", "(Lcom/appsamurai/storyly/analytics/StorylyEvent;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcom/appsamurai/storyly/data/managers/product/STRCart;Lcom/appsamurai/storyly/data/managers/product/STRCartItem;)V", "", "errorMessage", "onStoryShowFailed", "(Ljava/lang/String;)V", "storyGroupId", "storyId", "internalCall", TtmlNode.TEXT_EMPHASIS_MARK_OPEN, "(Ljava/lang/String;Ljava/lang/String;Lcom/appsamurai/storyly/verticalfeed/VFPlayMode;Z)Z", "w", "h", "oldw", "oldh", "onSizeChanged", "(IIII)V", "onAttachedToWindow", "hasWindowFocus", "onWindowFocusChanged", "(Z)V", "Landroid/os/Parcelable;", "onSaveInstanceState", "()Landroid/os/Parcelable;", "state", "onRestoreInstanceState", "(Landroid/os/Parcelable;)V", "resumeStory", "(Ljava/lang/Integer;)V", "pauseStory", "closeStory", "refresh", "groupId", "itemId", "(Ljava/lang/String;Ljava/lang/String;Lcom/appsamurai/storyly/verticalfeed/VFPlayMode;)Z", "Landroid/net/Uri;", "payload", "(Landroid/net/Uri;)Z", "Landroid/view/View;", "externalActionView", "showExternalActionView", "(Landroid/view/View;)V", "dismissExternalActionView", "dismissExternalFragment", "dismissAllExternalFragment", "Lcom/appsamurai/storyly/data/managers/product/STRProductItem;", "products", "hydrateProducts", "(Ljava/util/List;)V", "updateCart", "(Lcom/appsamurai/storyly/data/managers/product/STRCart;)V", "hydrateWishlist", "contentDescription", "setStorylyContentDescription", "onDetachedFromWindow", "Lcom/appsamurai/storyly/verticalfeed/StorylyVerticalFeedInit;", "<set-?>", "storylyVerticalFeedInit$delegate", "Lkotlin/properties/ReadWriteProperty;", "getStorylyVerticalFeedInit", "()Lcom/appsamurai/storyly/verticalfeed/StorylyVerticalFeedInit;", "setStorylyVerticalFeedInit", "(Lcom/appsamurai/storyly/verticalfeed/StorylyVerticalFeedInit;)V", "storylyVerticalFeedInit", "Lcom/appsamurai/storyly/verticalfeed/listener/StorylyVerticalFeedListener;", "storylyVerticalFeedListener", "Lcom/appsamurai/storyly/verticalfeed/listener/StorylyVerticalFeedListener;", "getStorylyVerticalFeedListener", "()Lcom/appsamurai/storyly/verticalfeed/listener/StorylyVerticalFeedListener;", "setStorylyVerticalFeedListener", "(Lcom/appsamurai/storyly/verticalfeed/listener/StorylyVerticalFeedListener;)V", "Lcom/appsamurai/storyly/verticalfeed/listener/StorylyVerticalFeedProductListener;", "storylyVerticalFeedProductListener", "Lcom/appsamurai/storyly/verticalfeed/listener/StorylyVerticalFeedProductListener;", "getStorylyVerticalFeedProductListener", "()Lcom/appsamurai/storyly/verticalfeed/listener/StorylyVerticalFeedProductListener;", "setStorylyVerticalFeedProductListener", "(Lcom/appsamurai/storyly/verticalfeed/listener/StorylyVerticalFeedProductListener;)V", "Lcom/appsamurai/storyly/ad/StorylyAdViewProvider;", "storylyVerticalFeedAdViewProvider", "Lcom/appsamurai/storyly/ad/StorylyAdViewProvider;", "getStorylyVerticalFeedAdViewProvider", "()Lcom/appsamurai/storyly/ad/StorylyAdViewProvider;", "setStorylyVerticalFeedAdViewProvider", "(Lcom/appsamurai/storyly/ad/StorylyAdViewProvider;)V", "Lcom/appsamurai/storyly/data/managers/storage/d;", "seenStateSharedPreferencesManager$delegate", "Lkotlin/Lazy;", "getSeenStateSharedPreferencesManager", "()Lcom/appsamurai/storyly/data/managers/storage/d;", "seenStateSharedPreferencesManager", "Lcom/appsamurai/storyly/data/managers/storage/c;", "onScreenEventSharedPreferences$delegate", "getOnScreenEventSharedPreferences", "()Lcom/appsamurai/storyly/data/managers/storage/c;", "onScreenEventSharedPreferences", "Lcom/appsamurai/storyly/data/managers/storage/b;", "loadCompletedEventSharedPreferences$delegate", "getLoadCompletedEventSharedPreferences", "()Lcom/appsamurai/storyly/data/managers/storage/b;", "loadCompletedEventSharedPreferences", "Lcom/appsamurai/storyly/data/managers/ad/c;", "adViewManager$delegate", "getAdViewManager", "()Lcom/appsamurai/storyly/data/managers/ad/c;", "adViewManager", "Lcom/appsamurai/storyly/data/managers/processing/g;", "reelsDataManager$delegate", "getReelsDataManager", "()Lcom/appsamurai/storyly/data/managers/processing/g;", "reelsDataManager", "Lcom/appsamurai/storyly/analytics/c;", "visibilityChecker$delegate", "getVisibilityChecker", "()Lcom/appsamurai/storyly/analytics/c;", "visibilityChecker", "Lcom/appsamurai/storyly/analytics/f;", "reelsTracker$delegate", "getReelsTracker", "()Lcom/appsamurai/storyly/analytics/f;", "reelsTracker", "Lcom/appsamurai/storyly/localization/a;", "localizationManager$delegate", "getLocalizationManager", "()Lcom/appsamurai/storyly/localization/a;", "localizationManager", "Lcom/appsamurai/storyly/verticalfeed/reelslist/g;", "settings", "Lcom/appsamurai/storyly/verticalfeed/reelslist/g;", "deepLinkPayload", "Landroid/net/Uri;", "Lcom/appsamurai/storyly/verticalfeed/core/STRVerticalFeedView$a;", "waitingOpenRequest", "Lcom/appsamurai/storyly/verticalfeed/core/STRVerticalFeedView$a;", "Lcom/appsamurai/storyly/verticalfeed/reelslist/ReelsListRecyclerView;", "_reelsListRecyclerView$delegate", "get_reelsListRecyclerView", "()Lcom/appsamurai/storyly/verticalfeed/reelslist/ReelsListRecyclerView;", "set_reelsListRecyclerView", "(Lcom/appsamurai/storyly/verticalfeed/reelslist/ReelsListRecyclerView;)V", "_reelsListRecyclerView", "Ljava/lang/ref/WeakReference;", "Landroid/app/Activity;", "activity", "Ljava/lang/ref/WeakReference;", "getActivity", "()Ljava/lang/ref/WeakReference;", "setActivity", "(Ljava/lang/ref/WeakReference;)V", "Lcom/appsamurai/storyly/verticalfeed/a;", "reelsDialog", "Lcom/appsamurai/storyly/verticalfeed/a;", "Lcom/appsamurai/storyly/storylypresenter/StorylyDialogFragment;", "reelsDialogFragment", "Lcom/appsamurai/storyly/storylypresenter/StorylyDialogFragment;", "isStorylyPlaying", "Z", "isInterrupted", "previousRequestedOrientation", "Ljava/lang/Integer;", "previousSelectedStorylyGroupIndex", "Lcom/appsamurai/storyly/storylylist/c0;", "sizeResolver$delegate", "getSizeResolver", "()Lcom/appsamurai/storyly/storylylist/c0;", "sizeResolver", "getReelsListRecyclerView", "reelsListRecyclerView", "a", "b"}, k = 1, mv = {1, 5, 1})
public abstract class STRVerticalFeedView extends FrameLayout {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(STRVerticalFeedView.class, "storylyVerticalFeedInit", "getStorylyVerticalFeedInit()Lcom/appsamurai/storyly/verticalfeed/StorylyVerticalFeedInit;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(STRVerticalFeedView.class, "_reelsListRecyclerView", "get_reelsListRecyclerView()Lcom/appsamurai/storyly/verticalfeed/reelslist/ReelsListRecyclerView;", 0))};

    /* JADX INFO: renamed from: _reelsListRecyclerView$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty _reelsListRecyclerView;
    private WeakReference<Activity> activity;

    /* JADX INFO: renamed from: adViewManager$delegate, reason: from kotlin metadata */
    private final Lazy adViewManager;
    private Uri deepLinkPayload;
    private boolean isInterrupted;
    private boolean isStorylyPlaying;

    /* JADX INFO: renamed from: loadCompletedEventSharedPreferences$delegate, reason: from kotlin metadata */
    private final Lazy loadCompletedEventSharedPreferences;

    /* JADX INFO: renamed from: localizationManager$delegate, reason: from kotlin metadata */
    private final Lazy localizationManager;

    /* JADX INFO: renamed from: onScreenEventSharedPreferences$delegate, reason: from kotlin metadata */
    private final Lazy onScreenEventSharedPreferences;
    private Integer previousRequestedOrientation;
    private Integer previousSelectedStorylyGroupIndex;

    /* JADX INFO: renamed from: reelsDataManager$delegate, reason: from kotlin metadata */
    private final Lazy reelsDataManager;
    private com.appsamurai.storyly.verticalfeed.a reelsDialog;
    private StorylyDialogFragment reelsDialogFragment;

    /* JADX INFO: renamed from: reelsTracker$delegate, reason: from kotlin metadata */
    private final Lazy reelsTracker;

    /* JADX INFO: renamed from: seenStateSharedPreferencesManager$delegate, reason: from kotlin metadata */
    private final Lazy seenStateSharedPreferencesManager;
    private com.appsamurai.storyly.verticalfeed.reelslist.g settings;

    /* JADX INFO: renamed from: sizeResolver$delegate, reason: from kotlin metadata */
    private final Lazy sizeResolver;
    private StorylyAdViewProvider storylyVerticalFeedAdViewProvider;

    /* JADX INFO: renamed from: storylyVerticalFeedInit$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty storylyVerticalFeedInit;
    private StorylyVerticalFeedListener storylyVerticalFeedListener;
    private StorylyVerticalFeedProductListener storylyVerticalFeedProductListener;

    /* JADX INFO: renamed from: visibilityChecker$delegate, reason: from kotlin metadata */
    private final Lazy visibilityChecker;
    private a waitingOpenRequest;

    public static final class c0 extends ObservableProperty<StorylyVerticalFeedInit> {
        public final /* synthetic */ STRVerticalFeedView a;
        public final /* synthetic */ Context b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c0(Object obj, STRVerticalFeedView sTRVerticalFeedView, Context context) {
            super(obj);
            this.a = sTRVerticalFeedView;
            this.b = context;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, StorylyVerticalFeedInit storylyVerticalFeedInit, StorylyVerticalFeedInit storylyVerticalFeedInit2) {
            Intrinsics.checkNotNullParameter(kProperty, "");
            STRVerticalFeedView sTRVerticalFeedView = this.a;
            if (sTRVerticalFeedView instanceof StorylyVerticalFeedView) {
                sTRVerticalFeedView.getStorylyVerticalFeedInit().getConfig().setOrientation$storyly_release(StoryGroupListOrientation.Vertical);
            }
            this.a.setupView();
            if (StringsKt.isBlank(this.a.getStorylyVerticalFeedInit().getStorylyId())) {
                return;
            }
            this.a.getStorylyVerticalFeedInit().getConfig().getProduct().setPriceFormatter$storyly_release(new com.appsamurai.storyly.util.formatter.e(this.b));
            this.a.getReelsTracker().a(this.a.getStorylyVerticalFeedInit());
            this.a.getReelsDataManager().a(this.a.getStorylyVerticalFeedInit());
            this.a.getLocalizationManager().a(this.a.getStorylyVerticalFeedInit().getConfig().getLanguage());
            this.a.getStorylyVerticalFeedInit().getConfig().setOnDataUpdate$storyly_release(this.a.new e0());
            STRVerticalFeedView.fetchData$default(this.a, com.appsamurai.storyly.data.managers.processing.f.StorylyLocalData, null, null, 6, null);
            STRVerticalFeedView.fetchData$default(this.a, com.appsamurai.storyly.data.managers.processing.f.StorylyData, null, null, 6, null);
            this.a.resolveSize();
        }
    }

    public static final class d0 extends ObservableProperty<ReelsListRecyclerView> {
        public final /* synthetic */ STRVerticalFeedView a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d0(Object obj, STRVerticalFeedView sTRVerticalFeedView) {
            super(null);
            this.a = sTRVerticalFeedView;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, ReelsListRecyclerView reelsListRecyclerView, ReelsListRecyclerView reelsListRecyclerView2) {
            Intrinsics.checkNotNullParameter(kProperty, "");
            this.a.getVisibilityChecker().d = this.a.get_reelsListRecyclerView();
        }
    }

    public static final class y extends EmojiCompat.InitCallback {
        @Override // androidx.emoji2.text.EmojiCompat.InitCallback
        public final void onFailed(Throwable th) {
            com.appsamurai.storyly.log.a.a.b(Intrinsics.stringPlus("EmojiCompat initialization failed:", th == null ? null : th.getLocalizedMessage()));
        }

        @Override // androidx.emoji2.text.EmojiCompat.InitCallback
        public final void onInitialized() {
            com.appsamurai.storyly.log.a.a.a("EmojiCompat initialized");
        }
    }

    public /* synthetic */ STRVerticalFeedView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    public static /* synthetic */ void closeStory$default(STRVerticalFeedView sTRVerticalFeedView, Integer num, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: closeStory");
        }
        if ((i2 & 1) != 0) {
            num = null;
        }
        sTRVerticalFeedView.closeStory(num);
    }

    private final void fetchData(com.appsamurai.storyly.data.managers.processing.f requestType, Function0<Unit> onStart, Function0<Unit> onEnd) {
        getReelsDataManager().a(requestType, onStart, new e(onEnd));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void fetchData$default(STRVerticalFeedView sTRVerticalFeedView, com.appsamurai.storyly.data.managers.processing.f fVar, Function0 function0, Function0 function02, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchData");
        }
        if ((i2 & 2) != 0) {
            function0 = null;
        }
        if ((i2 & 4) != 0) {
            function02 = null;
        }
        sTRVerticalFeedView.fetchData(fVar, function0, function02);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.appsamurai.storyly.data.managers.ad.c getAdViewManager() {
        return (com.appsamurai.storyly.data.managers.ad.c) this.adViewManager.getValue();
    }

    private final com.appsamurai.storyly.data.managers.storage.b getLoadCompletedEventSharedPreferences() {
        return (com.appsamurai.storyly.data.managers.storage.b) this.loadCompletedEventSharedPreferences.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.appsamurai.storyly.localization.a getLocalizationManager() {
        return (com.appsamurai.storyly.localization.a) this.localizationManager.getValue();
    }

    private final com.appsamurai.storyly.data.managers.storage.c getOnScreenEventSharedPreferences() {
        return (com.appsamurai.storyly.data.managers.storage.c) this.onScreenEventSharedPreferences.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.appsamurai.storyly.data.managers.processing.g getReelsDataManager() {
        return (com.appsamurai.storyly.data.managers.processing.g) this.reelsDataManager.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.appsamurai.storyly.analytics.f getReelsTracker() {
        return (com.appsamurai.storyly.analytics.f) this.reelsTracker.getValue();
    }

    private final com.appsamurai.storyly.data.managers.storage.d getSeenStateSharedPreferencesManager() {
        return (com.appsamurai.storyly.data.managers.storage.d) this.seenStateSharedPreferencesManager.getValue();
    }

    private final com.appsamurai.storyly.storylylist.c0 getSizeResolver() {
        return (com.appsamurai.storyly.storylylist.c0) this.sizeResolver.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.appsamurai.storyly.analytics.c getVisibilityChecker() {
        return (com.appsamurai.storyly.analytics.c) this.visibilityChecker.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ReelsListRecyclerView get_reelsListRecyclerView() {
        return (ReelsListRecyclerView) this._reelsListRecyclerView.getValue(this, $$delegatedProperties[1]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadData(List<i0> groupItems, com.appsamurai.storyly.data.managers.processing.f requestType, final com.appsamurai.storyly.data.managers.network.f source, long startTime) {
        trackOnScreenEvent();
        trackLoadCompletedEvent(source, startTime, requestType);
        final ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(groupItems, 10));
        Iterator<T> it = groupItems.iterator();
        while (it.hasNext()) {
            arrayList.add(((i0) it.next()).e());
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.appsamurai.storyly.verticalfeed.core.STRVerticalFeedView$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                STRVerticalFeedView.m702loadData$lambda19(this.f$0, arrayList, source);
            }
        });
        if ((!getReelsDataManager().j().isEmpty()) && requestType == com.appsamurai.storyly.data.managers.processing.f.StorylyData) {
            fetchData$default(this, com.appsamurai.storyly.data.managers.processing.f.ProductFallbackUpdate, null, new h(), 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: loadData$lambda-19, reason: not valid java name */
    public static final void m702loadData$lambda19(STRVerticalFeedView sTRVerticalFeedView, List list, com.appsamurai.storyly.data.managers.network.f fVar) {
        Intrinsics.checkNotNullParameter(sTRVerticalFeedView, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(fVar, "");
        StorylyVerticalFeedListener storylyVerticalFeedListener = sTRVerticalFeedView.getStorylyVerticalFeedListener();
        if (storylyVerticalFeedListener != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(com.appsamurai.storyly.analytics.b.a((StoryGroup) it.next()));
            }
            storylyVerticalFeedListener.verticalFeedLoaded(sTRVerticalFeedView, arrayList, fVar.a());
        }
        a aVar = sTRVerticalFeedView.waitingOpenRequest;
        if (aVar != null) {
            sTRVerticalFeedView.open(aVar.a, aVar.b, aVar.c, aVar.d);
        }
    }

    private final void onStoryShowFailed(String errorMessage) {
        StorylyVerticalFeedListener storylyVerticalFeedListener = this.storylyVerticalFeedListener;
        if (storylyVerticalFeedListener != null) {
            storylyVerticalFeedListener.verticalFeedShowFailed(this, errorMessage);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onStorylyDismissed() {
        ReelsListRecyclerView reelsListRecyclerView = getReelsListRecyclerView();
        if (reelsListRecyclerView != null) {
            reelsListRecyclerView.c();
        }
        if (!this.isInterrupted) {
            com.appsamurai.storyly.data.managers.storage.d seenStateSharedPreferencesManager = getSeenStateSharedPreferencesManager();
            com.appsamurai.storyly.verticalfeed.a aVar = this.reelsDialog;
            List<i0> listD = aVar == null ? null : aVar.d();
            if (listD == null) {
                listD = CollectionsKt.emptyList();
            }
            seenStateSharedPreferencesManager.a(listD);
            com.appsamurai.storyly.data.managers.processing.g.a(getReelsDataManager(), com.appsamurai.storyly.data.managers.processing.f.SeenStateUpdate, null, null, 6);
            getAdViewManager().a();
        }
        StorylyDialogFragment storylyDialogFragment = this.reelsDialogFragment;
        if (storylyDialogFragment != null) {
            storylyDialogFragment.dismissAllFragments();
        }
        this.reelsDialogFragment = null;
        revertOrientation();
        this.isStorylyPlaying = false;
        StorylyVerticalFeedListener storylyVerticalFeedListener = this.storylyVerticalFeedListener;
        if (storylyVerticalFeedListener != null) {
            storylyVerticalFeedListener.verticalFeedDismissed(this);
        }
        if (this.isInterrupted) {
            return;
        }
        this.reelsDialog = null;
        getReelsDataManager().a((Function1<? super STRCart, Unit>) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onVerticalFeedEvent(StorylyEvent event, StoryGroup storyGroup, Story story, StoryComponent storyComponent) {
        StorylyVerticalFeedListener storylyVerticalFeedListener = this.storylyVerticalFeedListener;
        if (storylyVerticalFeedListener != null) {
            storylyVerticalFeedListener.verticalFeedEvent(this, com.appsamurai.storyly.analytics.b.a(event), storyGroup == null ? null : com.appsamurai.storyly.analytics.b.a(storyGroup), story == null ? null : com.appsamurai.storyly.analytics.b.a(story), storyComponent != null ? com.appsamurai.storyly.analytics.b.a(storyComponent) : null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onVerticalFeedProductEvent(StorylyEvent event, Function1<? super STRCart, Unit> onSuccess, Function1<? super STRCartEventResult, Unit> onFail, STRCart cart, STRCartItem change) {
        int i2 = c.$EnumSwitchMapping$0[event.ordinal()];
        if (i2 != 1 && i2 != 2 && i2 != 3) {
            StorylyVerticalFeedProductListener storylyVerticalFeedProductListener = this.storylyVerticalFeedProductListener;
            if (storylyVerticalFeedProductListener != null) {
                storylyVerticalFeedProductListener.verticalFeedEvent(this, com.appsamurai.storyly.analytics.b.a(event));
                return;
            }
            return;
        }
        k kVar = new k(onSuccess);
        StorylyVerticalFeedProductListener storylyVerticalFeedProductListener2 = this.storylyVerticalFeedProductListener;
        if (storylyVerticalFeedProductListener2 != null) {
            storylyVerticalFeedProductListener2.verticalFeedUpdateCartEvent(this, com.appsamurai.storyly.analytics.b.a(event), cart, change, kVar, onFail);
        }
    }

    private final boolean open(String storyGroupId, String storyId, VFPlayMode play, boolean internalCall) {
        Object next;
        Object next2;
        int i2;
        Object next3;
        List listListOf = (List) getReelsDataManager().l.a(com.appsamurai.storyly.data.managers.processing.h.a);
        if (StringsKt.isBlank(getStorylyVerticalFeedInit().getStorylyId()) || listListOf == null) {
            this.waitingOpenRequest = new a(storyGroupId, storyId, play, internalCall);
            return true;
        }
        if (listListOf.isEmpty()) {
            onStoryShowFailed("Vertical feed cannot be played due to empty data");
            return false;
        }
        if (this.isStorylyPlaying) {
            onStoryShowFailed("Vertical feed is already showing");
            return false;
        }
        Iterator it = CollectionsKt.withIndex(listListOf).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((i0) ((IndexedValue) next).getValue()).a, storyGroupId)) {
                break;
            }
        }
        IndexedValue indexedValue = (IndexedValue) next;
        if (indexedValue == null) {
            onStoryShowFailed("Vertical feed cannot be played due to invalid/inactive vertical feed group");
            return false;
        }
        int index = indexedValue.getIndex();
        i0 i0Var = (i0) indexedValue.component2();
        List<m0> list = i0Var.f;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((m0) obj).r) {
                arrayList.add(obj);
            }
        }
        Iterator it2 = CollectionsKt.withIndex(arrayList).iterator();
        while (true) {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
            if (Intrinsics.areEqual(((m0) ((IndexedValue) next2).getValue()).a, storyId)) {
                break;
            }
        }
        IndexedValue indexedValue2 = (IndexedValue) next2;
        if (indexedValue2 == null) {
            if (storyId != null || play == VFPlayMode.Feed) {
                onStoryShowFailed("Vertical feed cannot be played due to invalid/inactive vertical feed item");
                return false;
            }
            Iterator it3 = CollectionsKt.withIndex(arrayList).iterator();
            while (true) {
                if (!it3.hasNext()) {
                    next3 = null;
                    break;
                }
                next3 = it3.next();
                if (!((m0) ((IndexedValue) next3).getValue()).p) {
                    break;
                }
            }
            IndexedValue indexedValue3 = (IndexedValue) next3;
            if (indexedValue3 == null) {
                m0 m0Var = (m0) CollectionsKt.firstOrNull((List) arrayList);
                indexedValue3 = m0Var == null ? null : new IndexedValue(0, m0Var);
                if (indexedValue3 == null) {
                    onStoryShowFailed("Vertical feed cannot be played due to invalid/inactive vertical feed item");
                    return false;
                }
            }
            indexedValue2 = new IndexedValue(indexedValue3.getIndex(), (m0) indexedValue3.component2());
        }
        int index2 = indexedValue2.getIndex();
        m0 m0Var2 = (m0) indexedValue2.component2();
        int i3 = c.$EnumSwitchMapping$1[play.ordinal()];
        if (i3 == 1) {
            i0Var.v = Integer.valueOf(index2);
            listListOf = CollectionsKt.listOf(i0Var);
        } else {
            if (i3 != 2) {
                if (i3 == 3) {
                    i0Var.v = Integer.valueOf(index2);
                    i2 = index;
                }
                this.waitingOpenRequest = null;
                showPreview$default(this, i2, listListOf, play, null, false, 24, null);
                return true;
            }
            i0Var.a(CollectionsKt.mutableListOf(m0Var2));
            i0Var.v = 0;
            listListOf = CollectionsKt.listOf(i0Var);
        }
        i2 = 0;
        this.waitingOpenRequest = null;
        showPreview$default(this, i2, listListOf, play, null, false, 24, null);
        return true;
    }

    public static /* synthetic */ boolean open$default(STRVerticalFeedView sTRVerticalFeedView, String str, String str2, VFPlayMode vFPlayMode, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: open");
        }
        if ((i2 & 2) != 0) {
            str2 = null;
        }
        if ((i2 & 4) != 0) {
            vFPlayMode = VFPlayMode.Default;
        }
        return sTRVerticalFeedView.open(str, str2, vFPlayMode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: open$lambda-41, reason: not valid java name */
    public static final void m703open$lambda41(STRVerticalFeedView sTRVerticalFeedView, String str, String str2, VFPlayMode vFPlayMode) {
        Intrinsics.checkNotNullParameter(sTRVerticalFeedView, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(vFPlayMode, "");
        sTRVerticalFeedView.open(str, str2, vFPlayMode, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: open$lambda-42, reason: not valid java name */
    public static final void m704open$lambda42(STRVerticalFeedView sTRVerticalFeedView, String str, String str2, VFPlayMode vFPlayMode) {
        Intrinsics.checkNotNullParameter(sTRVerticalFeedView, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(vFPlayMode, "");
        sTRVerticalFeedView.open(str, str2, vFPlayMode);
    }

    public static /* synthetic */ void pauseStory$default(STRVerticalFeedView sTRVerticalFeedView, Integer num, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: pauseStory");
        }
        if ((i2 & 1) != 0) {
            num = null;
        }
        sTRVerticalFeedView.pauseStory(num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resolveSize() {
        getSizeResolver().a(getStorylyVerticalFeedInit().getConfig(), getStorylyVerticalFeedInit().getConfig().getStorylyStyle(), new com.appsamurai.storyly.storylylist.n(getWidth(), getHeight()), true);
    }

    public static /* synthetic */ void resumeStory$default(STRVerticalFeedView sTRVerticalFeedView, Integer num, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resumeStory");
        }
        if ((i2 & 1) != 0) {
            num = null;
        }
        sTRVerticalFeedView.resumeStory(num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: resumeStory$lambda-40, reason: not valid java name */
    public static final void m705resumeStory$lambda40(STRVerticalFeedView sTRVerticalFeedView, com.appsamurai.storyly.verticalfeed.a aVar, Integer num) {
        Integer selectedStorylyGroupIndex;
        Intrinsics.checkNotNullParameter(sTRVerticalFeedView, "");
        Intrinsics.checkNotNullParameter(aVar, "");
        if (sTRVerticalFeedView.isStorylyPlaying || (selectedStorylyGroupIndex = aVar.e().getSelectedStorylyGroupIndex()) == null) {
            return;
        }
        showPreview$default(sTRVerticalFeedView, selectedStorylyGroupIndex.intValue(), null, null, num, true, 6, null);
    }

    private final void revertOrientation() {
        Integer num = this.previousRequestedOrientation;
        if (num != null) {
            int iIntValue = num.intValue();
            WeakReference<Activity> activity = getActivity();
            Activity activity2 = activity == null ? null : activity.get();
            if (activity2 != null) {
                activity2.setRequestedOrientation(iIntValue);
            }
        }
        this.previousRequestedOrientation = null;
    }

    private final void set_reelsListRecyclerView(ReelsListRecyclerView reelsListRecyclerView) {
        this._reelsListRecyclerView.setValue(this, $$delegatedProperties[1], reelsListRecyclerView);
    }

    private final void setupDialog() {
        WeakReference<Activity> weakReference = this.activity;
        Activity context = weakReference == null ? null : weakReference.get();
        if (context == null) {
            context = getContext();
        }
        Context context2 = context;
        Intrinsics.checkNotNullExpressionValue(context2, "");
        com.appsamurai.storyly.verticalfeed.a aVar = new com.appsamurai.storyly.verticalfeed.a(context2, R.style.StorylyConfig, getReelsTracker(), getStorylyVerticalFeedInit().getConfig(), getLocalizationManager(), new r(), new s(), new t(), new u(getReelsDataManager()), new v(getReelsDataManager()), new w());
        aVar.g.setValue(aVar, com.appsamurai.storyly.verticalfeed.a.k[1], getReelsDataManager().i());
        getReelsDataManager().c().a.a().b = new x(aVar);
        Unit unit = Unit.INSTANCE;
        this.reelsDialog = aVar;
    }

    private final void setupEmojiCompat() {
        try {
            EmojiCompat.IsEnabledMessageCompanion().ColorUtils();
        } catch (IllegalStateException unused) {
            EmojiCompat.ColorUtils(new FontRequestEmojiCompatConfig(getContext(), new FontRequest("com.google.android.gms.fonts", "com.google.android.gms", "Noto Color Emoji Compat", R.array.com_google_android_gms_fonts_certs)).ColorUtilsCompanion(true).IsEnabledMessage(new y()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setupView() {
        List<i0> arrayList;
        com.appsamurai.storyly.verticalfeed.reelslist.g gVar;
        com.appsamurai.storyly.storylylist.n nVar;
        ReelsListRecyclerView reelsListRecyclerView = getReelsListRecyclerView();
        Unit unit = null;
        if (reelsListRecyclerView == null) {
            arrayList = null;
        } else {
            List<i0> storylyGroupItems$storyly_release = reelsListRecyclerView.getStorylyGroupItems$storyly_release();
            arrayList = new ArrayList<>();
            for (i0 i0Var : storylyGroupItems$storyly_release) {
                i0 i0VarA = i0Var == null ? null : i0Var.a();
                if (i0VarA != null) {
                    arrayList.add(i0VarA);
                }
            }
            if (arrayList.isEmpty()) {
                IntRange intRangeUntil = RangesKt.until(0, 4);
                arrayList = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
                Iterator<Integer> it = intRangeUntil.iterator();
                while (it.hasNext()) {
                    ((IntIterator) it).nextInt();
                    arrayList.add(null);
                }
            }
            removeView(reelsListRecyclerView);
        }
        set_reelsListRecyclerView(null);
        ReelsListRecyclerView reelsListRecyclerView2 = getReelsListRecyclerView();
        if (reelsListRecyclerView2 == null || (gVar = this.settings) == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = reelsListRecyclerView2.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            com.appsamurai.storyly.verticalfeed.reelslist.d dVar = gVar.b;
            if (dVar.a == StoryGroupListOrientation.Horizontal) {
                layoutParams2.topMargin = dVar.e;
                layoutParams2.bottomMargin = dVar.f;
            } else {
                layoutParams2.setMarginStart(dVar.g);
                layoutParams2.setMarginEnd(gVar.b.h);
            }
        }
        ViewGroup.LayoutParams layoutParams3 = getLayoutParams();
        g0 g0Var = gVar.a;
        if (g0Var != null && (nVar = g0Var.a) != null) {
            if (getSizeResolver().e && layoutParams3 != null) {
                layoutParams3.height = (int) nVar.b;
            }
            if (getSizeResolver().d && layoutParams3 != null) {
                layoutParams3.width = (int) nVar.a;
            }
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            if (gVar.b.a == StoryGroupListOrientation.Horizontal && getSizeResolver().e && layoutParams3 != null) {
                layoutParams3.height = -2;
            }
            if (gVar.b.a == StoryGroupListOrientation.Vertical && getSizeResolver().d && layoutParams3 != null) {
                layoutParams3.width = -2;
            }
        }
        if (layoutParams3 != null) {
            setLayoutParams(layoutParams3);
        }
        addView(reelsListRecyclerView2);
        CharSequence contentDescription = getContentDescription();
        if (contentDescription == null) {
            contentDescription = getResources().getString(R.string.st_desc_story_bar_default);
        }
        reelsListRecyclerView2.setContentDescription(contentDescription);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        this.activity = new WeakReference<>(com.appsamurai.storyly.util.h.a(context));
        if (arrayList == null) {
            arrayList = CollectionsKt.emptyList();
        }
        reelsListRecyclerView2.setStorylyAdapterData$storyly_release(arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void showPreview(final int r8, java.util.List<com.appsamurai.storyly.data.i0> r9, final com.appsamurai.storyly.verticalfeed.VFPlayMode r10, java.lang.Integer r11, boolean r12) {
        /*
            Method dump skipped, instruction units count: 365
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsamurai.storyly.verticalfeed.core.STRVerticalFeedView.showPreview(int, java.util.List, com.appsamurai.storyly.verticalfeed.VFPlayMode, java.lang.Integer, boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void showPreview$default(STRVerticalFeedView sTRVerticalFeedView, int i2, List list, VFPlayMode vFPlayMode, Integer num, boolean z2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showPreview");
        }
        List list2 = (i3 & 2) != 0 ? null : list;
        VFPlayMode vFPlayMode2 = (i3 & 4) != 0 ? null : vFPlayMode;
        Integer num2 = (i3 & 8) != 0 ? null : num;
        if ((i3 & 16) != 0) {
            z2 = false;
        }
        sTRVerticalFeedView.showPreview(i2, list2, vFPlayMode2, num2, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: showPreview$lambda-26, reason: not valid java name */
    public static final void m706showPreview$lambda26(STRVerticalFeedView sTRVerticalFeedView, List list, VFPlayMode vFPlayMode, int i2, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(sTRVerticalFeedView, "");
        Intrinsics.checkNotNullParameter(list, "");
        StorylyVerticalFeedListener storylyVerticalFeedListener = sTRVerticalFeedView.getStorylyVerticalFeedListener();
        if (storylyVerticalFeedListener != null) {
            storylyVerticalFeedListener.verticalFeedShown(sTRVerticalFeedView);
        }
        com.appsamurai.storyly.verticalfeed.a aVar = sTRVerticalFeedView.reelsDialog;
        if (aVar != null) {
            aVar.a(CollectionsKt.toMutableList((Collection) list));
        }
        com.appsamurai.storyly.verticalfeed.a aVar2 = sTRVerticalFeedView.reelsDialog;
        if (aVar2 != null) {
            aVar2.b = vFPlayMode;
        }
        if (aVar2 != null) {
            aVar2.a(Integer.valueOf(i2));
        }
        com.appsamurai.storyly.verticalfeed.a aVar3 = sTRVerticalFeedView.reelsDialog;
        if (aVar3 != null) {
            aVar3.setOnShowListener(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: showPreview$lambda-27, reason: not valid java name */
    public static final void m707showPreview$lambda27(STRVerticalFeedView sTRVerticalFeedView, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(sTRVerticalFeedView, "");
        sTRVerticalFeedView.onStorylyDismissed();
        com.appsamurai.storyly.verticalfeed.a aVar = sTRVerticalFeedView.reelsDialog;
        if (aVar != null) {
            aVar.setOnDismissListener(null);
        }
    }

    private final void trackLoadCompletedEvent(com.appsamurai.storyly.data.managers.network.f responseDataSource, long startTime, com.appsamurai.storyly.data.managers.processing.f requestType) {
        if (getLoadCompletedEventSharedPreferences().a(requestType, getStorylyVerticalFeedInit().getStorylyId())) {
            return;
        }
        getLoadCompletedEventSharedPreferences().a(Long.valueOf(startTime), requestType, getStorylyVerticalFeedInit().getStorylyId());
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.IsEnabledMessageCompanion(jsonObjectBuilder, "d_s", responseDataSource.a);
        JsonElementBuildersKt.IsEnabledMessageCompanion(jsonObjectBuilder, "r_t", requestType.name());
        JsonElementBuildersKt.IsEnabledMessage(jsonObjectBuilder, "p_d", Long.valueOf(System.currentTimeMillis() - startTime));
        getReelsTracker().b(com.appsamurai.storyly.analytics.a.O, null, null, null, null, (2008 & 32) != 0 ? null : new JsonObject(jsonObjectBuilder.IsEnabledMessageCompanion), null, null, null, null, null);
    }

    private final void trackOnScreenEvent() {
        if (getOnScreenEventSharedPreferences().b(getStorylyVerticalFeedInit().getStorylyId())) {
            return;
        }
        getOnScreenEventSharedPreferences().c(getStorylyVerticalFeedInit().getStorylyId());
        getReelsTracker().b(com.appsamurai.storyly.analytics.a.N, null, null, null, null, (2008 & 32) != 0 ? null : null, null, null, null, null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateData(final com.appsamurai.storyly.data.f0 reelsData, final com.appsamurai.storyly.data.managers.processing.f requestType) {
        final List<i0> listEmptyList = reelsData == null ? null : reelsData.a;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        if (listEmptyList.isEmpty()) {
            IntRange intRangeUntil = RangesKt.until(0, 4);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
            Iterator<Integer> it = intRangeUntil.iterator();
            while (it.hasNext()) {
                ((IntIterator) it).nextInt();
                arrayList.add(null);
            }
            listEmptyList = arrayList;
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.appsamurai.storyly.verticalfeed.core.STRVerticalFeedView$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                STRVerticalFeedView.m708updateData$lambda15(this.f$0, reelsData, listEmptyList, requestType);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: updateData$lambda-15, reason: not valid java name */
    public static final void m708updateData$lambda15(STRVerticalFeedView sTRVerticalFeedView, com.appsamurai.storyly.data.f0 f0Var, List list, com.appsamurai.storyly.data.managers.processing.f fVar) {
        Intrinsics.checkNotNullParameter(sTRVerticalFeedView, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(fVar, "");
        sTRVerticalFeedView.getStorylyVerticalFeedInit().getConfig().setStorylyStyle$storyly_release(f0Var == null ? null : f0Var.e);
        ReelsListRecyclerView reelsListRecyclerView = sTRVerticalFeedView.getReelsListRecyclerView();
        if (reelsListRecyclerView != null) {
            reelsListRecyclerView.setStorylyAdapterData$storyly_release(list);
        }
        com.appsamurai.storyly.verticalfeed.a aVar = sTRVerticalFeedView.reelsDialog;
        if (aVar != 0 && aVar.isShowing()) {
            Enum r6 = aVar.b;
            if (r6 == null) {
                r6 = PlayMode.Default;
            }
            if (fVar == com.appsamurai.storyly.data.managers.processing.f.ConditionalDataUpdate && r6 == PlayMode.Default) {
                Intrinsics.checkNotNullParameter(list, "");
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    i0 i0Var = (i0) it.next();
                    if (i0Var != null) {
                        arrayList.add(i0Var);
                    }
                }
                List<i0> listD = aVar.d();
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listD, 10));
                Iterator<T> it2 = listD.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((i0) it2.next()).a);
                }
                ArrayList<i0> arrayList3 = new ArrayList();
                for (Object obj : arrayList) {
                    if (!arrayList2.contains(((i0) obj).a)) {
                        arrayList3.add(obj);
                    }
                }
                List<i0> listD2 = aVar.d();
                ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listD2, 10));
                Iterator<T> it3 = listD2.iterator();
                while (it3.hasNext()) {
                    arrayList4.add((i0) it3.next());
                }
                List mutableList = CollectionsKt.toMutableList((Collection) arrayList4);
                ArrayList<Pair> arrayList5 = new ArrayList();
                int i2 = 0;
                for (Object obj2 : mutableList) {
                    if (i2 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    i0 i0Var2 = (i0) obj2;
                    if (i0Var2.m) {
                        arrayList5.add(new Pair(Integer.valueOf(i2), i0Var2));
                    }
                    i2++;
                }
                ArrayList arrayList6 = new ArrayList();
                for (Object obj3 : mutableList) {
                    if (!((i0) obj3).m) {
                        arrayList6.add(obj3);
                    }
                }
                List mutableList2 = CollectionsKt.toMutableList((Collection) arrayList6);
                for (i0 i0Var3 : arrayList3) {
                    Integer num = i0Var3.f44x;
                    if (num == null) {
                        mutableList2.add(i0Var3);
                    } else {
                        int iIntValue = num.intValue();
                        if (iIntValue >= mutableList2.size()) {
                            mutableList2.add(i0Var3);
                        } else {
                            mutableList2.add(iIntValue, i0Var3);
                        }
                    }
                }
                for (Pair pair : arrayList5) {
                    if (((Number) pair.getFirst()).intValue() >= mutableList2.size()) {
                        mutableList2.add(pair.getSecond());
                    } else {
                        mutableList2.add(((Number) pair.getFirst()).intValue(), pair.getSecond());
                    }
                }
                aVar.a((List<i0>) mutableList2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateOrientation(int groupIndex) {
        Activity activity;
        Integer numValueOf = this.previousRequestedOrientation;
        if (numValueOf == null) {
            WeakReference<Activity> weakReference = this.activity;
            numValueOf = (weakReference == null || (activity = weakReference.get()) == null) ? null : Integer.valueOf(activity.getRequestedOrientation());
        }
        this.previousRequestedOrientation = numValueOf;
        if (getContext().getResources().getConfiguration().orientation != 1) {
            this.previousSelectedStorylyGroupIndex = Integer.valueOf(groupIndex);
        }
        WeakReference<Activity> weakReference2 = this.activity;
        Activity activity2 = weakReference2 != null ? weakReference2.get() : null;
        if (activity2 != null) {
            activity2.setRequestedOrientation(1);
        }
    }

    public final void closeStory(Integer animationResId) {
        com.appsamurai.storyly.verticalfeed.a aVar = this.reelsDialog;
        if (aVar != null) {
            aVar.a(false, animationResId);
        }
    }

    public final void dismissAllExternalFragment() {
        StorylyDialogFragment storylyDialogFragment;
        WeakReference<Activity> weakReference = this.activity;
        if (!((weakReference == null ? null : weakReference.get()) instanceof FragmentActivity) || (storylyDialogFragment = this.reelsDialogFragment) == null) {
            return;
        }
        storylyDialogFragment.dismissAllFragments();
    }

    public final void dismissExternalFragment() {
        StorylyDialogFragment storylyDialogFragment;
        WeakReference<Activity> weakReference = this.activity;
        if (!((weakReference == null ? null : weakReference.get()) instanceof FragmentActivity) || (storylyDialogFragment = this.reelsDialogFragment) == null) {
            return;
        }
        storylyDialogFragment.dismissLatestFragment();
    }

    public final StorylyVerticalFeedInit getStorylyVerticalFeedInit() {
        return (StorylyVerticalFeedInit) this.storylyVerticalFeedInit.getValue(this, $$delegatedProperties[0]);
    }

    public final void hydrateProducts(List<STRProductItem> products) {
        Intrinsics.checkNotNullParameter(products, "");
        fetchData$default(this, com.appsamurai.storyly.data.managers.processing.f.ProductDataUpdate, new f(products, this), null, 4, null);
    }

    public final void hydrateWishlist(List<STRProductItem> products) {
        Intrinsics.checkNotNullParameter(products, "");
        getReelsDataManager().a(products);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        getVisibilityChecker().d();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        ReelsListRecyclerView reelsListRecyclerView = get_reelsListRecyclerView();
        if (reelsListRecyclerView != null) {
            reelsListRecyclerView.b();
        }
        super.onDetachedFromWindow();
        getVisibilityChecker().e();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable state) {
        if (!(state instanceof b)) {
            super.onRestoreInstanceState(state);
            return;
        }
        b bVar = (b) state;
        super.onRestoreInstanceState(bVar.getSuperState());
        int i2 = bVar.a;
        this.previousRequestedOrientation = i2 == Integer.MIN_VALUE ? null : Integer.valueOf(i2);
        String str = bVar.b;
        if (str == null || this.isInterrupted || Intrinsics.areEqual(str, "")) {
            return;
        }
        open(str, null, VFPlayMode.Default, false);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        String str;
        List<i0> storylyGroupItems$storyly_release;
        i0 i0Var;
        b bVar = new b(super.onSaveInstanceState());
        Integer num = this.previousSelectedStorylyGroupIndex;
        if (num != null) {
            int iIntValue = num.intValue();
            ReelsListRecyclerView reelsListRecyclerView = getReelsListRecyclerView();
            if (reelsListRecyclerView == null || (storylyGroupItems$storyly_release = reelsListRecyclerView.getStorylyGroupItems$storyly_release()) == null || (i0Var = (i0) CollectionsKt.getOrNull(storylyGroupItems$storyly_release, iIntValue)) == null || (str = i0Var.a) == null) {
                str = "";
            }
            bVar.b = str;
        }
        Integer num2 = this.previousRequestedOrientation;
        bVar.a = num2 == null ? Integer.MIN_VALUE : num2.intValue();
        return bVar;
    }

    @Override // android.view.View
    public void onSizeChanged(int w2, int h2, int oldw, int oldh) {
        super.onSizeChanged(w2, h2, oldw, oldh);
        resolveSize();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean hasWindowFocus) {
        super.onWindowFocusChanged(hasWindowFocus);
        if (!this.isStorylyPlaying) {
            com.appsamurai.storyly.data.managers.processing.g.a(getReelsDataManager(), com.appsamurai.storyly.data.managers.processing.f.SeenStateUpdate, null, null, 6);
            getVisibilityChecker().a(hasWindowFocus);
        }
        if (hasWindowFocus) {
            ReelsListRecyclerView reelsListRecyclerView = get_reelsListRecyclerView();
            if (reelsListRecyclerView != null) {
                reelsListRecyclerView.c();
                return;
            }
            return;
        }
        ReelsListRecyclerView reelsListRecyclerView2 = get_reelsListRecyclerView();
        if (reelsListRecyclerView2 != null) {
            reelsListRecyclerView2.a();
        }
    }

    public final void refresh() {
        fetchData$default(this, com.appsamurai.storyly.data.managers.processing.f.StorylyData, null, null, 6, null);
    }

    public final void setStorylyContentDescription(String contentDescription) {
        Intrinsics.checkNotNullParameter(contentDescription, "");
        ReelsListRecyclerView reelsListRecyclerView = getReelsListRecyclerView();
        if (reelsListRecyclerView != null) {
            reelsListRecyclerView.setContentDescription(contentDescription);
        }
    }

    public final void setStorylyVerticalFeedInit(StorylyVerticalFeedInit storylyVerticalFeedInit) {
        Intrinsics.checkNotNullParameter(storylyVerticalFeedInit, "");
        this.storylyVerticalFeedInit.setValue(this, $$delegatedProperties[0], storylyVerticalFeedInit);
    }

    public final void updateCart(STRCart cart) {
        Intrinsics.checkNotNullParameter(cart, "");
        getReelsDataManager().a(cart);
    }

    public static final class e extends Lambda implements Function0<Unit> {
        public final /* synthetic */ Function0<Unit> b;

        public final void a() {
            final STRVerticalFeedView sTRVerticalFeedView = STRVerticalFeedView.this;
            sTRVerticalFeedView.post(new Runnable() { // from class: com.appsamurai.storyly.verticalfeed.core.STRVerticalFeedView$e$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    STRVerticalFeedView.e.a(sTRVerticalFeedView);
                }
            });
            Function0<Unit> function0 = this.b;
            if (function0 != null) {
                function0.invoke();
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public final /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }

        public static final void a(STRVerticalFeedView sTRVerticalFeedView) {
            Intrinsics.checkNotNullParameter(sTRVerticalFeedView, "");
            ReelsListRecyclerView reelsListRecyclerView = sTRVerticalFeedView.getReelsListRecyclerView();
            if (reelsListRecyclerView != null) {
                reelsListRecyclerView.scrollToPosition(0);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Function0<Unit> function0) {
            super(0);
            this.b = function0;
        }
    }

    public static final class h extends Lambda implements Function0<Unit> {
        public final void a() {
            final List<STRProductInformation> listJ = STRVerticalFeedView.this.getReelsDataManager().j();
            Handler handler = new Handler(Looper.getMainLooper());
            final STRVerticalFeedView sTRVerticalFeedView = STRVerticalFeedView.this;
            handler.post(new Runnable() { // from class: com.appsamurai.storyly.verticalfeed.core.STRVerticalFeedView$h$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    STRVerticalFeedView.h.a(sTRVerticalFeedView, listJ);
                }
            });
        }

        @Override // kotlin.jvm.functions.Function0
        public final /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }

        public static final void a(STRVerticalFeedView sTRVerticalFeedView, List list) {
            Intrinsics.checkNotNullParameter(sTRVerticalFeedView, "");
            Intrinsics.checkNotNullParameter(list, "");
            StorylyVerticalFeedProductListener storylyVerticalFeedProductListener = sTRVerticalFeedView.getStorylyVerticalFeedProductListener();
            if (storylyVerticalFeedProductListener != null) {
                storylyVerticalFeedProductListener.verticalFeedHydration(sTRVerticalFeedView, list);
            }
        }

        public h() {
            super(0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public STRVerticalFeedView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "");
        Delegates delegates = Delegates.INSTANCE;
        this.storylyVerticalFeedInit = new c0(new StorylyVerticalFeedInit("", null, 2, null), this, context);
        this.seenStateSharedPreferencesManager = LazyKt.lazy(new q(context));
        this.onScreenEventSharedPreferences = LazyKt.lazy(new j(context));
        this.loadCompletedEventSharedPreferences = LazyKt.lazy(new g(context));
        this.adViewManager = LazyKt.lazy(new d());
        this.reelsDataManager = LazyKt.lazy(new l(context, this));
        this.visibilityChecker = LazyKt.lazy(new f0(context));
        this.reelsTracker = LazyKt.lazy(new p(context, this));
        this.localizationManager = LazyKt.lazy(new i(context));
        Delegates delegates2 = Delegates.INSTANCE;
        this._reelsListRecyclerView = new d0(null, this);
        this.sizeResolver = LazyKt.lazy(new b0());
        com.appsamurai.storyly.util.o.a(context);
        setMotionEventSplittingEnabled(false);
        this.activity = new WeakReference<>(com.appsamurai.storyly.util.h.a(context));
        setupEmojiCompat();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ReelsListRecyclerView getReelsListRecyclerView() {
        com.appsamurai.storyly.verticalfeed.reelslist.g gVar = this.settings;
        if (gVar == null) {
            return null;
        }
        ReelsListRecyclerView reelsListRecyclerView = get_reelsListRecyclerView();
        if (reelsListRecyclerView != null) {
            return reelsListRecyclerView;
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        ReelsListRecyclerView reelsListRecyclerView2 = new ReelsListRecyclerView(context, getStorylyVerticalFeedInit().getConfig(), gVar, getReelsTracker(), getLocalizationManager());
        reelsListRecyclerView2.setOnStorylyGroupSelected$storyly_release(new m());
        reelsListRecyclerView2.setOnVisibilityCheck$storyly_release(new n());
        reelsListRecyclerView2.setOnBarViewed$storyly_release(new o());
        set_reelsListRecyclerView(reelsListRecyclerView2);
        return reelsListRecyclerView2;
    }

    public final void pauseStory(Integer animationResId) {
        this.isInterrupted = true;
        com.appsamurai.storyly.verticalfeed.a aVar = this.reelsDialog;
        if (aVar != null) {
            aVar.a(true, animationResId);
        }
    }

    public final void dismissExternalActionView() {
        com.appsamurai.storyly.verticalfeed.a aVar;
        View view;
        if (!this.isStorylyPlaying || (aVar = this.reelsDialog) == null || (view = aVar.d) == null) {
            return;
        }
        aVar.a.c.removeView(view);
        aVar.b();
        aVar.d = null;
    }

    public final void showExternalActionView(View externalActionView) {
        com.appsamurai.storyly.verticalfeed.a aVar;
        Intrinsics.checkNotNullParameter(externalActionView, "");
        if (!this.isStorylyPlaying || (aVar = this.reelsDialog) == null) {
            return;
        }
        Intrinsics.checkNotNullParameter(externalActionView, "");
        if (aVar.d == null) {
            aVar.d = externalActionView;
            aVar.e().b();
            com.appsamurai.storyly.verticalfeed.group.b bVarE = aVar.e();
            com.appsamurai.storyly.verticalfeed.group.g gVarA = bVarE.a(bVarE.getSelectedStorylyGroupIndex());
            if (gVarA != null) {
                gVarA.getActionManager$storyly_release().a();
            }
            aVar.a.c.addView(externalActionView, -1, -1);
        }
    }

    public final void resumeStory(final Integer animationResId) {
        if (this.isInterrupted) {
            this.isInterrupted = false;
            final com.appsamurai.storyly.verticalfeed.a aVar = this.reelsDialog;
            if (aVar == null) {
                return;
            }
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.appsamurai.storyly.verticalfeed.core.STRVerticalFeedView$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    STRVerticalFeedView.m705resumeStory$lambda40(this.f$0, aVar, animationResId);
                }
            });
        }
    }

    public static final class b extends View.BaseSavedState {
        public static final a CREATOR = new a();
        public int a;
        public String b;

        public static final class a implements Parcelable.Creator<b> {
            @Override // android.os.Parcelable.Creator
            public final b createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "");
                return new b(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final b[] newArray(int i) {
                return new b[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Parcel parcel) {
            super(parcel);
            Intrinsics.checkNotNullParameter(parcel, "");
            this.a = -1;
            this.b = "";
            this.a = parcel.readInt();
            this.b = parcel.readString();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            Intrinsics.checkNotNullParameter(parcel, "");
            super.writeToParcel(parcel, i);
            parcel.writeString(this.b);
            parcel.writeInt(this.a);
        }

        public b(Parcelable parcelable) {
            super(parcelable);
            this.a = -1;
            this.b = "";
        }
    }

    public static final class f extends Lambda implements Function0<Unit> {
        public final /* synthetic */ List<STRProductItem> a;
        public final /* synthetic */ STRVerticalFeedView b;

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            List<STRProductItem> list = this.a;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : list) {
                String productGroupId = ((STRProductItem) obj).getProductGroupId();
                Object arrayList = linkedHashMap.get(productGroupId);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(productGroupId, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            this.b.getReelsDataManager().a(linkedHashMap);
            return Unit.INSTANCE;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(List<STRProductItem> list, STRVerticalFeedView sTRVerticalFeedView) {
            super(0);
            this.a = list;
            this.b = sTRVerticalFeedView;
        }
    }

    public final boolean open(final String groupId, final String itemId, final VFPlayMode play) {
        Intrinsics.checkNotNullParameter(groupId, "");
        Intrinsics.checkNotNullParameter(play, "");
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.appsamurai.storyly.verticalfeed.core.STRVerticalFeedView$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                STRVerticalFeedView.m703open$lambda41(this.f$0, groupId, itemId, play);
            }
        });
        return true;
    }

    public final boolean open(Uri payload) {
        Intrinsics.checkNotNullParameter(payload, "");
        UrlQuerySanitizer urlQuerySanitizer = new UrlQuerySanitizer(payload.toString());
        final String value = urlQuerySanitizer.getValue("g");
        if (value == null) {
            value = null;
        }
        if (value == null) {
            return false;
        }
        String value2 = urlQuerySanitizer.getValue("s");
        final String str = value2 != null ? value2 : null;
        VFPlayMode.Companion companion = VFPlayMode.INSTANCE;
        String value3 = urlQuerySanitizer.getValue("play");
        if (value3 == null) {
            value3 = "default";
        }
        final VFPlayMode fromValue = companion.getFromValue(value3);
        this.deepLinkPayload = payload;
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.appsamurai.storyly.verticalfeed.core.STRVerticalFeedView$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                STRVerticalFeedView.m704open$lambda42(this.f$0, value, str, fromValue);
            }
        });
        return true;
    }

    public final void setStorylyVerticalFeedProductListener(StorylyVerticalFeedProductListener storylyVerticalFeedProductListener) {
        this.storylyVerticalFeedProductListener = storylyVerticalFeedProductListener;
    }

    public final void setStorylyVerticalFeedListener(StorylyVerticalFeedListener storylyVerticalFeedListener) {
        this.storylyVerticalFeedListener = storylyVerticalFeedListener;
    }

    public final void setStorylyVerticalFeedAdViewProvider(StorylyAdViewProvider storylyAdViewProvider) {
        this.storylyVerticalFeedAdViewProvider = storylyAdViewProvider;
    }

    public final void setActivity(WeakReference<Activity> weakReference) {
        this.activity = weakReference;
    }

    public final boolean open(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        return open$default(this, str, str2, null, 4, null);
    }

    public final boolean open(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        return open$default(this, str, null, null, 6, null);
    }

    public final StorylyVerticalFeedProductListener getStorylyVerticalFeedProductListener() {
        return this.storylyVerticalFeedProductListener;
    }

    public final StorylyVerticalFeedListener getStorylyVerticalFeedListener() {
        return this.storylyVerticalFeedListener;
    }

    public final StorylyAdViewProvider getStorylyVerticalFeedAdViewProvider() {
        return this.storylyVerticalFeedAdViewProvider;
    }

    public final WeakReference<Activity> getActivity() {
        return this.activity;
    }

    public static final class a {
        public final String a;
        public final String b;
        public final VFPlayMode c;
        public final boolean d;

        public a(String str, String str2, VFPlayMode vFPlayMode, boolean z) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(vFPlayMode, "");
            this.a = str;
            this.b = str2;
            this.c = vFPlayMode;
            this.d = z;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("OpenStoryRequest(storyGroupId=");
            sb.append(this.a);
            sb.append(", storyId=");
            sb.append((Object) this.b);
            sb.append(", play=");
            sb.append(this.c);
            sb.append(", internalCall=");
            sb.append(this.d);
            sb.append(')');
            return sb.toString();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v1, types: [int] */
        /* JADX WARN: Type inference failed for: r3v2 */
        /* JADX WARN: Type inference failed for: r3v3 */
        public final int hashCode() {
            int iHashCode = this.a.hashCode();
            String str = this.b;
            int iHashCode2 = str == null ? 0 : str.hashCode();
            int iHashCode3 = this.c.hashCode();
            boolean z = this.d;
            ?? r3 = z;
            if (z) {
                r3 = 1;
            }
            return (((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + r3;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.a, aVar.a) && Intrinsics.areEqual(this.b, aVar.b) && this.c == aVar.c && this.d == aVar.d;
        }
    }

    public static final class a0 extends Lambda implements Function0<Unit> {
        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            STRVerticalFeedView.this.onStorylyDismissed();
            return Unit.INSTANCE;
        }

        public a0() {
            super(0);
        }
    }

    public static final class b0 extends Lambda implements Function0<com.appsamurai.storyly.storylylist.c0> {
        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.storylylist.c0 invoke() {
            com.appsamurai.storyly.storylylist.c0 c0Var = new com.appsamurai.storyly.storylylist.c0();
            c0Var.g = new com.appsamurai.storyly.verticalfeed.core.j(STRVerticalFeedView.this);
            return c0Var;
        }

        public b0() {
            super(0);
        }
    }

    public final /* synthetic */ class c {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[StorylyEvent.values().length];
            iArr[StorylyEvent.StoryProductUpdated.ordinal()] = 1;
            iArr[StorylyEvent.StoryProductAdded.ordinal()] = 2;
            iArr[StorylyEvent.StoryProductRemoved.ordinal()] = 3;
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[VFPlayMode.values().length];
            iArr2[VFPlayMode.FeedGroup.ordinal()] = 1;
            iArr2[VFPlayMode.Feed.ordinal()] = 2;
            iArr2[VFPlayMode.Default.ordinal()] = 3;
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public static final class d extends Lambda implements Function0<com.appsamurai.storyly.data.managers.ad.c> {
        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.data.managers.ad.c invoke() {
            return new com.appsamurai.storyly.data.managers.ad.c(new com.appsamurai.storyly.verticalfeed.core.b(STRVerticalFeedView.this), new com.appsamurai.storyly.verticalfeed.core.c(STRVerticalFeedView.this));
        }

        public d() {
            super(0);
        }
    }

    public static final class e0 extends Lambda implements Function1<com.appsamurai.storyly.data.managers.processing.f, Unit> {
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(com.appsamurai.storyly.data.managers.processing.f fVar) {
            com.appsamurai.storyly.data.managers.processing.f fVar2 = fVar;
            Intrinsics.checkNotNullParameter(fVar2, "");
            STRVerticalFeedView.fetchData$default(STRVerticalFeedView.this, fVar2, null, null, 6, null);
            return Unit.INSTANCE;
        }

        public e0() {
            super(1);
        }
    }

    public static final class f0 extends Lambda implements Function0<com.appsamurai.storyly.analytics.c> {
        public final /* synthetic */ Context b;

        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.analytics.c invoke() {
            com.appsamurai.storyly.analytics.c cVar = new com.appsamurai.storyly.analytics.c();
            STRVerticalFeedView sTRVerticalFeedView = STRVerticalFeedView.this;
            cVar.e = new com.appsamurai.storyly.verticalfeed.core.k(sTRVerticalFeedView, this.b);
            cVar.f = new com.appsamurai.storyly.verticalfeed.core.l(sTRVerticalFeedView);
            return cVar;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f0(Context context) {
            super(0);
            this.b = context;
        }
    }

    public static final class g extends Lambda implements Function0<com.appsamurai.storyly.data.managers.storage.b> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.data.managers.storage.b invoke() {
            return new com.appsamurai.storyly.data.managers.storage.b(this.a, null, 2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class i extends Lambda implements Function0<com.appsamurai.storyly.localization.a> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.localization.a invoke() {
            return new com.appsamurai.storyly.localization.a(this.a);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class j extends Lambda implements Function0<com.appsamurai.storyly.data.managers.storage.c> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.data.managers.storage.c invoke() {
            return new com.appsamurai.storyly.data.managers.storage.c(this.a, null, 2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class k extends Lambda implements Function1<STRCart, Unit> {
        public final /* synthetic */ Function1<STRCart, Unit> b;

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(STRCart sTRCart) {
            STRCart sTRCart2 = sTRCart;
            if (sTRCart2 != null) {
                STRVerticalFeedView.this.updateCart(sTRCart2);
            }
            Function1<STRCart, Unit> function1 = this.b;
            if (function1 != null) {
                function1.invoke(sTRCart2);
            }
            return Unit.INSTANCE;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public k(Function1<? super STRCart, Unit> function1) {
            super(1);
            this.b = function1;
        }
    }

    public static final class l extends Lambda implements Function0<com.appsamurai.storyly.data.managers.processing.g> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ STRVerticalFeedView b;

        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.data.managers.processing.g invoke() {
            com.appsamurai.storyly.data.managers.processing.g gVar = new com.appsamurai.storyly.data.managers.processing.g(this.a, this.b.getStorylyVerticalFeedInit(), this.b.getReelsTracker());
            STRVerticalFeedView sTRVerticalFeedView = this.b;
            gVar.i = new com.appsamurai.storyly.verticalfeed.core.d(sTRVerticalFeedView);
            gVar.h = new com.appsamurai.storyly.verticalfeed.core.e(sTRVerticalFeedView);
            gVar.g = new com.appsamurai.storyly.verticalfeed.core.f(sTRVerticalFeedView);
            return gVar;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(Context context, STRVerticalFeedView sTRVerticalFeedView) {
            super(0);
            this.a = context;
            this.b = sTRVerticalFeedView;
        }
    }

    public static final class m extends Lambda implements Function2<i0, Integer, Unit> {
        @Override // kotlin.jvm.functions.Function2
        public final Unit invoke(i0 i0Var, Integer num) {
            int iIntValue = num.intValue();
            Intrinsics.checkNotNullParameter(i0Var, "");
            STRVerticalFeedView.this.updateOrientation(iIntValue);
            if (STRVerticalFeedView.this.getContext().getResources().getConfiguration().orientation == 1 && !STRVerticalFeedView.this.isStorylyPlaying) {
                STRVerticalFeedView.this.previousSelectedStorylyGroupIndex = null;
                STRVerticalFeedView.showPreview$default(STRVerticalFeedView.this, iIntValue, null, null, null, false, 30, null);
            }
            return Unit.INSTANCE;
        }

        public m() {
            super(2);
        }
    }

    public static final class n extends Lambda implements Function0<Boolean> {
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(STRVerticalFeedView.this.getVisibilityChecker().c());
        }

        public n() {
            super(0);
        }
    }

    public static final class o extends Lambda implements Function0<Unit> {
        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            STRVerticalFeedView.this.getReelsDataManager().k();
            return Unit.INSTANCE;
        }

        public o() {
            super(0);
        }
    }

    public static final class p extends Lambda implements Function0<com.appsamurai.storyly.analytics.f> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ STRVerticalFeedView b;

        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.analytics.f invoke() {
            return new com.appsamurai.storyly.analytics.f(this.a, new com.appsamurai.storyly.verticalfeed.core.g(this.b), new com.appsamurai.storyly.verticalfeed.core.h(this.b));
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(Context context, STRVerticalFeedView sTRVerticalFeedView) {
            super(0);
            this.a = context;
            this.b = sTRVerticalFeedView;
        }
    }

    public static final class q extends Lambda implements Function0<com.appsamurai.storyly.data.managers.storage.d> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.data.managers.storage.d invoke() {
            return new com.appsamurai.storyly.data.managers.storage.d(this.a, null, 2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class r extends Lambda implements Function1<i0, Unit> {
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(i0 i0Var) {
            i0 i0Var2 = i0Var;
            Intrinsics.checkNotNullParameter(i0Var2, "");
            STRVerticalFeedView.this.getAdViewManager().a(i0Var2);
            return Unit.INSTANCE;
        }

        public r() {
            super(1);
        }
    }

    public static final class s extends Lambda implements Function1<Story, Unit> {
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Story story) {
            Story story2 = story;
            Intrinsics.checkNotNullParameter(story2, "");
            StorylyVerticalFeedListener storylyVerticalFeedListener = STRVerticalFeedView.this.getStorylyVerticalFeedListener();
            if (storylyVerticalFeedListener != null) {
                storylyVerticalFeedListener.verticalFeedActionClicked(STRVerticalFeedView.this, com.appsamurai.storyly.analytics.b.a(story2));
            }
            return Unit.INSTANCE;
        }

        public s() {
            super(1);
        }
    }

    public static final class t extends Lambda implements Function3<StoryGroup, Story, StoryComponent, Unit> {
        @Override // kotlin.jvm.functions.Function3
        public final Unit invoke(StoryGroup storyGroup, Story story, StoryComponent storyComponent) {
            StoryGroup storyGroup2 = storyGroup;
            Story story2 = story;
            StoryComponent storyComponent2 = storyComponent;
            Intrinsics.checkNotNullParameter(storyGroup2, "");
            Intrinsics.checkNotNullParameter(story2, "");
            Intrinsics.checkNotNullParameter(storyComponent2, "");
            StorylyVerticalFeedListener storylyVerticalFeedListener = STRVerticalFeedView.this.getStorylyVerticalFeedListener();
            if (storylyVerticalFeedListener != null) {
                storylyVerticalFeedListener.verticalFeedUserInteracted(STRVerticalFeedView.this, com.appsamurai.storyly.analytics.b.a(storyGroup2), com.appsamurai.storyly.analytics.b.a(story2), com.appsamurai.storyly.analytics.b.a(storyComponent2));
            }
            com.appsamurai.storyly.data.managers.processing.g reelsDataManager = STRVerticalFeedView.this.getReelsDataManager();
            com.appsamurai.storyly.verticalfeed.a aVar = STRVerticalFeedView.this.reelsDialog;
            reelsDataManager.a(storyComponent2, aVar == null ? null : aVar.d());
            return Unit.INSTANCE;
        }

        public t() {
            super(3);
        }
    }

    public final /* synthetic */ class u extends FunctionReferenceImpl implements Function1<m0, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(m0 m0Var) {
            return Boolean.valueOf(((com.appsamurai.storyly.data.managers.processing.g) this.receiver).a(m0Var));
        }

        public u(Object obj) {
            super(1, obj, com.appsamurai.storyly.data.managers.processing.g.class, "updateStoryCondition", "updateStoryCondition$storyly_release(Lcom/appsamurai/storyly/data/StorylyItem;)Z", 0);
        }
    }

    public final /* synthetic */ class v extends FunctionReferenceImpl implements Function2<i0, m0, Unit> {
        @Override // kotlin.jvm.functions.Function2
        public final Unit invoke(i0 i0Var, m0 m0Var) {
            ((com.appsamurai.storyly.data.managers.processing.g) this.receiver).a(i0Var, m0Var);
            return Unit.INSTANCE;
        }

        public v(Object obj) {
            super(2, obj, com.appsamurai.storyly.data.managers.processing.g.class, "updateStoryProducts", "updateStoryProducts(Lcom/appsamurai/storyly/data/StorylyGroupItem;Lcom/appsamurai/storyly/data/StorylyItem;)V", 0);
        }
    }

    public static final class w extends Lambda implements Function4<StorylyEvent, STRProductItem, Function1<? super STRProductItem, ? extends Unit>, Function1<? super STRWishlistEventResult, ? extends Unit>, Unit> {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function4
        public final Unit invoke(StorylyEvent storylyEvent, STRProductItem sTRProductItem, Function1<? super STRProductItem, ? extends Unit> function1, Function1<? super STRWishlistEventResult, ? extends Unit> function12) {
            StorylyEvent storylyEvent2 = storylyEvent;
            STRProductItem sTRProductItem2 = sTRProductItem;
            Function1<? super STRWishlistEventResult, ? extends Unit> function13 = function12;
            Intrinsics.checkNotNullParameter(storylyEvent2, "");
            com.appsamurai.storyly.verticalfeed.core.i iVar = new com.appsamurai.storyly.verticalfeed.core.i(STRVerticalFeedView.this, function1);
            StorylyVerticalFeedProductListener storylyVerticalFeedProductListener = STRVerticalFeedView.this.getStorylyVerticalFeedProductListener();
            if (storylyVerticalFeedProductListener != 0) {
                storylyVerticalFeedProductListener.verticalFeedUpdateWishlistEvent(STRVerticalFeedView.this, sTRProductItem2, com.appsamurai.storyly.analytics.b.a(storylyEvent2), iVar, function13);
            }
            return Unit.INSTANCE;
        }

        public w() {
            super(4);
        }
    }

    public static final class x extends Lambda implements Function1<STRCart, Unit> {
        public final /* synthetic */ com.appsamurai.storyly.verticalfeed.a a;

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(STRCart sTRCart) {
            com.appsamurai.storyly.verticalfeed.a aVar = this.a;
            aVar.g.setValue(aVar, com.appsamurai.storyly.verticalfeed.a.k[1], sTRCart);
            return Unit.INSTANCE;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public x(com.appsamurai.storyly.verticalfeed.a aVar) {
            super(1);
            this.a = aVar;
        }
    }

    public static final class z extends Lambda implements Function0<Unit> {
        public final /* synthetic */ List<i0> b;
        public final /* synthetic */ VFPlayMode c;
        public final /* synthetic */ int d;
        public final /* synthetic */ StorylyDialogFragment e;

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            StorylyVerticalFeedListener storylyVerticalFeedListener = STRVerticalFeedView.this.getStorylyVerticalFeedListener();
            if (storylyVerticalFeedListener != null) {
                storylyVerticalFeedListener.verticalFeedShown(STRVerticalFeedView.this);
            }
            com.appsamurai.storyly.verticalfeed.a aVar = STRVerticalFeedView.this.reelsDialog;
            if (aVar != null) {
                aVar.a(CollectionsKt.toMutableList((Collection) this.b));
            }
            com.appsamurai.storyly.verticalfeed.a aVar2 = STRVerticalFeedView.this.reelsDialog;
            if (aVar2 != null) {
                aVar2.b = this.c;
            }
            com.appsamurai.storyly.verticalfeed.a aVar3 = STRVerticalFeedView.this.reelsDialog;
            if (aVar3 != null) {
                aVar3.a(Integer.valueOf(this.d));
            }
            this.e.setOnFragmentStart$storyly_release(null);
            return Unit.INSTANCE;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public z(List<i0> list, VFPlayMode vFPlayMode, int i, StorylyDialogFragment storylyDialogFragment) {
            super(0);
            this.b = list;
            this.c = vFPlayMode;
            this.d = i;
            this.e = storylyDialogFragment;
        }
    }
}
