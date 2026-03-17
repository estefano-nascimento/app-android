package com.xpinc.soma.dialog;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.xpinc.soma.progress.SomaProgressView;
import com.xpinc.soma.utils.ContextExtensionKt;
import com.xpinc.soma.utils.ViewExtentionKt;
import com.xpinc.soma.view.StateComponent;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b9\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\bl\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0011\u001a\u00020\f2\b\u0010\u0004\u001a\u0004\u0018\u00010\u000f2\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0014\u0010\u0015R\u0015\u0010\r\u001a\u00020\u00168CX\u0082\u0084\u0002¢\u0006\u0006\n\u0004\b\r\u0010\u0017R\u0015\u0010\u0019\u001a\u00020\u00188CX\u0082\u0084\u0002¢\u0006\u0006\n\u0004\b\u0011\u0010\u0017R*\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00078\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R*\u0010\"\u001a\u00020!2\u0006\u0010\u001a\u001a\u00020!8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R*\u0010(\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010\u001c\u001a\u0004\b)\u0010\u001e\"\u0004\b*\u0010 R*\u0010+\u001a\u00020!2\u0006\u0010\u001a\u001a\u00020!8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b+\u0010#\u001a\u0004\b,\u0010%\"\u0004\b-\u0010'R>\u0010.\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u00102\u0010\u0010\u001a\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u00108\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R.\u00104\u001a\u0004\u0018\u00010\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u00138\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R*\u0010:\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b:\u0010\u001c\u001a\u0004\b;\u0010\u001e\"\u0004\b<\u0010 R.\u0010>\u001a\u0004\u0018\u00010=2\b\u0010\u001a\u001a\u0004\u0018\u00010=8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR*\u0010D\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bD\u0010\u001c\u001a\u0004\bE\u0010\u001e\"\u0004\bF\u0010 R*\u0010G\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bG\u0010\u001c\u001a\u0004\bH\u0010\u001e\"\u0004\bI\u0010 R*\u0010J\u001a\u00020!2\u0006\u0010\u001a\u001a\u00020!8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bJ\u0010#\u001a\u0004\bK\u0010%\"\u0004\bL\u0010'R*\u0010M\u001a\u00020!2\u0006\u0010\u001a\u001a\u00020!8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bM\u0010#\u001a\u0004\bN\u0010%\"\u0004\bO\u0010'R*\u0010P\u001a\u00020!2\u0006\u0010\u001a\u001a\u00020!8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bP\u0010#\u001a\u0004\bQ\u0010%\"\u0004\bR\u0010'R*\u0010S\u001a\u00020!2\u0006\u0010\u001a\u001a\u00020!8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bS\u0010#\u001a\u0004\bT\u0010%\"\u0004\bU\u0010'R*\u0010V\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bV\u0010\u001c\u001a\u0004\bW\u0010\u001e\"\u0004\bX\u0010 R.\u0010Y\u001a\u0004\u0018\u00010=2\b\u0010\u001a\u001a\u0004\u0018\u00010=8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bY\u0010?\u001a\u0004\bZ\u0010A\"\u0004\b[\u0010CR*\u0010\\\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\\\u0010\u001c\u001a\u0004\b]\u0010\u001e\"\u0004\b^\u0010 R*\u0010_\u001a\u00020!2\u0006\u0010\u001a\u001a\u00020!8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b_\u0010#\u001a\u0004\b`\u0010%\"\u0004\ba\u0010'R*\u0010b\u001a\u00020!2\u0006\u0010\u001a\u001a\u00020!8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bb\u0010#\u001a\u0004\bc\u0010%\"\u0004\bd\u0010'R*\u0010e\u001a\u00020!2\u0006\u0010\u001a\u001a\u00020!8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\be\u0010#\u001a\u0004\bf\u0010%\"\u0004\bg\u0010'R*\u0010h\u001a\u00020!2\u0006\u0010\u001a\u001a\u00020!8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bh\u0010#\u001a\u0004\bi\u0010%\"\u0004\bj\u0010'R*\u0010k\u001a\u00020!2\u0006\u0010\u001a\u001a\u00020!8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bk\u0010#\u001a\u0004\bl\u0010%\"\u0004\bm\u0010'R*\u0010n\u001a\u00020!2\u0006\u0010\u001a\u001a\u00020!8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bn\u0010#\u001a\u0004\bo\u0010%\"\u0004\bp\u0010'R*\u0010q\u001a\u00020!2\u0006\u0010\u001a\u001a\u00020!8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bq\u0010#\u001a\u0004\br\u0010%\"\u0004\bs\u0010'R*\u0010t\u001a\u00020!2\u0006\u0010\u001a\u001a\u00020!8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bt\u0010#\u001a\u0004\bu\u0010%\"\u0004\bv\u0010'R*\u0010x\u001a\u00020w2\u0006\u0010\u001a\u001a\u00020w8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R2\u0010~\u001a\u0004\u0018\u00010\u000f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u000f8\u0007@GX\u0087\u000e¢\u0006\u0016\n\u0004\b~\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001R7\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0084\u00012\t\u0010\u001a\u001a\u0005\u0018\u00010\u0084\u00018\u0007@GX\u0087\u000e¢\u0006\u0018\n\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001\"\u0006\b\u0089\u0001\u0010\u008a\u0001R.\u0010\u008b\u0001\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b\u008b\u0001\u0010\u001c\u001a\u0005\b\u008c\u0001\u0010\u001e\"\u0005\b\u008d\u0001\u0010 R.\u0010\u008e\u0001\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b\u008e\u0001\u0010\u001c\u001a\u0005\b\u008f\u0001\u0010\u001e\"\u0005\b\u0090\u0001\u0010 R.\u0010\u0091\u0001\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b\u0091\u0001\u0010\u001c\u001a\u0005\b\u0092\u0001\u0010\u001e\"\u0005\b\u0093\u0001\u0010 R.\u0010\u0094\u0001\u001a\u00020!2\u0006\u0010\u001a\u001a\u00020!8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b\u0094\u0001\u0010#\u001a\u0005\b\u0095\u0001\u0010%\"\u0005\b\u0096\u0001\u0010'R.\u0010\u0097\u0001\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b\u0097\u0001\u0010\u001c\u001a\u0005\b\u0098\u0001\u0010\u001e\"\u0005\b\u0099\u0001\u0010 R.\u0010\u009a\u0001\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b\u009a\u0001\u0010\u001c\u001a\u0005\b\u009b\u0001\u0010\u001e\"\u0005\b\u009c\u0001\u0010 R2\u0010\u009d\u0001\u001a\u0004\u0018\u00010=2\b\u0010\u001a\u001a\u0004\u0018\u00010=8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b\u009d\u0001\u0010?\u001a\u0005\b\u009e\u0001\u0010A\"\u0005\b\u009f\u0001\u0010CR4\u0010 \u0001\u001a\u0004\u0018\u00010\u000f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u000f8\u0007@GX\u0087\u000e¢\u0006\u0017\n\u0005\b \u0001\u0010\u007f\u001a\u0006\b¡\u0001\u0010\u0081\u0001\"\u0006\b¢\u0001\u0010\u0083\u0001R.\u0010£\u0001\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b£\u0001\u0010\u001c\u001a\u0005\b¤\u0001\u0010\u001e\"\u0005\b¥\u0001\u0010 R.\u0010¦\u0001\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b¦\u0001\u0010\u001c\u001a\u0005\b§\u0001\u0010\u001e\"\u0005\b¨\u0001\u0010 R.\u0010©\u0001\u001a\u00020!2\u0006\u0010\u001a\u001a\u00020!8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b©\u0001\u0010#\u001a\u0005\bª\u0001\u0010%\"\u0005\b«\u0001\u0010'R.\u0010¬\u0001\u001a\u00020!2\u0006\u0010\u001a\u001a\u00020!8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b¬\u0001\u0010#\u001a\u0005\b\u00ad\u0001\u0010%\"\u0005\b®\u0001\u0010'R.\u0010¯\u0001\u001a\u00020!2\u0006\u0010\u001a\u001a\u00020!8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b¯\u0001\u0010#\u001a\u0005\b°\u0001\u0010%\"\u0005\b±\u0001\u0010'R.\u0010²\u0001\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b²\u0001\u0010\u001c\u001a\u0005\b³\u0001\u0010\u001e\"\u0005\b´\u0001\u0010 R.\u0010µ\u0001\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\bµ\u0001\u0010\u001c\u001a\u0005\b¶\u0001\u0010\u001e\"\u0005\b·\u0001\u0010 R.\u0010¸\u0001\u001a\u00020!2\u0006\u0010\u001a\u001a\u00020!8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b¸\u0001\u0010#\u001a\u0005\b¹\u0001\u0010%\"\u0005\bº\u0001\u0010'R.\u0010»\u0001\u001a\u00020!2\u0006\u0010\u001a\u001a\u00020!8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b»\u0001\u0010#\u001a\u0005\b¼\u0001\u0010%\"\u0005\b½\u0001\u0010'R.\u0010¾\u0001\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b¾\u0001\u0010\u001c\u001a\u0005\b¿\u0001\u0010\u001e\"\u0005\bÀ\u0001\u0010 R.\u0010Á\u0001\u001a\u00020!2\u0006\u0010\u001a\u001a\u00020!8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\bÁ\u0001\u0010#\u001a\u0005\bÂ\u0001\u0010%\"\u0005\bÃ\u0001\u0010'R.\u0010Ä\u0001\u001a\u00020!2\u0006\u0010\u001a\u001a\u00020!8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\bÄ\u0001\u0010#\u001a\u0005\bÅ\u0001\u0010%\"\u0005\bÆ\u0001\u0010'R.\u0010Ç\u0001\u001a\u00020!2\u0006\u0010\u001a\u001a\u00020!8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\bÇ\u0001\u0010#\u001a\u0005\bÈ\u0001\u0010%\"\u0005\bÉ\u0001\u0010'R.\u0010Ê\u0001\u001a\u00020!2\u0006\u0010\u001a\u001a\u00020!8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\bÊ\u0001\u0010#\u001a\u0005\bË\u0001\u0010%\"\u0005\bÌ\u0001\u0010'R.\u0010Í\u0001\u001a\u00020!2\u0006\u0010\u001a\u001a\u00020!8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\bÍ\u0001\u0010#\u001a\u0005\bÎ\u0001\u0010%\"\u0005\bÏ\u0001\u0010'R.\u0010Ð\u0001\u001a\u00020!2\u0006\u0010\u001a\u001a\u00020!8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\bÐ\u0001\u0010#\u001a\u0005\bÑ\u0001\u0010%\"\u0005\bÒ\u0001\u0010'R.\u0010Ó\u0001\u001a\u00020!2\u0006\u0010\u001a\u001a\u00020!8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\bÓ\u0001\u0010#\u001a\u0005\bÔ\u0001\u0010%\"\u0005\bÕ\u0001\u0010'R.\u0010Ö\u0001\u001a\u00020!2\u0006\u0010\u001a\u001a\u00020!8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\bÖ\u0001\u0010#\u001a\u0005\b×\u0001\u0010%\"\u0005\bØ\u0001\u0010'R.\u0010Ù\u0001\u001a\u00020!2\u0006\u0010\u001a\u001a\u00020!8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\bÙ\u0001\u0010#\u001a\u0005\bÚ\u0001\u0010%\"\u0005\bÛ\u0001\u0010'R.\u0010Ü\u0001\u001a\u00020!2\u0006\u0010\u001a\u001a\u00020!8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\bÜ\u0001\u0010#\u001a\u0005\bÝ\u0001\u0010%\"\u0005\bÞ\u0001\u0010'R.\u0010ß\u0001\u001a\u00020!2\u0006\u0010\u001a\u001a\u00020!8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\bß\u0001\u0010#\u001a\u0005\bà\u0001\u0010%\"\u0005\bá\u0001\u0010'R.\u0010â\u0001\u001a\u00020!2\u0006\u0010\u001a\u001a\u00020!8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\bâ\u0001\u0010#\u001a\u0005\bã\u0001\u0010%\"\u0005\bä\u0001\u0010'R.\u0010å\u0001\u001a\u00020!2\u0006\u0010\u001a\u001a\u00020!8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\bå\u0001\u0010#\u001a\u0005\bæ\u0001\u0010%\"\u0005\bç\u0001\u0010'R.\u0010è\u0001\u001a\u00020!2\u0006\u0010\u001a\u001a\u00020!8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\bè\u0001\u0010#\u001a\u0005\bé\u0001\u0010%\"\u0005\bê\u0001\u0010'R.\u0010ë\u0001\u001a\u00020!2\u0006\u0010\u001a\u001a\u00020!8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\bë\u0001\u0010#\u001a\u0005\bì\u0001\u0010%\"\u0005\bí\u0001\u0010'R.\u0010î\u0001\u001a\u00020w2\u0006\u0010\u001a\u001a\u00020w8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\bî\u0001\u0010y\u001a\u0005\bï\u0001\u0010{\"\u0005\bð\u0001\u0010}R3\u0010ò\u0001\u001a\u00030ñ\u00012\u0007\u0010\u001a\u001a\u00030ñ\u00018\u0017@WX\u0097\u000e¢\u0006\u0018\n\u0006\bò\u0001\u0010ó\u0001\u001a\u0006\bô\u0001\u0010õ\u0001\"\u0006\bö\u0001\u0010÷\u0001R&\u0010ø\u0001\u001a\u00020\u00138\u0017@\u0017X\u0097.¢\u0006\u0015\n\u0005\bø\u0001\u00105\u001a\u0005\bù\u0001\u00107\"\u0005\bú\u0001\u00109"}, d2 = {"Lcom/xpinc/soma/dialog/SomaDialog;", "Landroid/widget/LinearLayout;", "Lcom/xpinc/soma/view/StateComponent;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "ColorUtilsCompanion", "()V", "", "Lkotlin/Function0;", "IsEnabledMessageCompanion", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "Landroid/view/View;", "onVisibilityChanged", "(Landroid/view/View;I)V", "Lcom/xpinc/soma/dialog/SomaDialogNormal;", "Lkotlin/Lazy;", "Lcom/xpinc/soma/dialog/SomaDialogSkeleton;", "ColorUtils", "value", "infoViewBackgroundColor", "I", "getInfoViewBackgroundColor", "()I", "setInfoViewBackgroundColor", "(I)V", "", "infoViewBackgroundRadius", CoreConstants.Wrapper.Type.FLUTTER, "getInfoViewBackgroundRadius", "()F", "setInfoViewBackgroundRadius", "(F)V", "infoViewBackgroundBorderColor", "getInfoViewBackgroundBorderColor", "setInfoViewBackgroundBorderColor", "infoViewBackgroundBorderSize", "getInfoViewBackgroundBorderSize", "setInfoViewBackgroundBorderSize", "actionListener", "Lkotlin/jvm/functions/Function0;", "getActionListener", "()Lkotlin/jvm/functions/Function0;", "setActionListener", "(Lkotlin/jvm/functions/Function0;)V", "contentView", "Landroid/view/View;", "getContentView", "()Landroid/view/View;", "setContentView", "(Landroid/view/View;)V", "infoIcon", "getInfoIcon", "setInfoIcon", "Landroid/graphics/drawable/Drawable;", "infoIconDrawable", "Landroid/graphics/drawable/Drawable;", "getInfoIconDrawable", "()Landroid/graphics/drawable/Drawable;", "setInfoIconDrawable", "(Landroid/graphics/drawable/Drawable;)V", "infoIconRes", "getInfoIconRes", "setInfoIconRes", "infoIconColor", "getInfoIconColor", "setInfoIconColor", "infoIconWidth", "getInfoIconWidth", "setInfoIconWidth", "infoIconHeight", "getInfoIconHeight", "setInfoIconHeight", "infoIconMarginStart", "getInfoIconMarginStart", "setInfoIconMarginStart", "infoIconMarginEnd", "getInfoIconMarginEnd", "setInfoIconMarginEnd", "actionIcon", "getActionIcon", "setActionIcon", "actionIconDrawable", "getActionIconDrawable", "setActionIconDrawable", "actionIconColor", "getActionIconColor", "setActionIconColor", "actionIconWidth", "getActionIconWidth", "setActionIconWidth", "actionIconHeight", "getActionIconHeight", "setActionIconHeight", "actionIconMarginStart", "getActionIconMarginStart", "setActionIconMarginStart", "actionIconMarginEnd", "getActionIconMarginEnd", "setActionIconMarginEnd", "containerMarginTop", "getContainerMarginTop", "setContainerMarginTop", "containerMarginStart", "getContainerMarginStart", "setContainerMarginStart", "containerMarginEnd", "getContainerMarginEnd", "setContainerMarginEnd", "containerMarginBottom", "getContainerMarginBottom", "setContainerMarginBottom", "", "showMessage", "Z", "getShowMessage", "()Z", "setShowMessage", "(Z)V", "message", "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", "setMessage", "(Ljava/lang/String;)V", "Landroid/text/Spannable;", "spannableMessage", "Landroid/text/Spannable;", "getSpannableMessage", "()Landroid/text/Spannable;", "setSpannableMessage", "(Landroid/text/Spannable;)V", "messageStyle", "getMessageStyle", "setMessageStyle", "messageTextColor", "getMessageTextColor", "setMessageTextColor", "messageLineSpacingExtra", "getMessageLineSpacingExtra", "setMessageLineSpacingExtra", "linkTextMarginTop", "getLinkTextMarginTop", "setLinkTextMarginTop", "linkTextColor", "getLinkTextColor", "setLinkTextColor", "image", "getImage", "setImage", "imageDrawable", "getImageDrawable", "setImageDrawable", "title", "getTitle", "setTitle", "titleStyle", "getTitleStyle", "setTitleStyle", "titleTextColor", "getTitleTextColor", "setTitleTextColor", "titleMarginStart", "getTitleMarginStart", "setTitleMarginStart", "titleMarginEnd", "getTitleMarginEnd", "setTitleMarginEnd", "contentViewMarginTop", "getContentViewMarginTop", "setContentViewMarginTop", "componentColorSkeleton", "getComponentColorSkeleton", "setComponentColorSkeleton", "backgroundComponentSkeleton", "getBackgroundComponentSkeleton", "setBackgroundComponentSkeleton", "infoIconSizeSkeleton", "getInfoIconSizeSkeleton", "setInfoIconSizeSkeleton", "infoIconBorderSizeSkeleton", "getInfoIconBorderSizeSkeleton", "setInfoIconBorderSizeSkeleton", "infoIconBorderColorSkeleton", "getInfoIconBorderColorSkeleton", "setInfoIconBorderColorSkeleton", "infoIconMarginStartSkeleton", "getInfoIconMarginStartSkeleton", "setInfoIconMarginStartSkeleton", "infoIconMarginEndSkeleton", "getInfoIconMarginEndSkeleton", "setInfoIconMarginEndSkeleton", "infoIconMarginTopSkeleton", "getInfoIconMarginTopSkeleton", "setInfoIconMarginTopSkeleton", "titleMarginStartSkeleton", "getTitleMarginStartSkeleton", "setTitleMarginStartSkeleton", "titleMarginEndSkeleton", "getTitleMarginEndSkeleton", "setTitleMarginEndSkeleton", "titleHeightSkeleton", "getTitleHeightSkeleton", "setTitleHeightSkeleton", "messageMarginTopSkeleton", "getMessageMarginTopSkeleton", "setMessageMarginTopSkeleton", "messageMarginStartSkeleton", "getMessageMarginStartSkeleton", "setMessageMarginStartSkeleton", "messageMarginEndSkeleton", "getMessageMarginEndSkeleton", "setMessageMarginEndSkeleton", "messageHeightSkeleton", "getMessageHeightSkeleton", "setMessageHeightSkeleton", "containerMarginTopSkeleton", "getContainerMarginTopSkeleton", "setContainerMarginTopSkeleton", "containerMarginBottomSkeleton", "getContainerMarginBottomSkeleton", "setContainerMarginBottomSkeleton", "containerMarginStartSkeleton", "getContainerMarginStartSkeleton", "setContainerMarginStartSkeleton", "containerMarginEndSkeleton", "getContainerMarginEndSkeleton", "setContainerMarginEndSkeleton", "containerHeightSkeleton", "getContainerHeightSkeleton", "setContainerHeightSkeleton", "showTimer", "getShowTimer", "setShowTimer", "Lcom/xpinc/soma/view/StateComponent$State;", "currentState", "Lcom/xpinc/soma/view/StateComponent$State;", "getCurrentState", "()Lcom/xpinc/soma/view/StateComponent$State;", "setCurrentState", "(Lcom/xpinc/soma/view/StateComponent$State;)V", "currentView", "getCurrentView", "setCurrentView"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaDialog extends LinearLayout implements StateComponent {
    private final Lazy ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy ColorUtils;
    private int actionIcon;
    private int actionIconColor;
    private Drawable actionIconDrawable;
    private float actionIconHeight;
    private float actionIconMarginEnd;
    private float actionIconMarginStart;
    private float actionIconWidth;
    private Function0<Unit> actionListener;
    private int backgroundComponentSkeleton;
    private int componentColorSkeleton;
    private float containerHeightSkeleton;
    private float containerMarginBottom;
    private float containerMarginBottomSkeleton;
    private float containerMarginEnd;
    private float containerMarginEndSkeleton;
    private float containerMarginStart;
    private float containerMarginStartSkeleton;
    private float containerMarginTop;
    private float containerMarginTopSkeleton;
    private View contentView;
    private float contentViewMarginTop;
    private StateComponent.State currentState;
    public View currentView;
    private int image;
    private Drawable imageDrawable;
    private int infoIcon;
    private int infoIconBorderColorSkeleton;
    private float infoIconBorderSizeSkeleton;
    private int infoIconColor;
    private Drawable infoIconDrawable;
    private float infoIconHeight;
    private float infoIconMarginEnd;
    private float infoIconMarginEndSkeleton;
    private float infoIconMarginStart;
    private float infoIconMarginStartSkeleton;
    private float infoIconMarginTopSkeleton;
    private int infoIconRes;
    private float infoIconSizeSkeleton;
    private float infoIconWidth;
    private int infoViewBackgroundBorderColor;
    private float infoViewBackgroundBorderSize;
    private int infoViewBackgroundColor;
    private float infoViewBackgroundRadius;
    private int linkTextColor;
    private float linkTextMarginTop;
    private String message;
    private float messageHeightSkeleton;
    private int messageLineSpacingExtra;
    private float messageMarginEndSkeleton;
    private float messageMarginStartSkeleton;
    private float messageMarginTopSkeleton;
    private int messageStyle;
    private int messageTextColor;
    private boolean showMessage;
    private boolean showTimer;
    private Spannable spannableMessage;
    private String title;
    private float titleHeightSkeleton;
    private float titleMarginEnd;
    private float titleMarginEndSkeleton;
    private float titleMarginStart;
    private float titleMarginStartSkeleton;
    private int titleStyle;
    private int titleTextColor;

    public /* synthetic */ SomaDialog(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.ColorUtils : i, (i3 & 8) != 0 ? R.style.ColorUtilsCompanion : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaDialog(final Context context, final AttributeSet attributeSet, final int i, final int i2) {
        super(new ContextThemeWrapper(context, i2), attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        Lazy lazy = LazyKt.lazy(new Function0() { // from class: com.xpinc.soma.dialog.SomaDialog$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaDialog.ColorUtils(context, attributeSet, i, i2);
            }
        });
        this.ColorUtilsCompanion = lazy;
        this.ColorUtils = LazyKt.lazy(new Function0() { // from class: com.xpinc.soma.dialog.SomaDialog$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaDialog.IsEnabledMessage(context, attributeSet, i, i2);
            }
        });
        this.contentView = ((SomaDialogNormal) lazy.getValue()).getContentView();
        this.showMessage = true;
        this.message = ContextExtensionKt.IsEnabledMessage(context);
        this.showTimer = true;
        this.currentState = StateComponent.State.ColorUtilsCompanion;
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        ColorUtilsCompanion();
    }

    public final void setInfoViewBackgroundColor(int i) {
        this.infoViewBackgroundColor = i;
        ((SomaDialogNormal) this.ColorUtilsCompanion.getValue()).setInfoViewBackgroundColor(i);
    }

    public final void setInfoViewBackgroundRadius(float f) {
        this.infoViewBackgroundRadius = f;
        ((SomaDialogNormal) this.ColorUtilsCompanion.getValue()).setInfoViewBackgroundRadius(f);
    }

    public final void setInfoViewBackgroundBorderColor(int i) {
        this.infoViewBackgroundBorderColor = i;
        ((SomaDialogNormal) this.ColorUtilsCompanion.getValue()).setInfoViewBackgroundBorderColor(i);
    }

    public final void setInfoViewBackgroundBorderSize(float f) {
        this.infoViewBackgroundBorderSize = f;
        ((SomaDialogNormal) this.ColorUtilsCompanion.getValue()).setInfoViewBackgroundBorderSize(f);
    }

    public final void setActionListener(Function0<Unit> function0) {
        this.actionListener = function0;
        ((SomaDialogNormal) this.ColorUtilsCompanion.getValue()).setActionListener(function0);
    }

    public final void setContentView(View view) {
        this.contentView = view;
        ((SomaDialogNormal) this.ColorUtilsCompanion.getValue()).setContentView(view);
    }

    public final void setInfoIcon(int i) {
        this.infoIcon = i;
        ((SomaDialogNormal) this.ColorUtilsCompanion.getValue()).setInfoIcon(i);
    }

    public final void setInfoIconDrawable(Drawable drawable) {
        this.infoIconDrawable = drawable;
        ((SomaDialogNormal) this.ColorUtilsCompanion.getValue()).setInfoIconDrawable(drawable);
    }

    public final void setInfoIconRes(int i) {
        this.infoIconRes = i;
        ((SomaDialogNormal) this.ColorUtilsCompanion.getValue()).setInfoIconRes(i);
    }

    public final void setInfoIconColor(int i) {
        this.infoIconColor = i;
        ((SomaDialogNormal) this.ColorUtilsCompanion.getValue()).setInfoIconColor(i);
    }

    public final void setInfoIconWidth(float f) {
        this.infoIconWidth = f;
        ((SomaDialogNormal) this.ColorUtilsCompanion.getValue()).setInfoIconWidth(f);
    }

    public final void setInfoIconHeight(float f) {
        this.infoIconHeight = f;
        ((SomaDialogNormal) this.ColorUtilsCompanion.getValue()).setInfoIconHeight(f);
    }

    public final void setInfoIconMarginStart(float f) {
        this.infoIconMarginStart = f;
        ((SomaDialogNormal) this.ColorUtilsCompanion.getValue()).setInfoIconMarginStart(f);
    }

    public final void setInfoIconMarginEnd(float f) {
        this.infoIconMarginEnd = f;
        ((SomaDialogNormal) this.ColorUtilsCompanion.getValue()).setInfoIconMarginEnd(f);
    }

    public final void setActionIcon(int i) {
        this.actionIcon = i;
        ((SomaDialogNormal) this.ColorUtilsCompanion.getValue()).setActionIcon(i);
    }

    public final void setActionIconDrawable(Drawable drawable) {
        this.actionIconDrawable = drawable;
        ((SomaDialogNormal) this.ColorUtilsCompanion.getValue()).setActionIconDrawable(drawable);
    }

    public final void setActionIconColor(int i) {
        this.actionIconColor = i;
        ((SomaDialogNormal) this.ColorUtilsCompanion.getValue()).setActionIconColor(i);
    }

    public final void setActionIconWidth(float f) {
        this.actionIconWidth = f;
        ((SomaDialogNormal) this.ColorUtilsCompanion.getValue()).setActionIconWidth(f);
    }

    public final void setActionIconHeight(float f) {
        this.actionIconHeight = f;
        ((SomaDialogNormal) this.ColorUtilsCompanion.getValue()).setActionIconHeight(f);
    }

    public final void setActionIconMarginStart(float f) {
        this.actionIconMarginStart = f;
        ((SomaDialogNormal) this.ColorUtilsCompanion.getValue()).setActionIconMarginStart(f);
    }

    public final void setActionIconMarginEnd(float f) {
        this.actionIconMarginEnd = f;
        ((SomaDialogNormal) this.ColorUtilsCompanion.getValue()).setActionIconMarginEnd(f);
    }

    public final void setContainerMarginTop(float f) {
        this.containerMarginTop = f;
        ((SomaDialogNormal) this.ColorUtilsCompanion.getValue()).setContainerMarginTop(f);
    }

    public final void setContainerMarginStart(float f) {
        this.containerMarginStart = f;
        ((SomaDialogNormal) this.ColorUtilsCompanion.getValue()).setContainerMarginEnd(f);
    }

    public final void setContainerMarginEnd(float f) {
        this.containerMarginEnd = f;
        ((SomaDialogNormal) this.ColorUtilsCompanion.getValue()).setContainerMarginStart(f);
    }

    public final void setContainerMarginBottom(float f) {
        this.containerMarginBottom = f;
        ((SomaDialogNormal) this.ColorUtilsCompanion.getValue()).setContainerMarginBottom(f);
    }

    public final void setShowMessage(boolean z) {
        this.showMessage = z;
        ((SomaDialogNormal) this.ColorUtilsCompanion.getValue()).setShowMessage(z);
    }

    public final void setMessage(String str) {
        this.message = str;
        ((SomaDialogNormal) this.ColorUtilsCompanion.getValue()).setMessage(str);
    }

    public final void setSpannableMessage(Spannable spannable) {
        this.spannableMessage = spannable;
        ((SomaDialogNormal) this.ColorUtilsCompanion.getValue()).setSpannableMessage(spannable);
    }

    public final void setMessageStyle(int i) {
        this.messageStyle = i;
        ((SomaDialogNormal) this.ColorUtilsCompanion.getValue()).setMessageStyle(i);
    }

    public final void setMessageTextColor(int i) {
        this.messageTextColor = i;
        ((SomaDialogNormal) this.ColorUtilsCompanion.getValue()).setMessageTextColor(i);
    }

    public final void setMessageLineSpacingExtra(int i) {
        this.messageLineSpacingExtra = i;
        ((SomaDialogNormal) this.ColorUtilsCompanion.getValue()).setMessageLineSpacingExtra(i);
    }

    public final void setLinkTextMarginTop(float f) {
        this.linkTextMarginTop = f;
        ((SomaDialogNormal) this.ColorUtilsCompanion.getValue()).setLinkTextMarginTop(f);
    }

    public final void setLinkTextColor(int i) {
        this.linkTextColor = i;
        ((SomaDialogNormal) this.ColorUtilsCompanion.getValue()).setLinkTextColor(i);
    }

    public final void setImage(int i) {
        this.image = i;
        ((SomaDialogNormal) this.ColorUtilsCompanion.getValue()).setImage(i);
    }

    public final void setImageDrawable(Drawable drawable) {
        this.imageDrawable = drawable;
        ((SomaDialogNormal) this.ColorUtilsCompanion.getValue()).setImageDrawable(drawable);
    }

    public final void setTitle(String str) {
        this.title = str;
        ((SomaDialogNormal) this.ColorUtilsCompanion.getValue()).setTitle(str);
    }

    public final void setTitleStyle(int i) {
        this.titleStyle = i;
        ((SomaDialogNormal) this.ColorUtilsCompanion.getValue()).setTitleStyle(i);
    }

    public final void setTitleTextColor(int i) {
        this.titleTextColor = i;
        ((SomaDialogNormal) this.ColorUtilsCompanion.getValue()).setTitleTextColor(i);
    }

    public final void setTitleMarginStart(float f) {
        this.titleMarginStart = f;
        ((SomaDialogNormal) this.ColorUtilsCompanion.getValue()).setTitleMarginStart(f);
    }

    public final void setTitleMarginEnd(float f) {
        this.titleMarginEnd = f;
        ((SomaDialogNormal) this.ColorUtilsCompanion.getValue()).setTitleMarginEnd(f);
    }

    public final void setContentViewMarginTop(float f) {
        this.contentViewMarginTop = f;
        ((SomaDialogNormal) this.ColorUtilsCompanion.getValue()).setContentViewMarginTop(f);
    }

    public final void setComponentColorSkeleton(int i) {
        this.componentColorSkeleton = i;
        ((SomaDialogSkeleton) this.ColorUtils.getValue()).setComponentColorSkeleton(i);
    }

    public final void setBackgroundComponentSkeleton(int i) {
        this.backgroundComponentSkeleton = i;
        ((SomaDialogSkeleton) this.ColorUtils.getValue()).setBackgroundComponentSkeleton(i);
    }

    public final void setInfoIconSizeSkeleton(float f) {
        this.infoIconSizeSkeleton = f;
        ((SomaDialogSkeleton) this.ColorUtils.getValue()).setInfoIconSizeSkeleton(f);
    }

    public final void setInfoIconBorderSizeSkeleton(float f) {
        this.infoIconBorderSizeSkeleton = f;
        ((SomaDialogSkeleton) this.ColorUtils.getValue()).setInfoIconBorderSizeSkeleton(f);
    }

    public final void setInfoIconBorderColorSkeleton(int i) {
        this.infoIconBorderColorSkeleton = i;
        ((SomaDialogSkeleton) this.ColorUtils.getValue()).setInfoIconBorderColorSkeleton(i);
    }

    public final void setInfoIconMarginStartSkeleton(float f) {
        this.infoIconMarginStartSkeleton = f;
        ((SomaDialogSkeleton) this.ColorUtils.getValue()).setInfoIconMarginStartSkeleton(f);
    }

    public final void setInfoIconMarginEndSkeleton(float f) {
        this.infoIconMarginEndSkeleton = f;
        ((SomaDialogSkeleton) this.ColorUtils.getValue()).setInfoIconMarginEndSkeleton(f);
    }

    public final void setInfoIconMarginTopSkeleton(float f) {
        this.infoIconMarginTopSkeleton = f;
        ((SomaDialogSkeleton) this.ColorUtils.getValue()).setInfoIconMarginTopSkeleton(f);
    }

    public final void setTitleMarginStartSkeleton(float f) {
        this.titleMarginStartSkeleton = f;
        ((SomaDialogSkeleton) this.ColorUtils.getValue()).setTitleMarginStartSkeleton(f);
    }

    public final void setTitleMarginEndSkeleton(float f) {
        this.titleMarginEndSkeleton = f;
        ((SomaDialogSkeleton) this.ColorUtils.getValue()).setTitleMarginEndSkeleton(f);
    }

    public final void setTitleHeightSkeleton(float f) {
        this.titleHeightSkeleton = f;
        ((SomaDialogSkeleton) this.ColorUtils.getValue()).setTitleHeightSkeleton(f);
    }

    public final void setMessageMarginTopSkeleton(float f) {
        this.messageMarginTopSkeleton = f;
        ((SomaDialogSkeleton) this.ColorUtils.getValue()).setMessageMarginTopSkeleton(f);
    }

    public final void setMessageMarginStartSkeleton(float f) {
        this.messageMarginStartSkeleton = f;
        ((SomaDialogSkeleton) this.ColorUtils.getValue()).setMessageMarginStartSkeleton(f);
    }

    public final void setMessageMarginEndSkeleton(float f) {
        this.messageMarginEndSkeleton = f;
        ((SomaDialogSkeleton) this.ColorUtils.getValue()).setMessageMarginEndSkeleton(f);
    }

    public final void setMessageHeightSkeleton(float f) {
        this.messageHeightSkeleton = f;
        ((SomaDialogSkeleton) this.ColorUtils.getValue()).setMessageHeightSkeleton(f);
    }

    public final void setContainerMarginTopSkeleton(float f) {
        this.containerMarginTopSkeleton = f;
        ((SomaDialogSkeleton) this.ColorUtils.getValue()).setContainerMarginTopSkeleton(f);
    }

    public final void setContainerMarginBottomSkeleton(float f) {
        this.containerMarginBottomSkeleton = f;
        ((SomaDialogSkeleton) this.ColorUtils.getValue()).setContainerMarginBottomSkeleton(f);
    }

    public final void setContainerMarginStartSkeleton(float f) {
        this.containerMarginStartSkeleton = f;
        ((SomaDialogSkeleton) this.ColorUtils.getValue()).setContainerMarginStartSkeleton(f);
    }

    public final void setContainerMarginEndSkeleton(float f) {
        this.containerMarginEndSkeleton = f;
        ((SomaDialogSkeleton) this.ColorUtils.getValue()).setContainerMarginEndSkeleton(f);
    }

    public final void setContainerHeightSkeleton(float f) {
        this.containerHeightSkeleton = f;
        ((SomaDialogSkeleton) this.ColorUtils.getValue()).setContainerHeightSkeleton(f);
    }

    public final void setShowTimer(boolean z) {
        this.showTimer = z;
        ((SomaDialogSkeleton) this.ColorUtils.getValue()).setShowTimer(z);
    }

    public final void setCurrentState(StateComponent.State state) {
        Intrinsics.checkNotNullParameter(state, "");
        this.currentState = state;
        ColorUtilsCompanion();
    }

    public final View getCurrentView() {
        View view = this.currentView;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    private void ColorUtilsCompanion() {
        int i = WhenMappings.$EnumSwitchMapping$0[getCurrentState().ordinal()];
        if (i == 1) {
            removeAllViews();
            setCurrentView((SomaDialogNormal) this.ColorUtilsCompanion.getValue());
            ((SomaDialogNormal) this.ColorUtilsCompanion.getValue()).setShowMessage(true);
            addView(getCurrentView());
            return;
        }
        if (i == 2) {
            removeAllViews();
            setCurrentView((SomaDialogNormal) this.ColorUtilsCompanion.getValue());
            ((SomaDialogNormal) this.ColorUtilsCompanion.getValue()).setShowMessage(false);
            addView(getCurrentView());
            return;
        }
        removeAllViews();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        SomaProgressView somaProgressView = new SomaProgressView(context, null, 0, 0, 14, null);
        somaProgressView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        setGravity(1);
        setCurrentView(somaProgressView);
        addView(getCurrentView());
    }

    public final void IsEnabledMessageCompanion(String p0, Function0<Unit> p1) {
        View view = (View) CollectionsKt.lastOrNull((List) ViewExtentionKt.IsEnabledMessage((ViewGroup) this));
        if (view == null || !(view instanceof SomaDialogNormal)) {
            return;
        }
        ((SomaDialogNormal) view).FlutterError(p0, p1);
    }

    @Override // android.view.View
    protected final void onVisibilityChanged(View p0, int p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        super.onVisibilityChanged(p0, p1);
        if (this.currentView != null) {
            getCurrentView().setVisibility(p1);
        }
    }

    public static /* synthetic */ SomaDialogNormal ColorUtils(Context context, AttributeSet attributeSet, int i, int i2) {
        Intrinsics.checkNotNullParameter(context, "");
        return new SomaDialogNormal(context, attributeSet, i, i2);
    }

    public static /* synthetic */ SomaDialogSkeleton IsEnabledMessage(Context context, AttributeSet attributeSet, int i, int i2) {
        Intrinsics.checkNotNullParameter(context, "");
        return new SomaDialogSkeleton(context, attributeSet, i, i2);
    }

    public final void setCurrentView(View view) {
        Intrinsics.checkNotNullParameter(view, "");
        this.currentView = view;
    }

    public final int getTitleTextColor() {
        return this.titleTextColor;
    }

    public final int getTitleStyle() {
        return this.titleStyle;
    }

    public final float getTitleMarginStartSkeleton() {
        return this.titleMarginStartSkeleton;
    }

    public final float getTitleMarginStart() {
        return this.titleMarginStart;
    }

    public final float getTitleMarginEndSkeleton() {
        return this.titleMarginEndSkeleton;
    }

    public final float getTitleMarginEnd() {
        return this.titleMarginEnd;
    }

    public final float getTitleHeightSkeleton() {
        return this.titleHeightSkeleton;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Spannable getSpannableMessage() {
        return this.spannableMessage;
    }

    public final boolean getShowTimer() {
        return this.showTimer;
    }

    public final boolean getShowMessage() {
        return this.showMessage;
    }

    public final int getMessageTextColor() {
        return this.messageTextColor;
    }

    public final int getMessageStyle() {
        return this.messageStyle;
    }

    public final float getMessageMarginTopSkeleton() {
        return this.messageMarginTopSkeleton;
    }

    public final float getMessageMarginStartSkeleton() {
        return this.messageMarginStartSkeleton;
    }

    public final float getMessageMarginEndSkeleton() {
        return this.messageMarginEndSkeleton;
    }

    public final int getMessageLineSpacingExtra() {
        return this.messageLineSpacingExtra;
    }

    public final float getMessageHeightSkeleton() {
        return this.messageHeightSkeleton;
    }

    public final String getMessage() {
        return this.message;
    }

    public final float getLinkTextMarginTop() {
        return this.linkTextMarginTop;
    }

    public final int getLinkTextColor() {
        return this.linkTextColor;
    }

    public final float getInfoViewBackgroundRadius() {
        return this.infoViewBackgroundRadius;
    }

    public final int getInfoViewBackgroundColor() {
        return this.infoViewBackgroundColor;
    }

    public final float getInfoViewBackgroundBorderSize() {
        return this.infoViewBackgroundBorderSize;
    }

    public final int getInfoViewBackgroundBorderColor() {
        return this.infoViewBackgroundBorderColor;
    }

    public final float getInfoIconWidth() {
        return this.infoIconWidth;
    }

    public final float getInfoIconSizeSkeleton() {
        return this.infoIconSizeSkeleton;
    }

    public final int getInfoIconRes() {
        return this.infoIconRes;
    }

    public final float getInfoIconMarginTopSkeleton() {
        return this.infoIconMarginTopSkeleton;
    }

    public final float getInfoIconMarginStartSkeleton() {
        return this.infoIconMarginStartSkeleton;
    }

    public final float getInfoIconMarginStart() {
        return this.infoIconMarginStart;
    }

    public final float getInfoIconMarginEndSkeleton() {
        return this.infoIconMarginEndSkeleton;
    }

    public final float getInfoIconMarginEnd() {
        return this.infoIconMarginEnd;
    }

    public final float getInfoIconHeight() {
        return this.infoIconHeight;
    }

    public final Drawable getInfoIconDrawable() {
        return this.infoIconDrawable;
    }

    public final int getInfoIconColor() {
        return this.infoIconColor;
    }

    public final float getInfoIconBorderSizeSkeleton() {
        return this.infoIconBorderSizeSkeleton;
    }

    public final int getInfoIconBorderColorSkeleton() {
        return this.infoIconBorderColorSkeleton;
    }

    public final int getInfoIcon() {
        return this.infoIcon;
    }

    public final Drawable getImageDrawable() {
        return this.imageDrawable;
    }

    public final int getImage() {
        return this.image;
    }

    public final StateComponent.State getCurrentState() {
        return this.currentState;
    }

    public final float getContentViewMarginTop() {
        return this.contentViewMarginTop;
    }

    public final View getContentView() {
        return this.contentView;
    }

    public final float getContainerMarginTopSkeleton() {
        return this.containerMarginTopSkeleton;
    }

    public final float getContainerMarginTop() {
        return this.containerMarginTop;
    }

    public final float getContainerMarginStartSkeleton() {
        return this.containerMarginStartSkeleton;
    }

    public final float getContainerMarginStart() {
        return this.containerMarginStart;
    }

    public final float getContainerMarginEndSkeleton() {
        return this.containerMarginEndSkeleton;
    }

    public final float getContainerMarginEnd() {
        return this.containerMarginEnd;
    }

    public final float getContainerMarginBottomSkeleton() {
        return this.containerMarginBottomSkeleton;
    }

    public final float getContainerMarginBottom() {
        return this.containerMarginBottom;
    }

    public final float getContainerHeightSkeleton() {
        return this.containerHeightSkeleton;
    }

    public final int getComponentColorSkeleton() {
        return this.componentColorSkeleton;
    }

    public final int getBackgroundComponentSkeleton() {
        return this.backgroundComponentSkeleton;
    }

    public final Function0<Unit> getActionListener() {
        return this.actionListener;
    }

    public final float getActionIconWidth() {
        return this.actionIconWidth;
    }

    public final float getActionIconMarginStart() {
        return this.actionIconMarginStart;
    }

    public final float getActionIconMarginEnd() {
        return this.actionIconMarginEnd;
    }

    public final float getActionIconHeight() {
        return this.actionIconHeight;
    }

    public final Drawable getActionIconDrawable() {
        return this.actionIconDrawable;
    }

    public final int getActionIconColor() {
        return this.actionIconColor;
    }

    public final int getActionIcon() {
        return this.actionIcon;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaDialog(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[StateComponent.State.values().length];
            try {
                iArr[StateComponent.State.ColorUtilsCompanion.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StateComponent.State.IsEnabledMessage.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaDialog(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaDialog(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
