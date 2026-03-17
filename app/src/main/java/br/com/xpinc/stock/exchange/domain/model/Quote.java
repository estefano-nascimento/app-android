package br.com.xpinc.stock.exchange.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import br.com.xp.signature.screen.presentation.ElectronicSignaturePresenter$$ExternalSyntheticLambda7;
import br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt;
import br.com.xpinc.stock.exchange.domain.extension.QuoteExtensionsKt;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.tencent.youtu.sdkkitframework.common.ErrorCode;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001d\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b?\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\bm\b\u0086\b\u0018\u0000 ü\u00012\u00020\u0001:\u0002ü\u0001Bå\u0004\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\"\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u00010/\u0012\b\b\u0002\u00101\u001a\u00020\u0002\u0012\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u00105\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u00109\u001a\u0004\u0018\u000108¢\u0006\u0004\b:\u0010;J\u0015\u0010=\u001a\u00020\u00002\u0006\u0010<\u001a\u00020\u0000¢\u0006\u0004\b=\u0010>J\u0015\u0010A\u001a\u00020\u00002\u0006\u0010@\u001a\u00020?¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020\u0000H\u0002¢\u0006\u0004\bC\u0010DJ\u0017\u0010E\u001a\u00020\u00002\u0006\u0010@\u001a\u00020?H\u0002¢\u0006\u0004\bE\u0010BJ\r\u0010G\u001a\u00020F¢\u0006\u0004\bG\u0010HJ\u0012\u0010I\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bI\u0010JJ\u0012\u0010K\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bK\u0010LJ\u0012\u0010M\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bM\u0010LJ\u0012\u0010N\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bN\u0010LJ\u0012\u0010O\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bO\u0010JJ\u0012\u0010P\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bP\u0010LJ\u0012\u0010Q\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bQ\u0010LJ\u0012\u0010R\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bR\u0010JJ\u0012\u0010S\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bS\u0010JJ\u0010\u0010T\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\bT\u0010LJ\u0012\u0010U\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bU\u0010JJ\u0012\u0010V\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bV\u0010LJ\u0012\u0010W\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bW\u0010JJ\u0012\u0010X\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bX\u0010LJ\u0012\u0010Y\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bY\u0010JJ\u0012\u0010Z\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bZ\u0010LJ\u0012\u0010[\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b[\u0010JJ\u0012\u0010\\\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\\\u0010LJ\u0012\u0010]\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b]\u0010JJ\u0012\u0010^\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b^\u0010LJ\u0012\u0010_\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b_\u0010JJ\u0012\u0010`\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b`\u0010LJ\u0012\u0010a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\ba\u0010JJ\u0010\u0010b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\bb\u0010LJ\u0012\u0010c\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bc\u0010LJ\u0012\u0010d\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bd\u0010LJ\u0012\u0010e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\be\u0010LJ\u0012\u0010f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bf\u0010LJ\u0012\u0010g\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bg\u0010JJ\u0012\u0010h\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bh\u0010JJ\u0012\u0010i\u001a\u0004\u0018\u00010\"HÆ\u0003¢\u0006\u0004\bi\u0010jJ\u0012\u0010k\u001a\u0004\u0018\u00010\"HÆ\u0003¢\u0006\u0004\bk\u0010jJ\u0012\u0010l\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bl\u0010JJ\u0012\u0010m\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bm\u0010LJ\u0012\u0010n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bn\u0010JJ\u0012\u0010o\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bo\u0010LJ\u0012\u0010p\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bp\u0010JJ\u0012\u0010q\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bq\u0010LJ\u0012\u0010r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\br\u0010JJ\u0012\u0010s\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bs\u0010LJ\u0012\u0010t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bt\u0010JJ\u0012\u0010u\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bu\u0010LJ\u0012\u0010v\u001a\u0004\u0018\u00010/HÆ\u0003¢\u0006\u0004\bv\u0010wJ\u0010\u0010x\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bx\u0010yJ\u0012\u0010z\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bz\u0010LJ\u0012\u0010{\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b{\u0010JJ\u0012\u0010|\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b|\u0010JJ\u0012\u0010}\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b}\u0010LJ\u0012\u0010~\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b~\u0010LJ\u0012\u0010\u007f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u007f\u0010LJ\u0015\u0010\u0080\u0001\u001a\u0004\u0018\u000108HÆ\u0003¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001Jñ\u0004\u0010\u0082\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\r\u001a\u00020\u00042\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u001b\u001a\u00020\u00042\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u00100\u001a\u0004\u0018\u00010/2\b\b\u0002\u00101\u001a\u00020\u00022\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u00105\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u00109\u001a\u0004\u0018\u000108HÆ\u0001¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u0010\u0010\u0084\u0001\u001a\u00020\"¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u001f\u0010\u0088\u0001\u001a\u00020F2\n\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0086\u0001HÖ\u0003¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\u0013\u0010\u008a\u0001\u001a\u00020\"HÖ\u0001¢\u0006\u0006\b\u008a\u0001\u0010\u0085\u0001J\u0012\u0010\u008b\u0001\u001a\u00020\u0004HÖ\u0001¢\u0006\u0005\b\u008b\u0001\u0010LJ$\u0010\u0090\u0001\u001a\u00030\u008f\u00012\b\u0010\u008d\u0001\u001a\u00030\u008c\u00012\u0007\u0010\u008e\u0001\u001a\u00020\"¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001R(\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0003\u0010\u0092\u0001\u001a\u0005\b\u0093\u0001\u0010J\"\u0006\b\u0094\u0001\u0010\u0095\u0001R(\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0005\u0010\u0096\u0001\u001a\u0005\b\u0097\u0001\u0010L\"\u0006\b\u0098\u0001\u0010\u0099\u0001R(\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0006\u0010\u0096\u0001\u001a\u0005\b\u009a\u0001\u0010L\"\u0006\b\u009b\u0001\u0010\u0099\u0001R(\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0007\u0010\u0096\u0001\u001a\u0005\b\u009c\u0001\u0010L\"\u0006\b\u009d\u0001\u0010\u0099\u0001R(\u0010\b\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\b\u0010\u0092\u0001\u001a\u0005\b\u009e\u0001\u0010J\"\u0006\b\u009f\u0001\u0010\u0095\u0001R(\u0010\t\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\t\u0010\u0096\u0001\u001a\u0005\b \u0001\u0010L\"\u0006\b¡\u0001\u0010\u0099\u0001R(\u0010\n\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\n\u0010\u0096\u0001\u001a\u0005\b¢\u0001\u0010L\"\u0006\b£\u0001\u0010\u0099\u0001R(\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u000b\u0010\u0092\u0001\u001a\u0005\b¤\u0001\u0010J\"\u0006\b¥\u0001\u0010\u0095\u0001R(\u0010\f\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\f\u0010\u0092\u0001\u001a\u0005\b¦\u0001\u0010J\"\u0006\b§\u0001\u0010\u0095\u0001R&\u0010\r\u001a\u00020\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\r\u0010\u0096\u0001\u001a\u0005\b¨\u0001\u0010L\"\u0006\b©\u0001\u0010\u0099\u0001R(\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u000e\u0010\u0092\u0001\u001a\u0005\bª\u0001\u0010J\"\u0006\b«\u0001\u0010\u0095\u0001R(\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u000f\u0010\u0096\u0001\u001a\u0005\b¬\u0001\u0010L\"\u0006\b\u00ad\u0001\u0010\u0099\u0001R(\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0010\u0010\u0092\u0001\u001a\u0005\b®\u0001\u0010J\"\u0006\b¯\u0001\u0010\u0095\u0001R(\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0011\u0010\u0096\u0001\u001a\u0005\b°\u0001\u0010L\"\u0006\b±\u0001\u0010\u0099\u0001R(\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0012\u0010\u0092\u0001\u001a\u0005\b²\u0001\u0010J\"\u0006\b³\u0001\u0010\u0095\u0001R(\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0013\u0010\u0096\u0001\u001a\u0005\b´\u0001\u0010L\"\u0006\bµ\u0001\u0010\u0099\u0001R(\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0014\u0010\u0092\u0001\u001a\u0005\b¶\u0001\u0010J\"\u0006\b·\u0001\u0010\u0095\u0001R(\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0015\u0010\u0096\u0001\u001a\u0005\b¸\u0001\u0010L\"\u0006\b¹\u0001\u0010\u0099\u0001R(\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0016\u0010\u0092\u0001\u001a\u0005\bº\u0001\u0010J\"\u0006\b»\u0001\u0010\u0095\u0001R(\u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0017\u0010\u0096\u0001\u001a\u0005\b¼\u0001\u0010L\"\u0006\b½\u0001\u0010\u0099\u0001R(\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0018\u0010\u0092\u0001\u001a\u0005\b¾\u0001\u0010J\"\u0006\b¿\u0001\u0010\u0095\u0001R(\u0010\u0019\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u0019\u0010\u0096\u0001\u001a\u0005\bÀ\u0001\u0010L\"\u0006\bÁ\u0001\u0010\u0099\u0001R(\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u001a\u0010\u0092\u0001\u001a\u0005\bÂ\u0001\u0010J\"\u0006\bÃ\u0001\u0010\u0095\u0001R&\u0010\u001b\u001a\u00020\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u001b\u0010\u0096\u0001\u001a\u0005\bÄ\u0001\u0010L\"\u0006\bÅ\u0001\u0010\u0099\u0001R(\u0010\u001c\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u001c\u0010\u0096\u0001\u001a\u0005\bÆ\u0001\u0010L\"\u0006\bÇ\u0001\u0010\u0099\u0001R(\u0010\u001d\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u001d\u0010\u0096\u0001\u001a\u0005\bÈ\u0001\u0010L\"\u0006\bÉ\u0001\u0010\u0099\u0001R(\u0010\u001e\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u001e\u0010\u0096\u0001\u001a\u0005\bÊ\u0001\u0010L\"\u0006\bË\u0001\u0010\u0099\u0001R(\u0010\u001f\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b\u001f\u0010\u0096\u0001\u001a\u0005\bÌ\u0001\u0010L\"\u0006\bÍ\u0001\u0010\u0099\u0001R(\u0010 \u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b \u0010\u0092\u0001\u001a\u0005\bÎ\u0001\u0010J\"\u0006\bÏ\u0001\u0010\u0095\u0001R(\u0010!\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b!\u0010\u0092\u0001\u001a\u0005\bÐ\u0001\u0010J\"\u0006\bÑ\u0001\u0010\u0095\u0001R(\u0010#\u001a\u0004\u0018\u00010\"8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b#\u0010Ò\u0001\u001a\u0005\bÓ\u0001\u0010j\"\u0006\bÔ\u0001\u0010Õ\u0001R(\u0010$\u001a\u0004\u0018\u00010\"8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b$\u0010Ò\u0001\u001a\u0005\bÖ\u0001\u0010j\"\u0006\b×\u0001\u0010Õ\u0001R(\u0010%\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b%\u0010\u0092\u0001\u001a\u0005\bØ\u0001\u0010J\"\u0006\bÙ\u0001\u0010\u0095\u0001R(\u0010&\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b&\u0010\u0096\u0001\u001a\u0005\bÚ\u0001\u0010L\"\u0006\bÛ\u0001\u0010\u0099\u0001R(\u0010'\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b'\u0010\u0092\u0001\u001a\u0005\bÜ\u0001\u0010J\"\u0006\bÝ\u0001\u0010\u0095\u0001R(\u0010(\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b(\u0010\u0096\u0001\u001a\u0005\bÞ\u0001\u0010L\"\u0006\bß\u0001\u0010\u0099\u0001R(\u0010)\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b)\u0010\u0092\u0001\u001a\u0005\bà\u0001\u0010J\"\u0006\bá\u0001\u0010\u0095\u0001R(\u0010*\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b*\u0010\u0096\u0001\u001a\u0005\bâ\u0001\u0010L\"\u0006\bã\u0001\u0010\u0099\u0001R(\u0010+\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b+\u0010\u0092\u0001\u001a\u0005\bä\u0001\u0010J\"\u0006\bå\u0001\u0010\u0095\u0001R(\u0010,\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b,\u0010\u0096\u0001\u001a\u0005\bæ\u0001\u0010L\"\u0006\bç\u0001\u0010\u0099\u0001R(\u0010-\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b-\u0010\u0092\u0001\u001a\u0005\bè\u0001\u0010J\"\u0006\bé\u0001\u0010\u0095\u0001R(\u0010.\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b.\u0010\u0096\u0001\u001a\u0005\bê\u0001\u0010L\"\u0006\bë\u0001\u0010\u0099\u0001R(\u00100\u001a\u0004\u0018\u00010/8\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b0\u0010ì\u0001\u001a\u0005\bí\u0001\u0010w\"\u0006\bî\u0001\u0010ï\u0001R&\u00101\u001a\u00020\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0016\n\u0005\b1\u0010ð\u0001\u001a\u0005\bñ\u0001\u0010y\"\u0006\bò\u0001\u0010ó\u0001R\u001e\u00102\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\u000e\n\u0005\b2\u0010\u0096\u0001\u001a\u0005\bô\u0001\u0010LR\u001e\u00103\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\u000e\n\u0005\b3\u0010\u0092\u0001\u001a\u0005\bõ\u0001\u0010JR\u001e\u00104\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\u000e\n\u0005\b4\u0010\u0092\u0001\u001a\u0005\bö\u0001\u0010JR\u001e\u00105\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\u000e\n\u0005\b5\u0010\u0096\u0001\u001a\u0005\b÷\u0001\u0010LR\u001e\u00106\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\u000e\n\u0005\b6\u0010\u0096\u0001\u001a\u0005\bø\u0001\u0010LR\u001e\u00107\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\u000e\n\u0005\b7\u0010\u0096\u0001\u001a\u0005\bù\u0001\u0010LR\u001f\u00109\u001a\u0004\u0018\u0001088\u0007X\u0087\u0004¢\u0006\u000f\n\u0005\b9\u0010ú\u0001\u001a\u0006\bû\u0001\u0010\u0081\u0001"}, d2 = {"Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "Landroid/os/Parcelable;", "", "previousClosing", "", "previousClosingString", "asset", "symbolName", "netChange", "netChangeString", "name", "value", "oldValue", "valueString", "opening", "openingString", "bestBuyValue", "bestBuyValueString", "bestBuyQuantity", "bestBuyQuantityString", "bestSellValue", "bestSellValueString", "bestSellQuantity", "bestSellQuantityString", "lowValue", "lowValueString", "highValue", "highValueString", "status", "statusIsSale", "lastTime", "lastTimeString", "availableQuantity", "winLossValue", "", "tickDirection", "decimalPlaces", "vWap", "vWapString", "financialVolume", "financialVolumeString", "numberOfTrades", "numberOfTradesString", "theoreticalOpeningQty", "theoreticalOpeningQtyString", "theoreticalOpeningPrice", "theoreticalOpeningPriceString", "Lbr/com/xpinc/stock/exchange/domain/model/Exchange;", "exchange", "minOrderQuantity", "stockType", "currencyIndex", "multiplier", "securityType", "shortSecurityTypeText", "typeAction", "Lbr/com/xpinc/stock/exchange/domain/model/StockDetail;", "detail", "<init>", "(Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Lbr/com/xpinc/stock/exchange/domain/model/Exchange;DLjava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/stock/exchange/domain/model/StockDetail;)V", "quote", "merge", "(Lbr/com/xpinc/stock/exchange/domain/model/Quote;)Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "Ljava/util/Locale;", "locale", "convertQuoteValueString", "(Ljava/util/Locale;)Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "convertQuoteValueMoneyFormatString", "()Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "convertQuoteValuePointString", "", "isFuture", "()Z", "component1", "()Ljava/lang/Double;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "()Ljava/lang/Integer;", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "component39", "component40", "component41", "component42", "component43", "()Lbr/com/xpinc/stock/exchange/domain/model/Exchange;", "component44", "()D", "component45", "component46", "component47", "component48", "component49", "component50", "component51", "()Lbr/com/xpinc/stock/exchange/domain/model/StockDetail;", "copy", "(Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Lbr/com/xpinc/stock/exchange/domain/model/Exchange;DLjava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/stock/exchange/domain/model/StockDetail;)Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "describeContents", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/Double;", "getPreviousClosing", "setPreviousClosing", "(Ljava/lang/Double;)V", "Ljava/lang/String;", "getPreviousClosingString", "setPreviousClosingString", "(Ljava/lang/String;)V", "getAsset", "setAsset", "getSymbolName", "setSymbolName", "getNetChange", "setNetChange", "getNetChangeString", "setNetChangeString", "getName", "setName", "getValue", "setValue", "getOldValue", "setOldValue", "getValueString", "setValueString", "getOpening", "setOpening", "getOpeningString", "setOpeningString", "getBestBuyValue", "setBestBuyValue", "getBestBuyValueString", "setBestBuyValueString", "getBestBuyQuantity", "setBestBuyQuantity", "getBestBuyQuantityString", "setBestBuyQuantityString", "getBestSellValue", "setBestSellValue", "getBestSellValueString", "setBestSellValueString", "getBestSellQuantity", "setBestSellQuantity", "getBestSellQuantityString", "setBestSellQuantityString", "getLowValue", "setLowValue", "getLowValueString", "setLowValueString", "getHighValue", "setHighValue", "getHighValueString", "setHighValueString", "getStatus", "setStatus", "getStatusIsSale", "setStatusIsSale", "getLastTime", "setLastTime", "getLastTimeString", "setLastTimeString", "getAvailableQuantity", "setAvailableQuantity", "getWinLossValue", "setWinLossValue", "Ljava/lang/Integer;", "getTickDirection", "setTickDirection", "(Ljava/lang/Integer;)V", "getDecimalPlaces", "setDecimalPlaces", "getVWap", "setVWap", "getVWapString", "setVWapString", "getFinancialVolume", "setFinancialVolume", "getFinancialVolumeString", "setFinancialVolumeString", "getNumberOfTrades", "setNumberOfTrades", "getNumberOfTradesString", "setNumberOfTradesString", "getTheoreticalOpeningQty", "setTheoreticalOpeningQty", "getTheoreticalOpeningQtyString", "setTheoreticalOpeningQtyString", "getTheoreticalOpeningPrice", "setTheoreticalOpeningPrice", "getTheoreticalOpeningPriceString", "setTheoreticalOpeningPriceString", "Lbr/com/xpinc/stock/exchange/domain/model/Exchange;", "getExchange", "setExchange", "(Lbr/com/xpinc/stock/exchange/domain/model/Exchange;)V", "D", "getMinOrderQuantity", "setMinOrderQuantity", "(D)V", "getStockType", "getCurrencyIndex", "getMultiplier", "getSecurityType", "getShortSecurityTypeText", "getTypeAction", "Lbr/com/xpinc/stock/exchange/domain/model/StockDetail;", "getDetail", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Quote implements Parcelable {
    public static final Parcelable.Creator<Quote> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final String FUT = "FUT";
    public static final String FUTURE = "FUTURE";
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;
    private String asset;
    private Double availableQuantity;
    private Double bestBuyQuantity;
    private String bestBuyQuantityString;
    private Double bestBuyValue;
    private String bestBuyValueString;
    private Double bestSellQuantity;
    private String bestSellQuantityString;
    private Double bestSellValue;
    private String bestSellValueString;
    private final Double currencyIndex;
    private Integer decimalPlaces;
    private final StockDetail detail;
    private Exchange exchange;
    private Double financialVolume;
    private String financialVolumeString;
    private Double highValue;
    private String highValueString;
    private String lastTime;
    private String lastTimeString;
    private Double lowValue;
    private String lowValueString;
    private double minOrderQuantity;
    private final Double multiplier;
    private String name;
    private Double netChange;
    private String netChangeString;
    private Double numberOfTrades;
    private String numberOfTradesString;
    private Double oldValue;
    private Double opening;
    private String openingString;
    private Double previousClosing;
    private String previousClosingString;
    private final String securityType;
    private final String shortSecurityTypeText;
    private String status;
    private String statusIsSale;
    private final String stockType;
    private String symbolName;
    private Double theoreticalOpeningPrice;
    private String theoreticalOpeningPriceString;
    private Double theoreticalOpeningQty;
    private String theoreticalOpeningQtyString;
    private Integer tickDirection;
    private final String typeAction;
    private Double vWap;
    private String vWapString;
    private Double value;
    private String valueString;
    private Double winLossValue;

    public Quote(Double d, String str, String str2, String str3, Double d2, String str4, String str5, Double d3, Double d4, String str6, Double d5, String str7, Double d6, String str8, Double d7, String str9, Double d8, String str10, Double d9, String str11, Double d10, String str12, Double d11, String str13, String str14, String str15, String str16, String str17, Double d12, Double d13, Integer num, Integer num2, Double d14, String str18, Double d15, String str19, Double d16, String str20, Double d17, String str21, Double d18, String str22, Exchange exchange, double d19, String str23, Double d20, Double d21, String str24, String str25, String str26, StockDetail stockDetail) {
        Intrinsics.checkNotNullParameter(str6, "");
        Intrinsics.checkNotNullParameter(str13, "");
        this.previousClosing = d;
        this.previousClosingString = str;
        this.asset = str2;
        this.symbolName = str3;
        this.netChange = d2;
        this.netChangeString = str4;
        this.name = str5;
        this.value = d3;
        this.oldValue = d4;
        this.valueString = str6;
        this.opening = d5;
        this.openingString = str7;
        this.bestBuyValue = d6;
        this.bestBuyValueString = str8;
        this.bestBuyQuantity = d7;
        this.bestBuyQuantityString = str9;
        this.bestSellValue = d8;
        this.bestSellValueString = str10;
        this.bestSellQuantity = d9;
        this.bestSellQuantityString = str11;
        this.lowValue = d10;
        this.lowValueString = str12;
        this.highValue = d11;
        this.highValueString = str13;
        this.status = str14;
        this.statusIsSale = str15;
        this.lastTime = str16;
        this.lastTimeString = str17;
        this.availableQuantity = d12;
        this.winLossValue = d13;
        this.tickDirection = num;
        this.decimalPlaces = num2;
        this.vWap = d14;
        this.vWapString = str18;
        this.financialVolume = d15;
        this.financialVolumeString = str19;
        this.numberOfTrades = d16;
        this.numberOfTradesString = str20;
        this.theoreticalOpeningQty = d17;
        this.theoreticalOpeningQtyString = str21;
        this.theoreticalOpeningPrice = d18;
        this.theoreticalOpeningPriceString = str22;
        this.exchange = exchange;
        this.minOrderQuantity = d19;
        this.stockType = str23;
        this.currencyIndex = d20;
        this.multiplier = d21;
        this.securityType = str24;
        this.shortSecurityTypeText = str25;
        this.typeAction = str26;
        this.detail = stockDetail;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Quote(Double d, String str, String str2, String str3, Double d2, String str4, String str5, Double d3, Double d4, String str6, Double d5, String str7, Double d6, String str8, Double d7, String str9, Double d8, String str10, Double d9, String str11, Double d10, String str12, Double d11, String str13, String str14, String str15, String str16, String str17, Double d12, Double d13, Integer num, Integer num2, Double d14, String str18, Double d15, String str19, Double d16, String str20, Double d17, String str21, Double d18, String str22, Exchange exchange, double d19, String str23, Double d20, Double d21, String str24, String str25, String str26, StockDetail stockDetail, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        String str27;
        Double d22;
        Double d23;
        String str28;
        String str29;
        String str30;
        String str31;
        String str32;
        int i3;
        Double d24;
        Double d25;
        Integer num3;
        Integer num4;
        Integer num5;
        Integer num6;
        Double d26;
        Double d27;
        Double d28;
        String str33;
        String str34;
        int i4;
        Double d29;
        String str35;
        String str36;
        double d30;
        String str37;
        Double d31 = (i & 1) != 0 ? null : d;
        String str38 = (i & 2) != 0 ? null : str;
        String str39 = (i & 4) != 0 ? null : str2;
        String str40 = (i & 8) != 0 ? null : str3;
        Double d32 = (i & 16) != 0 ? null : d2;
        String str41 = (i & 32) != 0 ? null : str4;
        String str42 = (i & 64) != 0 ? null : str5;
        Double d33 = (i & 128) != 0 ? null : d3;
        Double d34 = (i & 256) != 0 ? null : d4;
        if ((i & 512) != 0) {
            int i5 = IsEnabledMessageCompanion + 35;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            str27 = "";
        } else {
            str27 = str6;
        }
        Double d35 = (i & 1024) != 0 ? null : d5;
        String str43 = (i & 2048) != 0 ? null : str7;
        Double d36 = (i & 4096) != 0 ? null : d6;
        String str44 = (i & 8192) != 0 ? null : str8;
        Double d37 = (i & 16384) != 0 ? null : d7;
        String str45 = (i & 32768) != 0 ? null : str9;
        Double d38 = (i & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? null : d8;
        if ((i & 131072) != 0) {
            d22 = d37;
            int i7 = ColorUtilsCompanion + 109;
            d23 = d36;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            int i9 = 2 % 2;
            str28 = null;
        } else {
            d22 = d37;
            d23 = d36;
            str28 = str10;
        }
        Double d39 = (i & 262144) != 0 ? null : d9;
        String str46 = (i & 524288) != 0 ? null : str11;
        Double d40 = (i & 1048576) != 0 ? null : d10;
        String str47 = (i & 2097152) != 0 ? null : str12;
        Double d41 = (i & ErrorCode.YT_SDK_VERIFY_ERROR) != 0 ? null : d11;
        String str48 = (i & 8388608) != 0 ? "" : str13;
        if ((i & 16777216) != 0) {
            int i10 = IsEnabledMessageCompanion + 85;
            str29 = str28;
            ColorUtilsCompanion = i10 % 128;
            int i11 = i10 % 2;
            str30 = null;
        } else {
            str29 = str28;
            str30 = str14;
        }
        String str49 = (33554432 & i) != 0 ? null : str15;
        String str50 = (i & 67108864) != 0 ? null : str16;
        String str51 = (i & C.BUFFER_FLAG_FIRST_SAMPLE) != 0 ? null : str17;
        if ((i & 268435456) != 0) {
            str32 = str49;
            int i12 = ColorUtilsCompanion + 123;
            str31 = str30;
            IsEnabledMessageCompanion = i12 % 128;
            i3 = 2;
            int i13 = i12 % 2;
            d24 = null;
        } else {
            str31 = str30;
            str32 = str49;
            i3 = 2;
            d24 = d12;
        }
        if ((i & 536870912) != 0) {
            int i14 = i3 % i3;
            d25 = null;
        } else {
            d25 = d13;
        }
        if ((i & 1073741824) != 0) {
            int i15 = i3 % i3;
            num3 = null;
        } else {
            num3 = num;
        }
        if ((i & Integer.MIN_VALUE) != 0) {
            int i16 = ColorUtilsCompanion + 93;
            num4 = num3;
            IsEnabledMessageCompanion = i16 % 128;
            int i17 = i16 % 2;
            int i18 = 2 % 2;
            num5 = null;
        } else {
            num4 = num3;
            num5 = num2;
        }
        Double d42 = (i2 & 1) != 0 ? null : d14;
        String str52 = (i2 & 2) != 0 ? null : str18;
        Double d43 = (i2 & 4) != 0 ? null : d15;
        String str53 = (i2 & 8) != 0 ? null : str19;
        if ((i2 & 16) != 0) {
            d26 = d42;
            int i19 = ColorUtilsCompanion + 9;
            num6 = num5;
            IsEnabledMessageCompanion = i19 % 128;
            d27 = null;
            if (i19 % 2 == 0) {
                d27.hashCode();
                throw null;
            }
        } else {
            num6 = num5;
            d26 = d42;
            d27 = d16;
        }
        String str54 = (i2 & 32) != 0 ? null : str20;
        Double d44 = (i2 & 64) != 0 ? null : d17;
        String str55 = str54;
        if ((i2 & 128) != 0) {
            int i20 = ColorUtilsCompanion + 17;
            d28 = d27;
            IsEnabledMessageCompanion = i20 % 128;
            int i21 = i20 % 2;
            str33 = null;
        } else {
            d28 = d27;
            str33 = str21;
        }
        if ((i2 & 256) != 0) {
            int i22 = ColorUtilsCompanion + 97;
            str34 = str33;
            IsEnabledMessageCompanion = i22 % 128;
            i4 = 2;
            int i23 = i22 % 2;
            d29 = null;
        } else {
            str34 = str33;
            i4 = 2;
            d29 = d18;
        }
        Double d45 = d29;
        if ((i2 & 512) != 0) {
            int i24 = i4 % i4;
            str35 = null;
        } else {
            str35 = str22;
        }
        Exchange exchange2 = (i2 & 1024) != 0 ? null : exchange;
        if ((i2 & 2048) != 0) {
            int i25 = ColorUtilsCompanion + 77;
            str36 = str35;
            IsEnabledMessageCompanion = i25 % 128;
            int i26 = i25 % 2;
            d30 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        } else {
            str36 = str35;
            d30 = d19;
        }
        if ((i2 & 4096) != 0) {
            int i27 = ColorUtilsCompanion + 107;
            IsEnabledMessageCompanion = i27 % 128;
            if (i27 % 2 == 0) {
                throw null;
            }
            str37 = null;
        } else {
            str37 = str23;
        }
        this(d31, str38, str39, str40, d32, str41, str42, d33, d34, str27, d35, str43, d23, str44, d22, str45, d38, str29, d39, str46, d40, str47, d41, str48, str31, str32, str50, str51, d24, d25, num4, num6, d26, str52, d43, str53, d28, str55, d44, str34, d45, str36, exchange2, d30, str37, (i2 & 8192) != 0 ? null : d20, (i2 & 16384) != 0 ? null : d21, (i2 & 32768) != 0 ? null : str24, (i2 & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? null : str25, (i2 & 131072) != 0 ? null : str26, (i2 & 262144) != 0 ? null : stockDetail);
    }

    /* JADX WARN: Removed duplicated region for block: B:142:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0124  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final br.com.xpinc.stock.exchange.domain.model.Quote merge(br.com.xpinc.stock.exchange.domain.model.Quote r5) {
        /*
            Method dump skipped, instruction units count: 539
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.exchange.domain.model.Quote.merge(br.com.xpinc.stock.exchange.domain.model.Quote):br.com.xpinc.stock.exchange.domain.model.Quote");
    }

    public final Quote convertQuoteValueString(Locale locale) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(locale, "");
        Quote quoteConvertQuoteValueMoneyFormatString = !StringsKt.equals$default(this.shortSecurityTypeText, FUT, false, 2, null) ? convertQuoteValueMoneyFormatString() : convertQuoteValuePointString(locale);
        int i4 = IsEnabledMessageCompanion + 39;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return quoteConvertQuoteValueMoneyFormatString;
        }
        throw null;
    }

    private final Quote convertQuoteValueMoneyFormatString() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.symbolName;
        if (str != null) {
            new Regex("\\s+").replace(str, " ");
        }
        Double d = this.value;
        if (d != null) {
            int i4 = ColorUtilsCompanion + 15;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            Object[] objArr = {Double.valueOf(d.doubleValue())};
            this.valueString = (String) KotlinExtensionsKt.ColorUtils(-1074518110, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 1074518112, objArr, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
        }
        Double d2 = this.lowValue;
        if (d2 != null) {
            int iColorUtilsCompanion = ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion();
            this.lowValueString = (String) KotlinExtensionsKt.ColorUtils(-1074518110, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), iColorUtilsCompanion, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 1074518112, new Object[]{d2}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
        }
        Double d3 = this.highValue;
        if (d3 != null) {
            int i6 = ColorUtilsCompanion + 111;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            int iColorUtilsCompanion2 = ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion();
            this.highValueString = (String) KotlinExtensionsKt.ColorUtils(-1074518110, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), iColorUtilsCompanion2, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 1074518112, new Object[]{d3}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
        }
        Double d4 = this.opening;
        if (d4 != null) {
            int iColorUtilsCompanion3 = ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion();
            this.openingString = (String) KotlinExtensionsKt.ColorUtils(-1074518110, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), iColorUtilsCompanion3, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 1074518112, new Object[]{d4}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
        }
        Double d5 = this.previousClosing;
        if (d5 != null) {
            int iColorUtilsCompanion4 = ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion();
            this.previousClosingString = (String) KotlinExtensionsKt.ColorUtils(-1074518110, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), iColorUtilsCompanion4, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 1074518112, new Object[]{d5}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
        }
        Double d6 = this.vWap;
        if (d6 != null) {
            int i8 = ColorUtilsCompanion + 123;
            IsEnabledMessageCompanion = i8 % 128;
            if (i8 % 2 == 0) {
                int iColorUtilsCompanion5 = ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion();
                this.vWapString = (String) KotlinExtensionsKt.ColorUtils(-1074518110, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), iColorUtilsCompanion5, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 1074518112, new Object[]{d6}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
                throw null;
            }
            int iColorUtilsCompanion6 = ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion();
            this.vWapString = (String) KotlinExtensionsKt.ColorUtils(-1074518110, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), iColorUtilsCompanion6, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 1074518112, new Object[]{d6}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
        }
        Double d7 = this.bestBuyValue;
        if (d7 != null) {
            int i9 = IsEnabledMessageCompanion + 19;
            ColorUtilsCompanion = i9 % 128;
            int i10 = i9 % 2;
            int iColorUtilsCompanion7 = ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion();
            this.bestBuyValueString = (String) KotlinExtensionsKt.ColorUtils(-1074518110, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), iColorUtilsCompanion7, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 1074518112, new Object[]{d7}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
            int i11 = ColorUtilsCompanion + 61;
            IsEnabledMessageCompanion = i11 % 128;
            int i12 = i11 % 2;
        }
        Double d8 = this.bestSellValue;
        if (d8 != null) {
            int iColorUtilsCompanion8 = ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion();
            this.bestSellValueString = (String) KotlinExtensionsKt.ColorUtils(-1074518110, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), iColorUtilsCompanion8, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 1074518112, new Object[]{d8}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
        }
        return this;
    }

    private final Quote convertQuoteValuePointString(Locale locale) {
        int i = 2 % 2;
        Double d = this.value;
        if (d != null) {
            this.valueString = QuoteExtensionsKt.IsEnabledMessage(this, d.doubleValue(), locale);
        }
        Double d2 = this.lowValue;
        if (d2 != null) {
            int i2 = ColorUtilsCompanion + 91;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            this.lowValueString = QuoteExtensionsKt.IsEnabledMessage(this, d2.doubleValue(), locale);
            int i4 = ColorUtilsCompanion + 111;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        Double d3 = this.highValue;
        if (d3 != null) {
            this.highValueString = QuoteExtensionsKt.IsEnabledMessage(this, d3.doubleValue(), locale);
        }
        Double d4 = this.opening;
        if (d4 != null) {
            this.openingString = QuoteExtensionsKt.IsEnabledMessage(this, d4.doubleValue(), locale);
        }
        Double d5 = this.previousClosing;
        if (d5 != null) {
            this.previousClosingString = QuoteExtensionsKt.IsEnabledMessage(this, d5.doubleValue(), locale);
        }
        Double d6 = this.vWap;
        if (d6 != null) {
            int i6 = ColorUtilsCompanion + 71;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            this.vWapString = QuoteExtensionsKt.IsEnabledMessage(this, d6.doubleValue(), locale);
            int i8 = ColorUtilsCompanion + 125;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
        }
        Double d7 = this.bestBuyValue;
        if (d7 != null) {
            this.bestBuyValueString = QuoteExtensionsKt.IsEnabledMessage(this, d7.doubleValue(), locale);
        }
        Double d8 = this.bestSellValue;
        if (d8 != null) {
            this.bestSellValueString = QuoteExtensionsKt.IsEnabledMessage(this, d8.doubleValue(), locale);
        }
        return this;
    }

    public final boolean isFuture() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.areEqual(this.stockType, "FUTURE");
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        boolean z = Intrinsics.areEqual(this.stockType, "FUTURE") || Intrinsics.areEqual(this.stockType, FUT);
        int i3 = ColorUtilsCompanion + 99;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return z;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006"}, d2 = {"Lbr/com/xpinc/stock/exchange/domain/model/Quote$Companion;", "", "<init>", "()V", "", Quote.FUT, "Ljava/lang/String;", "FUTURE"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Double d = this.previousClosing;
        if (d == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d.doubleValue());
        }
        dest.writeString(this.previousClosingString);
        dest.writeString(this.asset);
        dest.writeString(this.symbolName);
        Double d2 = this.netChange;
        if (d2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d2.doubleValue());
        }
        dest.writeString(this.netChangeString);
        dest.writeString(this.name);
        Double d3 = this.value;
        if (d3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d3.doubleValue());
        }
        Double d4 = this.oldValue;
        if (d4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d4.doubleValue());
        }
        dest.writeString(this.valueString);
        Double d5 = this.opening;
        if (d5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d5.doubleValue());
        }
        dest.writeString(this.openingString);
        Double d6 = this.bestBuyValue;
        if (d6 == null) {
            int i4 = IsEnabledMessageCompanion + 81;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d6.doubleValue());
        }
        dest.writeString(this.bestBuyValueString);
        Double d7 = this.bestBuyQuantity;
        if (d7 == null) {
            int i6 = ColorUtilsCompanion + 59;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d7.doubleValue());
        }
        dest.writeString(this.bestBuyQuantityString);
        Double d8 = this.bestSellValue;
        if (d8 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d8.doubleValue());
        }
        dest.writeString(this.bestSellValueString);
        Double d9 = this.bestSellQuantity;
        if (d9 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d9.doubleValue());
        }
        dest.writeString(this.bestSellQuantityString);
        Double d10 = this.lowValue;
        if (d10 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d10.doubleValue());
        }
        dest.writeString(this.lowValueString);
        Double d11 = this.highValue;
        if (d11 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d11.doubleValue());
        }
        dest.writeString(this.highValueString);
        dest.writeString(this.status);
        dest.writeString(this.statusIsSale);
        dest.writeString(this.lastTime);
        dest.writeString(this.lastTimeString);
        Double d12 = this.availableQuantity;
        if (d12 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d12.doubleValue());
        }
        Double d13 = this.winLossValue;
        if (d13 == null) {
            int i8 = IsEnabledMessageCompanion + 105;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d13.doubleValue());
        }
        Integer num = this.tickDirection;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Integer num2 = this.decimalPlaces;
        if (num2 == null) {
            int i10 = ColorUtilsCompanion + 125;
            IsEnabledMessageCompanion = i10 % 128;
            if (i10 % 2 == 0) {
                dest.writeInt(1);
            } else {
                dest.writeInt(0);
            }
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        Double d14 = this.vWap;
        if (d14 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d14.doubleValue());
        }
        dest.writeString(this.vWapString);
        Double d15 = this.financialVolume;
        if (d15 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d15.doubleValue());
        }
        dest.writeString(this.financialVolumeString);
        Double d16 = this.numberOfTrades;
        if (d16 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d16.doubleValue());
        }
        dest.writeString(this.numberOfTradesString);
        Double d17 = this.theoreticalOpeningQty;
        if (d17 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d17.doubleValue());
        }
        dest.writeString(this.theoreticalOpeningQtyString);
        Double d18 = this.theoreticalOpeningPrice;
        if (d18 == null) {
            int i11 = ColorUtilsCompanion + 121;
            IsEnabledMessageCompanion = i11 % 128;
            if (i11 % 2 == 0) {
                dest.writeInt(1);
            } else {
                dest.writeInt(0);
            }
        } else {
            dest.writeInt(1);
            dest.writeDouble(d18.doubleValue());
        }
        dest.writeString(this.theoreticalOpeningPriceString);
        Exchange exchange = this.exchange;
        if (exchange == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(exchange.name());
        }
        dest.writeDouble(this.minOrderQuantity);
        dest.writeString(this.stockType);
        Double d19 = this.currencyIndex;
        if (d19 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d19.doubleValue());
        }
        Double d20 = this.multiplier;
        if (d20 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d20.doubleValue());
        }
        dest.writeString(this.securityType);
        dest.writeString(this.shortSecurityTypeText);
        dest.writeString(this.typeAction);
        StockDetail stockDetail = this.detail;
        if (stockDetail != null) {
            dest.writeInt(1);
            stockDetail.writeToParcel(dest, flags);
        } else {
            int i12 = ColorUtilsCompanion + 115;
            IsEnabledMessageCompanion = i12 % 128;
            int i13 = i12 % 2;
            dest.writeInt(0);
        }
    }

    public final String toString() {
        int i = 2 % 2;
        Double d = this.previousClosing;
        String str = this.previousClosingString;
        String str2 = this.asset;
        String str3 = this.symbolName;
        Double d2 = this.netChange;
        String str4 = this.netChangeString;
        String str5 = this.name;
        Double d3 = this.value;
        Double d4 = this.oldValue;
        String str6 = this.valueString;
        Double d5 = this.opening;
        String str7 = this.openingString;
        Double d6 = this.bestBuyValue;
        String str8 = this.bestBuyValueString;
        Double d7 = this.bestBuyQuantity;
        String str9 = this.bestBuyQuantityString;
        Double d8 = this.bestSellValue;
        String str10 = this.bestSellValueString;
        Double d9 = this.bestSellQuantity;
        String str11 = this.bestSellQuantityString;
        Double d10 = this.lowValue;
        String str12 = this.lowValueString;
        Double d11 = this.highValue;
        String str13 = this.highValueString;
        String str14 = this.status;
        String str15 = this.statusIsSale;
        String str16 = this.lastTime;
        String str17 = this.lastTimeString;
        Double d12 = this.availableQuantity;
        Double d13 = this.winLossValue;
        Integer num = this.tickDirection;
        Integer num2 = this.decimalPlaces;
        Double d14 = this.vWap;
        String str18 = this.vWapString;
        Double d15 = this.financialVolume;
        String str19 = this.financialVolumeString;
        Double d16 = this.numberOfTrades;
        String str20 = this.numberOfTradesString;
        Double d17 = this.theoreticalOpeningQty;
        String str21 = this.theoreticalOpeningQtyString;
        Double d18 = this.theoreticalOpeningPrice;
        String str22 = this.theoreticalOpeningPriceString;
        Exchange exchange = this.exchange;
        double d19 = this.minOrderQuantity;
        String str23 = this.stockType;
        Double d20 = this.currencyIndex;
        Double d21 = this.multiplier;
        String str24 = this.securityType;
        String str25 = this.shortSecurityTypeText;
        String str26 = this.typeAction;
        StockDetail stockDetail = this.detail;
        StringBuilder sb = new StringBuilder("Quote(previousClosing=");
        sb.append(d);
        sb.append(", previousClosingString=");
        sb.append(str);
        sb.append(", asset=");
        sb.append(str2);
        sb.append(", symbolName=");
        sb.append(str3);
        sb.append(", netChange=");
        sb.append(d2);
        sb.append(", netChangeString=");
        sb.append(str4);
        sb.append(", name=");
        sb.append(str5);
        sb.append(", value=");
        sb.append(d3);
        sb.append(", oldValue=");
        sb.append(d4);
        sb.append(", valueString=");
        sb.append(str6);
        sb.append(", opening=");
        sb.append(d5);
        sb.append(", openingString=");
        sb.append(str7);
        sb.append(", bestBuyValue=");
        sb.append(d6);
        sb.append(", bestBuyValueString=");
        sb.append(str8);
        sb.append(", bestBuyQuantity=");
        sb.append(d7);
        sb.append(", bestBuyQuantityString=");
        sb.append(str9);
        sb.append(", bestSellValue=");
        sb.append(d8);
        sb.append(", bestSellValueString=");
        sb.append(str10);
        sb.append(", bestSellQuantity=");
        sb.append(d9);
        sb.append(", bestSellQuantityString=");
        sb.append(str11);
        sb.append(", lowValue=");
        sb.append(d10);
        sb.append(", lowValueString=");
        sb.append(str12);
        sb.append(", highValue=");
        sb.append(d11);
        sb.append(", highValueString=");
        sb.append(str13);
        sb.append(", status=");
        sb.append(str14);
        sb.append(", statusIsSale=");
        sb.append(str15);
        sb.append(", lastTime=");
        sb.append(str16);
        sb.append(", lastTimeString=");
        sb.append(str17);
        sb.append(", availableQuantity=");
        sb.append(d12);
        sb.append(", winLossValue=");
        sb.append(d13);
        sb.append(", tickDirection=");
        sb.append(num);
        sb.append(", decimalPlaces=");
        sb.append(num2);
        sb.append(", vWap=");
        sb.append(d14);
        sb.append(", vWapString=");
        sb.append(str18);
        sb.append(", financialVolume=");
        sb.append(d15);
        sb.append(", financialVolumeString=");
        sb.append(str19);
        sb.append(", numberOfTrades=");
        sb.append(d16);
        sb.append(", numberOfTradesString=");
        sb.append(str20);
        sb.append(", theoreticalOpeningQty=");
        sb.append(d17);
        sb.append(", theoreticalOpeningQtyString=");
        sb.append(str21);
        sb.append(", theoreticalOpeningPrice=");
        sb.append(d18);
        sb.append(", theoreticalOpeningPriceString=");
        sb.append(str22);
        sb.append(", exchange=");
        sb.append(exchange);
        sb.append(", minOrderQuantity=");
        sb.append(d19);
        sb.append(", stockType=");
        sb.append(str23);
        sb.append(", currencyIndex=");
        sb.append(d20);
        sb.append(", multiplier=");
        sb.append(d21);
        sb.append(", securityType=");
        sb.append(str24);
        sb.append(", shortSecurityTypeText=");
        sb.append(str25);
        sb.append(", typeAction=");
        sb.append(str26);
        sb.append(", detail=");
        sb.append(stockDetail);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 41;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final void setWinLossValue(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 105;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.winLossValue = d;
        int i5 = i2 + 35;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setValueString(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.valueString = str;
        int i4 = ColorUtilsCompanion + 19;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setValue(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        this.value = d;
        int i5 = i3 + 25;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setVWapString(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 67;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Object obj = null;
        this.vWapString = str;
        if (i4 != 0) {
            obj.hashCode();
            throw null;
        }
        int i5 = i2 + 17;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final void setVWap(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 113;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.vWap = d;
        int i5 = i2 + 71;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setTickDirection(Integer num) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Object obj = null;
        this.tickDirection = num;
        if (i4 != 0) {
            throw null;
        }
        int i5 = i3 + 67;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setTheoreticalOpeningQtyString(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.theoreticalOpeningQtyString = str;
        if (i3 != 0) {
            int i4 = 59 / 0;
        }
    }

    public final void setTheoreticalOpeningQty(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        this.theoreticalOpeningQty = d;
        if (i4 == 0) {
            throw null;
        }
        int i5 = i3 + 111;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setTheoreticalOpeningPriceString(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        this.theoreticalOpeningPriceString = str;
        if (i4 != 0) {
            int i5 = 9 / 0;
        }
        int i6 = i3 + 3;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setTheoreticalOpeningPrice(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 27;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.theoreticalOpeningPrice = d;
        int i5 = i2 + 89;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 19 / 0;
        }
    }

    public final void setSymbolName(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        this.symbolName = str;
        int i5 = i3 + 75;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setStatusIsSale(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        this.statusIsSale = str;
        int i5 = i3 + 111;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setStatus(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 61;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.status = str;
        int i5 = i2 + 65;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final void setPreviousClosingString(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        this.previousClosingString = str;
        int i5 = i3 + 125;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setPreviousClosing(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 39;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.previousClosing = d;
        int i5 = i2 + 21;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setOpeningString(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        this.openingString = str;
        if (i4 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i3 + 95;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setOpening(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 105;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.opening = d;
        int i5 = i2 + 5;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setOldValue(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        this.oldValue = d;
        int i5 = i3 + 63;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setNumberOfTradesString(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 85;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.numberOfTradesString = str;
        if (i4 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i2 + 61;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 9 / 0;
        }
    }

    public final void setNumberOfTrades(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.numberOfTrades = d;
        if (i3 != 0) {
            throw null;
        }
    }

    public final void setNetChangeString(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 53;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.netChangeString = str;
        int i5 = i2 + 107;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setNetChange(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 71;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.netChange = d;
        int i5 = i2 + 15;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setName(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.name = str;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setMinOrderQuantity(double d) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        this.minOrderQuantity = d;
        if (i4 == 0) {
            throw null;
        }
        int i5 = i3 + 21;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setLowValueString(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        this.lowValueString = str;
        if (i4 == 0) {
            int i5 = 63 / 0;
        }
        int i6 = i3 + 123;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setLowValue(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.lowValue = d;
        if (i3 != 0) {
            throw null;
        }
    }

    public final void setLastTimeString(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 31;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.lastTimeString = str;
        int i5 = i2 + 49;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 12 / 0;
        }
    }

    public final void setLastTime(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        this.lastTime = str;
        int i5 = i3 + 123;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setHighValueString(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.highValueString = str;
        if (i3 == 0) {
            throw null;
        }
        int i4 = ColorUtilsCompanion + 15;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setHighValue(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        this.highValue = d;
        int i5 = i3 + 85;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setFinancialVolumeString(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 9;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.financialVolumeString = str;
        int i5 = i2 + 15;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final void setFinancialVolume(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        this.financialVolume = d;
        int i5 = i3 + 21;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setExchange(Exchange exchange) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Object obj = null;
        this.exchange = exchange;
        if (i4 == 0) {
            throw null;
        }
        int i5 = i3 + 51;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setDecimalPlaces(Integer num) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 3;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.decimalPlaces = num;
        if (i4 == 0) {
            throw null;
        }
        int i5 = i2 + 95;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setBestSellValueString(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 121;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.bestSellValueString = str;
        int i5 = i2 + 109;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setBestSellValue(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 45;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.bestSellValue = d;
        int i5 = i2 + 101;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 59 / 0;
        }
    }

    public final void setBestSellQuantityString(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        this.bestSellQuantityString = str;
        int i5 = i3 + 115;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 26 / 0;
        }
    }

    public final void setBestSellQuantity(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.bestSellQuantity = d;
        if (i3 != 0) {
            int i4 = 32 / 0;
        }
    }

    public final void setBestBuyValueString(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 11;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.bestBuyValueString = str;
        if (i4 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i2 + 103;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setBestBuyValue(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        this.bestBuyValue = d;
        int i5 = i3 + 71;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 88 / 0;
        }
    }

    public final void setBestBuyQuantityString(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        this.bestBuyQuantityString = str;
        int i5 = i3 + 69;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final void setBestBuyQuantity(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 85;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.bestBuyQuantity = d;
        if (i4 != 0) {
            int i5 = 49 / 0;
        }
        int i6 = i2 + 107;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setAvailableQuantity(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        this.availableQuantity = d;
        if (i4 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i3 + 107;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setAsset(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.asset = str;
        if (i3 == 0) {
            int i4 = 85 / 0;
        }
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int i;
        int iHashCode4;
        int i2;
        int iHashCode5;
        int i3;
        int iHashCode6;
        int i4;
        int iHashCode7;
        int i5;
        int i6;
        int i7;
        int i8;
        int iHashCode8;
        int i9;
        int iHashCode9;
        int i10 = 2 % 2;
        Double d = this.previousClosing;
        if (d == null) {
            int i11 = IsEnabledMessageCompanion + 77;
            ColorUtilsCompanion = i11 % 128;
            int i12 = i11 % 2;
            iHashCode = 0;
        } else {
            iHashCode = d.hashCode();
        }
        String str = this.previousClosingString;
        int iHashCode10 = str == null ? 0 : str.hashCode();
        String str2 = this.asset;
        int iHashCode11 = str2 == null ? 0 : str2.hashCode();
        String str3 = this.symbolName;
        int iHashCode12 = str3 == null ? 0 : str3.hashCode();
        Double d2 = this.netChange;
        if (d2 == null) {
            int i13 = IsEnabledMessageCompanion + 25;
            ColorUtilsCompanion = i13 % 128;
            int i14 = i13 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = d2.hashCode();
        }
        String str4 = this.netChangeString;
        int iHashCode13 = str4 == null ? 0 : str4.hashCode();
        String str5 = this.name;
        int iHashCode14 = str5 == null ? 0 : str5.hashCode();
        Double d3 = this.value;
        if (d3 == null) {
            int i15 = ColorUtilsCompanion + 103;
            IsEnabledMessageCompanion = i15 % 128;
            int i16 = i15 % 2;
            iHashCode3 = 0;
        } else {
            iHashCode3 = d3.hashCode();
        }
        Double d4 = this.oldValue;
        int iHashCode15 = d4 == null ? 0 : d4.hashCode();
        int iHashCode16 = this.valueString.hashCode();
        Double d5 = this.opening;
        int iHashCode17 = d5 == null ? 0 : d5.hashCode();
        String str6 = this.openingString;
        int iHashCode18 = str6 == null ? 0 : str6.hashCode();
        Double d6 = this.bestBuyValue;
        int iHashCode19 = d6 == null ? 0 : d6.hashCode();
        String str7 = this.bestBuyValueString;
        int iHashCode20 = 1;
        if (str7 == null) {
            int i17 = ColorUtilsCompanion + 115;
            i = iHashCode19;
            IsEnabledMessageCompanion = i17 % 128;
            iHashCode4 = i17 % 2 == 0 ? 1 : 0;
        } else {
            i = iHashCode19;
            iHashCode4 = str7.hashCode();
        }
        Double d7 = this.bestBuyQuantity;
        int iHashCode21 = d7 == null ? 0 : d7.hashCode();
        String str8 = this.bestBuyQuantityString;
        int iHashCode22 = str8 == null ? 0 : str8.hashCode();
        Double d8 = this.bestSellValue;
        int iHashCode23 = d8 == null ? 0 : d8.hashCode();
        String str9 = this.bestSellValueString;
        int iHashCode24 = str9 == null ? 0 : str9.hashCode();
        Double d9 = this.bestSellQuantity;
        int iHashCode25 = d9 == null ? 0 : d9.hashCode();
        String str10 = this.bestSellQuantityString;
        if (str10 == null) {
            int i18 = IsEnabledMessageCompanion + 101;
            i2 = iHashCode21;
            ColorUtilsCompanion = i18 % 128;
            iHashCode5 = i18 % 2 != 0 ? 1 : 0;
        } else {
            i2 = iHashCode21;
            iHashCode5 = str10.hashCode();
        }
        Double d10 = this.lowValue;
        int iHashCode26 = d10 == null ? 0 : d10.hashCode();
        String str11 = this.lowValueString;
        if (str11 == null) {
            int i19 = IsEnabledMessageCompanion + 105;
            i3 = iHashCode5;
            ColorUtilsCompanion = i19 % 128;
            iHashCode6 = i19 % 2 != 0 ? 1 : 0;
        } else {
            i3 = iHashCode5;
            iHashCode6 = str11.hashCode();
        }
        Double d11 = this.highValue;
        int iHashCode27 = d11 == null ? 0 : d11.hashCode();
        int iHashCode28 = this.highValueString.hashCode();
        String str12 = this.status;
        int iHashCode29 = str12 == null ? 0 : str12.hashCode();
        String str13 = this.statusIsSale;
        int iHashCode30 = str13 == null ? 0 : str13.hashCode();
        String str14 = this.lastTime;
        int iHashCode31 = str14 == null ? 0 : str14.hashCode();
        String str15 = this.lastTimeString;
        int iHashCode32 = str15 == null ? 0 : str15.hashCode();
        Double d12 = this.availableQuantity;
        int iHashCode33 = d12 == null ? 0 : d12.hashCode();
        Double d13 = this.winLossValue;
        int iHashCode34 = d13 == null ? 0 : d13.hashCode();
        Integer num = this.tickDirection;
        int iHashCode35 = num == null ? 0 : num.hashCode();
        Integer num2 = this.decimalPlaces;
        int iHashCode36 = num2 == null ? 0 : num2.hashCode();
        Double d14 = this.vWap;
        int iHashCode37 = d14 == null ? 0 : d14.hashCode();
        String str16 = this.vWapString;
        int iHashCode38 = str16 == null ? 0 : str16.hashCode();
        Double d15 = this.financialVolume;
        if (d15 == null) {
            int i20 = ColorUtilsCompanion + 101;
            i4 = iHashCode6;
            IsEnabledMessageCompanion = i20 % 128;
            int i21 = i20 % 2;
            iHashCode7 = 0;
        } else {
            i4 = iHashCode6;
            iHashCode7 = d15.hashCode();
        }
        String str17 = this.financialVolumeString;
        if (str17 == null) {
            i5 = iHashCode7;
            i6 = 0;
        } else {
            int iHashCode39 = str17.hashCode();
            int i22 = IsEnabledMessageCompanion + 99;
            i5 = iHashCode7;
            ColorUtilsCompanion = i22 % 128;
            int i23 = i22 % 2;
            i6 = iHashCode39;
        }
        Double d16 = this.numberOfTrades;
        if (d16 == null) {
            int i24 = IsEnabledMessageCompanion + 17;
            i7 = i6;
            ColorUtilsCompanion = i24 % 128;
            if (i24 % 2 == 0) {
                iHashCode20 = 0;
            }
        } else {
            i7 = i6;
            iHashCode20 = d16.hashCode();
        }
        String str18 = this.numberOfTradesString;
        int iHashCode40 = str18 == null ? 0 : str18.hashCode();
        Double d17 = this.theoreticalOpeningQty;
        int iHashCode41 = d17 == null ? 0 : d17.hashCode();
        String str19 = this.theoreticalOpeningQtyString;
        int iHashCode42 = str19 == null ? 0 : str19.hashCode();
        Double d18 = this.theoreticalOpeningPrice;
        if (d18 == null) {
            int i25 = ColorUtilsCompanion + 99;
            i8 = iHashCode40;
            IsEnabledMessageCompanion = i25 % 128;
            int i26 = i25 % 2;
            iHashCode8 = 0;
        } else {
            i8 = iHashCode40;
            iHashCode8 = d18.hashCode();
        }
        String str20 = this.theoreticalOpeningPriceString;
        int iHashCode43 = str20 == null ? 0 : str20.hashCode();
        Exchange exchange = this.exchange;
        if (exchange == null) {
            i9 = iHashCode18;
            iHashCode9 = 0;
        } else {
            i9 = iHashCode18;
            iHashCode9 = exchange.hashCode();
        }
        int iM = UByte$$ExternalSyntheticBackport0.m(this.minOrderQuantity);
        String str21 = this.stockType;
        int iHashCode44 = str21 == null ? 0 : str21.hashCode();
        Double d19 = this.currencyIndex;
        int iHashCode45 = d19 == null ? 0 : d19.hashCode();
        Double d20 = this.multiplier;
        int iHashCode46 = d20 == null ? 0 : d20.hashCode();
        String str22 = this.securityType;
        int iHashCode47 = str22 == null ? 0 : str22.hashCode();
        String str23 = this.shortSecurityTypeText;
        int iHashCode48 = str23 == null ? 0 : str23.hashCode();
        String str24 = this.typeAction;
        int iHashCode49 = str24 == null ? 0 : str24.hashCode();
        StockDetail stockDetail = this.detail;
        return (((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((iHashCode * 31) + iHashCode10) * 31) + iHashCode11) * 31) + iHashCode12) * 31) + iHashCode2) * 31) + iHashCode13) * 31) + iHashCode14) * 31) + iHashCode3) * 31) + iHashCode15) * 31) + iHashCode16) * 31) + iHashCode17) * 31) + i9) * 31) + i) * 31) + iHashCode4) * 31) + i2) * 31) + iHashCode22) * 31) + iHashCode23) * 31) + iHashCode24) * 31) + iHashCode25) * 31) + i3) * 31) + iHashCode26) * 31) + i4) * 31) + iHashCode27) * 31) + iHashCode28) * 31) + iHashCode29) * 31) + iHashCode30) * 31) + iHashCode31) * 31) + iHashCode32) * 31) + iHashCode33) * 31) + iHashCode34) * 31) + iHashCode35) * 31) + iHashCode36) * 31) + iHashCode37) * 31) + iHashCode38) * 31) + i5) * 31) + i7) * 31) + iHashCode20) * 31) + i8) * 31) + iHashCode41) * 31) + iHashCode42) * 31) + iHashCode8) * 31) + iHashCode43) * 31) + iHashCode9) * 31) + iM) * 31) + iHashCode44) * 31) + iHashCode45) * 31) + iHashCode46) * 31) + iHashCode47) * 31) + iHashCode48) * 31) + iHashCode49) * 31) + (stockDetail != null ? stockDetail.hashCode() : 0);
    }

    public final Double getWinLossValue() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Double d = this.winLossValue;
        int i4 = i3 + 45;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 63 / 0;
        }
        return d;
    }

    public final String getValueString() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.valueString;
        int i5 = i3 + 83;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final Double getValue() {
        Double d;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            d = this.value;
            int i4 = 59 / 0;
        } else {
            d = this.value;
        }
        int i5 = i3 + 11;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String getVWapString() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 9;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.vWapString;
            int i4 = 38 / 0;
        } else {
            str = this.vWapString;
        }
        int i5 = i2 + 21;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 46 / 0;
        }
        return str;
    }

    public final Double getVWap() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Double d = this.vWap;
        int i5 = i3 + 79;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String getTypeAction() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.typeAction;
        int i5 = i3 + 103;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Integer getTickDirection() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 39;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.tickDirection;
        int i5 = i2 + 71;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final String getTheoreticalOpeningQtyString() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 75;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.theoreticalOpeningQtyString;
        int i5 = i2 + 17;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Double getTheoreticalOpeningQty() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Double d = this.theoreticalOpeningQty;
        int i5 = i3 + 1;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public final String getTheoreticalOpeningPriceString() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 35;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.theoreticalOpeningPriceString;
        int i5 = i2 + 23;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Double getTheoreticalOpeningPrice() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 7;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.theoreticalOpeningPrice;
        int i5 = i2 + 27;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getSymbolName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.symbolName;
        int i5 = i3 + 101;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 23 / 0;
        }
        return str;
    }

    public final String getStockType() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.stockType;
        int i4 = i3 + 87;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String getStatusIsSale() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.statusIsSale;
        if (i3 == 0) {
            int i4 = 12 / 0;
        }
        return str;
    }

    public final String getStatus() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.status;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getShortSecurityTypeText() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.shortSecurityTypeText;
        if (i3 == 0) {
            int i4 = 36 / 0;
        }
        return str;
    }

    public final String getSecurityType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 85;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.securityType;
        int i4 = i2 + 69;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getPreviousClosingString() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.previousClosingString;
        int i5 = i3 + 97;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double getPreviousClosing() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.previousClosing;
        }
        throw null;
    }

    public final String getOpeningString() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 49;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.openingString;
        int i5 = i2 + 111;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Double getOpening() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Double d = this.opening;
        int i5 = i3 + 115;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double getOldValue() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Double d = this.oldValue;
        int i5 = i3 + 31;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String getNumberOfTradesString() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 113;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.numberOfTradesString;
        int i4 = i2 + 119;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final Double getNumberOfTrades() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 105;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.numberOfTrades;
        int i5 = i2 + 13;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 92 / 0;
        }
        return d;
    }

    public final String getNetChangeString() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.netChangeString;
        int i5 = i3 + 89;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Double getNetChange() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Double d = this.netChange;
        int i5 = i3 + 59;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String getName() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.name;
        int i4 = i3 + 119;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final Double getMultiplier() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 103;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.multiplier;
        int i5 = i2 + 89;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 14 / 0;
        }
        return d;
    }

    public final double getMinOrderQuantity() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.minOrderQuantity;
        }
        int i3 = 89 / 0;
        return this.minOrderQuantity;
    }

    public final String getLowValueString() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 13;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.lowValueString;
        int i5 = i2 + 51;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double getLowValue() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 77;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        Double d = this.lowValue;
        int i4 = i2 + 45;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final String getLastTimeString() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.lastTimeString;
        }
        throw null;
    }

    public final String getLastTime() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 93;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.lastTime;
        int i5 = i2 + 7;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getHighValueString() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.highValueString;
        int i5 = i3 + 93;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final Double getHighValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Double d = this.highValue;
        if (i3 != 0) {
            int i4 = 57 / 0;
        }
        return d;
    }

    public final String getFinancialVolumeString() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.financialVolumeString;
        int i4 = i3 + 89;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final Double getFinancialVolume() {
        Double d;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 1;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            d = this.financialVolume;
            int i4 = 62 / 0;
        } else {
            d = this.financialVolume;
        }
        int i5 = i2 + 35;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 97 / 0;
        }
        return d;
    }

    public final Exchange getExchange() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Exchange exchange = this.exchange;
        int i4 = i3 + 73;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return exchange;
    }

    public final StockDetail getDetail() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 83;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        StockDetail stockDetail = this.detail;
        int i5 = i2 + 117;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 61 / 0;
        }
        return stockDetail;
    }

    public final Integer getDecimalPlaces() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 51;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.decimalPlaces;
        int i5 = i2 + 3;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return num;
        }
        throw null;
    }

    public final Double getCurrencyIndex() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 123;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.currencyIndex;
        int i5 = i2 + 15;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String getBestSellValueString() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.bestSellValueString;
        int i5 = i3 + 47;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 87 / 0;
        }
        return str;
    }

    public final Double getBestSellValue() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.bestSellValue;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getBestSellQuantityString() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 119;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.bestSellQuantityString;
        int i5 = i2 + 47;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Double getBestSellQuantity() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Double d = this.bestSellQuantity;
        int i5 = i3 + 23;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String getBestBuyValueString() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.bestBuyValueString;
        int i5 = i3 + 49;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double getBestBuyValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 31;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.bestBuyValue;
        int i5 = i2 + 31;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public final String getBestBuyQuantityString() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 125;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.bestBuyQuantityString;
        int i5 = i2 + 75;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final Double getBestBuyQuantity() {
        Double d;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            d = this.bestBuyQuantity;
            int i4 = 66 / 0;
        } else {
            d = this.bestBuyQuantity;
        }
        int i5 = i3 + 67;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double getAvailableQuantity() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Double d = this.availableQuantity;
        int i5 = i3 + 109;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String getAsset() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 5;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.asset;
        int i5 = i2 + 117;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 13 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof Quote)) {
            return false;
        }
        Quote quote = (Quote) other;
        if (!Intrinsics.areEqual((Object) this.previousClosing, (Object) quote.previousClosing)) {
            int i2 = ColorUtilsCompanion + 115;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.previousClosingString, quote.previousClosingString) || !Intrinsics.areEqual(this.asset, quote.asset) || !Intrinsics.areEqual(this.symbolName, quote.symbolName) || !Intrinsics.areEqual((Object) this.netChange, (Object) quote.netChange)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.netChangeString, quote.netChangeString)) {
            int i4 = IsEnabledMessageCompanion + 57;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.name, quote.name) || !Intrinsics.areEqual((Object) this.value, (Object) quote.value)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.oldValue, (Object) quote.oldValue)) {
            int i6 = IsEnabledMessageCompanion + 47;
            ColorUtilsCompanion = i6 % 128;
            return i6 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.valueString, quote.valueString) || (!Intrinsics.areEqual((Object) this.opening, (Object) quote.opening)) || !Intrinsics.areEqual(this.openingString, quote.openingString) || !Intrinsics.areEqual((Object) this.bestBuyValue, (Object) quote.bestBuyValue) || !Intrinsics.areEqual(this.bestBuyValueString, quote.bestBuyValueString)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.bestBuyQuantity, (Object) quote.bestBuyQuantity)) {
            int i7 = IsEnabledMessageCompanion + 49;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.bestBuyQuantityString, quote.bestBuyQuantityString) || !Intrinsics.areEqual((Object) this.bestSellValue, (Object) quote.bestSellValue) || !Intrinsics.areEqual(this.bestSellValueString, quote.bestSellValueString) || !Intrinsics.areEqual((Object) this.bestSellQuantity, (Object) quote.bestSellQuantity)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.bestSellQuantityString, quote.bestSellQuantityString)) {
            int i9 = ColorUtilsCompanion + 45;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.lowValue, (Object) quote.lowValue)) {
            int i11 = IsEnabledMessageCompanion + 3;
            ColorUtilsCompanion = i11 % 128;
            return i11 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.lowValueString, quote.lowValueString) || !Intrinsics.areEqual((Object) this.highValue, (Object) quote.highValue) || !Intrinsics.areEqual(this.highValueString, quote.highValueString) || !Intrinsics.areEqual(this.status, quote.status) || !Intrinsics.areEqual(this.statusIsSale, quote.statusIsSale) || !Intrinsics.areEqual(this.lastTime, quote.lastTime) || !Intrinsics.areEqual(this.lastTimeString, quote.lastTimeString) || !Intrinsics.areEqual((Object) this.availableQuantity, (Object) quote.availableQuantity) || !Intrinsics.areEqual((Object) this.winLossValue, (Object) quote.winLossValue) || !Intrinsics.areEqual(this.tickDirection, quote.tickDirection)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.decimalPlaces, quote.decimalPlaces)) {
            int i12 = ColorUtilsCompanion + 75;
            IsEnabledMessageCompanion = i12 % 128;
            int i13 = i12 % 2;
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.vWap, (Object) quote.vWap) || !Intrinsics.areEqual(this.vWapString, quote.vWapString) || !Intrinsics.areEqual((Object) this.financialVolume, (Object) quote.financialVolume) || !Intrinsics.areEqual(this.financialVolumeString, quote.financialVolumeString) || !Intrinsics.areEqual((Object) this.numberOfTrades, (Object) quote.numberOfTrades) || (!Intrinsics.areEqual(this.numberOfTradesString, quote.numberOfTradesString)) || !Intrinsics.areEqual((Object) this.theoreticalOpeningQty, (Object) quote.theoreticalOpeningQty)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.theoreticalOpeningQtyString, quote.theoreticalOpeningQtyString)) {
            int i14 = ColorUtilsCompanion + 11;
            IsEnabledMessageCompanion = i14 % 128;
            return i14 % 2 == 0;
        }
        if (!Intrinsics.areEqual((Object) this.theoreticalOpeningPrice, (Object) quote.theoreticalOpeningPrice)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.theoreticalOpeningPriceString, quote.theoreticalOpeningPriceString)) {
            int i15 = ColorUtilsCompanion + 39;
            IsEnabledMessageCompanion = i15 % 128;
            int i16 = i15 % 2;
            return false;
        }
        if (this.exchange != quote.exchange || Double.compare(this.minOrderQuantity, quote.minOrderQuantity) != 0 || !Intrinsics.areEqual(this.stockType, quote.stockType) || !Intrinsics.areEqual((Object) this.currencyIndex, (Object) quote.currencyIndex) || (!Intrinsics.areEqual((Object) this.multiplier, (Object) quote.multiplier)) || !Intrinsics.areEqual(this.securityType, quote.securityType) || !Intrinsics.areEqual(this.shortSecurityTypeText, quote.shortSecurityTypeText) || !Intrinsics.areEqual(this.typeAction, quote.typeAction)) {
            return false;
        }
        if (Intrinsics.areEqual(this.detail, quote.detail)) {
            return true;
        }
        int i17 = IsEnabledMessageCompanion + 55;
        ColorUtilsCompanion = i17 % 128;
        return i17 % 2 != 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 69;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 115;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    public final Quote copy(Double previousClosing, String previousClosingString, String asset, String symbolName, Double netChange, String netChangeString, String name, Double value, Double oldValue, String valueString, Double opening, String openingString, Double bestBuyValue, String bestBuyValueString, Double bestBuyQuantity, String bestBuyQuantityString, Double bestSellValue, String bestSellValueString, Double bestSellQuantity, String bestSellQuantityString, Double lowValue, String lowValueString, Double highValue, String highValueString, String status, String statusIsSale, String lastTime, String lastTimeString, Double availableQuantity, Double winLossValue, Integer tickDirection, Integer decimalPlaces, Double vWap, String vWapString, Double financialVolume, String financialVolumeString, Double numberOfTrades, String numberOfTradesString, Double theoreticalOpeningQty, String theoreticalOpeningQtyString, Double theoreticalOpeningPrice, String theoreticalOpeningPriceString, Exchange exchange, double minOrderQuantity, String stockType, Double currencyIndex, Double multiplier, String securityType, String shortSecurityTypeText, String typeAction, StockDetail detail) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(valueString, "");
        Intrinsics.checkNotNullParameter(highValueString, "");
        Quote quote = new Quote(previousClosing, previousClosingString, asset, symbolName, netChange, netChangeString, name, value, oldValue, valueString, opening, openingString, bestBuyValue, bestBuyValueString, bestBuyQuantity, bestBuyQuantityString, bestSellValue, bestSellValueString, bestSellQuantity, bestSellQuantityString, lowValue, lowValueString, highValue, highValueString, status, statusIsSale, lastTime, lastTimeString, availableQuantity, winLossValue, tickDirection, decimalPlaces, vWap, vWapString, financialVolume, financialVolumeString, numberOfTrades, numberOfTradesString, theoreticalOpeningQty, theoreticalOpeningQtyString, theoreticalOpeningPrice, theoreticalOpeningPriceString, exchange, minOrderQuantity, stockType, currencyIndex, multiplier, securityType, shortSecurityTypeText, typeAction, detail);
        int i2 = IsEnabledMessageCompanion + 19;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return quote;
    }

    public final Double component9() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 35;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.oldValue;
        int i5 = i2 + 9;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double component8() {
        Double d;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 47;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            d = this.value;
            int i4 = 94 / 0;
        } else {
            d = this.value;
        }
        int i5 = i2 + 23;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.name;
        int i4 = i3 + 111;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component6() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            str = this.netChangeString;
            int i4 = 41 / 0;
        } else {
            str = this.netChangeString;
        }
        int i5 = i3 + 111;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final StockDetail component51() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockDetail stockDetail = this.detail;
        if (i3 != 0) {
            int i4 = 22 / 0;
        }
        return stockDetail;
    }

    public final String component50() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.typeAction;
        }
        throw null;
    }

    public final Double component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Double d = this.netChange;
        int i5 = i3 + 55;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String component49() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.shortSecurityTypeText;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component48() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.securityType;
        }
        throw null;
    }

    public final Double component47() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.multiplier;
        }
        throw null;
    }

    public final Double component46() {
        Double d;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            d = this.currencyIndex;
            int i4 = 51 / 0;
        } else {
            d = this.currencyIndex;
        }
        int i5 = i3 + 9;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String component45() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.stockType;
        }
        throw null;
    }

    public final double component44() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 73;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        double d = this.minOrderQuantity;
        int i5 = i2 + 45;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Exchange component43() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 45;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Exchange exchange = this.exchange;
        int i5 = i2 + 81;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return exchange;
    }

    public final String component42() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 41;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.theoreticalOpeningPriceString;
        int i5 = i2 + 7;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Double component41() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.theoreticalOpeningPrice;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component40() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.theoreticalOpeningQtyString;
        int i5 = i3 + 27;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 55;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.symbolName;
        int i4 = i2 + 51;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final Double component39() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Double d = this.theoreticalOpeningQty;
        int i5 = i3 + 11;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String component38() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.numberOfTradesString;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double component37() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Double d = this.numberOfTrades;
        int i5 = i3 + 69;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 28 / 0;
        }
        return d;
    }

    public final String component36() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.financialVolumeString;
        }
        throw null;
    }

    public final Double component35() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Double d = this.financialVolume;
        int i4 = i3 + 51;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final String component34() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.vWapString;
        int i5 = i3 + 69;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Double component33() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.vWap;
        }
        throw null;
    }

    public final Integer component32() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 57;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.decimalPlaces;
        int i5 = i2 + 67;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return num;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Integer component31() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Integer num = this.tickDirection;
        int i5 = i3 + 47;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final Double component30() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Double d = this.winLossValue;
        int i5 = i3 + 65;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.asset;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double component29() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Double d = this.availableQuantity;
        int i5 = i3 + 21;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String component28() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.lastTimeString;
        }
        throw null;
    }

    public final String component27() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.lastTime;
        int i5 = i3 + 101;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component26() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            str = this.statusIsSale;
            int i4 = 57 / 0;
        } else {
            str = this.statusIsSale;
        }
        int i5 = i3 + 93;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component25() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.status;
        if (i3 == 0) {
            int i4 = 17 / 0;
        }
        return str;
    }

    public final String component24() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 47;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.highValueString;
            int i4 = 54 / 0;
        } else {
            str = this.highValueString;
        }
        int i5 = i2 + 31;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final Double component23() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 83;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.highValue;
        int i5 = i2 + 33;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String component22() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.lowValueString;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double component21() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 69;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.lowValue;
        int i5 = i2 + 25;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final String component20() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.bestSellQuantityString;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.previousClosingString;
        int i5 = i3 + 89;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Double component19() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 71;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        Double d = this.bestSellQuantity;
        int i4 = i2 + 107;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public final String component18() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 57;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.bestSellValueString;
        int i5 = i2 + 23;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Double component17() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.bestSellValue;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component16() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.bestBuyQuantityString;
        int i5 = i3 + 1;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Double component15() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Double d = this.bestBuyQuantity;
        if (i3 != 0) {
            int i4 = 86 / 0;
        }
        return d;
    }

    public final String component14() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 73;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.bestBuyValueString;
        int i5 = i2 + 99;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double component13() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Double d = this.bestBuyValue;
        if (i3 == 0) {
            int i4 = 17 / 0;
        }
        return d;
    }

    public final String component12() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 71;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.openingString;
        int i5 = i2 + 59;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<Quote> {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Quote[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 99;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                FlutterError(i);
                throw null;
            }
            Quote[] quoteArrFlutterError = FlutterError(i);
            int i4 = ColorUtilsCompanion + 47;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                return quoteArrFlutterError;
            }
            throw null;
        }

        private static Quote[] FlutterError(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion;
            int i4 = i3 + 39;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            Quote[] quoteArr = new Quote[i];
            int i6 = i3 + 37;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return quoteArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Quote createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtils + 113;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Quote quoteIsEnabledMessage = IsEnabledMessage(parcel);
            int i4 = ColorUtilsCompanion + 113;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                return quoteIsEnabledMessage;
            }
            throw null;
        }

        private static Quote IsEnabledMessage(Parcel parcel) {
            Double dValueOf;
            Double d;
            Double dValueOf2;
            Double dValueOf3;
            Double dValueOf4;
            Double dValueOf5;
            Double dValueOf6;
            Double d2;
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            if (parcel.readInt() == 0) {
                int i2 = ColorUtilsCompanion + 47;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    int i3 = 13 / 0;
                }
                dValueOf = null;
            } else {
                dValueOf = Double.valueOf(parcel.readDouble());
            }
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            Double dValueOf7 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            if (parcel.readInt() == 0) {
                d = null;
            } else {
                Double dValueOf8 = Double.valueOf(parcel.readDouble());
                int i4 = ColorUtilsCompanion + 15;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                d = dValueOf8;
            }
            Double dValueOf9 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            String string6 = parcel.readString();
            Double dValueOf10 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            String string7 = parcel.readString();
            if (parcel.readInt() == 0) {
                int i6 = ColorUtilsCompanion + 109;
                ColorUtils = i6 % 128;
                if (i6 % 2 == 0) {
                    int i7 = 19 / 0;
                }
                dValueOf2 = null;
            } else {
                dValueOf2 = Double.valueOf(parcel.readDouble());
            }
            String string8 = parcel.readString();
            Double dValueOf11 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            String string9 = parcel.readString();
            if (parcel.readInt() == 0) {
                int i8 = ColorUtilsCompanion + 31;
                ColorUtils = i8 % 128;
                int i9 = i8 % 2;
                dValueOf3 = null;
            } else {
                dValueOf3 = Double.valueOf(parcel.readDouble());
            }
            String string10 = parcel.readString();
            Double dValueOf12 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            String string11 = parcel.readString();
            Double dValueOf13 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            String string12 = parcel.readString();
            Double dValueOf14 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            String string13 = parcel.readString();
            String string14 = parcel.readString();
            String string15 = parcel.readString();
            String string16 = parcel.readString();
            String string17 = parcel.readString();
            if (parcel.readInt() == 0) {
                int i10 = ColorUtilsCompanion + 91;
                ColorUtils = i10 % 128;
                int i11 = i10 % 2;
                dValueOf4 = null;
            } else {
                dValueOf4 = Double.valueOf(parcel.readDouble());
            }
            Double dValueOf15 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            Integer numValueOf2 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            if (parcel.readInt() == 0) {
                dValueOf5 = null;
            } else {
                dValueOf5 = Double.valueOf(parcel.readDouble());
                int i12 = ColorUtils + 39;
                ColorUtilsCompanion = i12 % 128;
                if (i12 % 2 != 0) {
                    int i13 = 2 / 2;
                }
            }
            String string18 = parcel.readString();
            if (parcel.readInt() == 0) {
                int i14 = ColorUtilsCompanion + 1;
                ColorUtils = i14 % 128;
                if (i14 % 2 == 0) {
                    int i15 = 24 / 0;
                }
                dValueOf6 = null;
            } else {
                dValueOf6 = Double.valueOf(parcel.readDouble());
            }
            String string19 = parcel.readString();
            Double dValueOf16 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            String string20 = parcel.readString();
            Double dValueOf17 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            String string21 = parcel.readString();
            Double dValueOf18 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            String string22 = parcel.readString();
            Exchange exchangeValueOf = parcel.readInt() == 0 ? null : Exchange.valueOf(parcel.readString());
            double d3 = parcel.readDouble();
            String string23 = parcel.readString();
            if (parcel.readInt() == 0) {
                d2 = null;
            } else {
                Double dValueOf19 = Double.valueOf(parcel.readDouble());
                int i16 = ColorUtilsCompanion + 31;
                d2 = dValueOf19;
                ColorUtils = i16 % 128;
                int i17 = i16 % 2;
            }
            return new Quote(dValueOf, string, string2, string3, dValueOf7, string4, string5, d, dValueOf9, string6, dValueOf10, string7, dValueOf2, string8, dValueOf11, string9, dValueOf3, string10, dValueOf12, string11, dValueOf13, string12, dValueOf14, string13, string14, string15, string16, string17, dValueOf4, dValueOf15, numValueOf, numValueOf2, dValueOf5, string18, dValueOf6, string19, dValueOf16, string20, dValueOf17, string21, dValueOf18, string22, exchangeValueOf, d3, string23, d2, parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : StockDetail.CREATOR.createFromParcel(parcel));
        }
    }

    public final Double component11() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Double d = this.opening;
        int i4 = i3 + 115;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 50 / 0;
        }
        return d;
    }

    public final String component10() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.valueString;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 41;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.previousClosing;
        int i5 = i2 + 55;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public static /* synthetic */ Quote copy$default(Quote quote, Double d, String str, String str2, String str3, Double d2, String str4, String str5, Double d3, Double d4, String str6, Double d5, String str7, Double d6, String str8, Double d7, String str9, Double d8, String str10, Double d9, String str11, Double d10, String str12, Double d11, String str13, String str14, String str15, String str16, String str17, Double d12, Double d13, Integer num, Integer num2, Double d14, String str18, Double d15, String str19, Double d16, String str20, Double d17, String str21, Double d18, String str22, Exchange exchange, double d19, String str23, Double d20, Double d21, String str24, String str25, String str26, StockDetail stockDetail, int i, int i2, Object obj) {
        Double d22;
        String str27;
        String str28;
        Double d23;
        Double d24;
        Double d25;
        String str29;
        String str30;
        String str31;
        String str32;
        Double d26;
        Integer num3;
        String str33;
        String str34;
        String str35;
        Double d27;
        Double d28;
        Exchange exchange2;
        int i3 = 2 % 2;
        int i4 = ColorUtilsCompanion;
        int i5 = i4 + 69;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        Double d29 = (i & 1) != 0 ? quote.previousClosing : d;
        String str36 = (i & 2) != 0 ? quote.previousClosingString : str;
        String str37 = (i & 4) != 0 ? quote.asset : str2;
        String str38 = (i & 8) != 0 ? quote.symbolName : str3;
        if ((i & 16) != 0) {
            int i7 = i4 + 63;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            d22 = quote.netChange;
        } else {
            d22 = d2;
        }
        if ((i & 32) != 0) {
            int i9 = i4 + 59;
            IsEnabledMessageCompanion = i9 % 128;
            if (i9 % 2 == 0) {
                String str39 = quote.netChangeString;
                throw null;
            }
            str27 = quote.netChangeString;
        } else {
            str27 = str4;
        }
        String str40 = (i & 64) != 0 ? quote.name : str5;
        Double d30 = (i & 128) != 0 ? quote.value : d3;
        Double d31 = (i & 256) != 0 ? quote.oldValue : d4;
        String str41 = (i & 512) != 0 ? quote.valueString : str6;
        Double d32 = (i & 1024) != 0 ? quote.opening : d5;
        String str42 = (i & 2048) != 0 ? quote.openingString : str7;
        if ((i & 4096) != 0) {
            int i10 = IsEnabledMessageCompanion + 55;
            str28 = str42;
            ColorUtilsCompanion = i10 % 128;
            int i11 = i10 % 2;
            d23 = quote.bestBuyValue;
        } else {
            str28 = str42;
            d23 = d6;
        }
        String str43 = (i & 8192) != 0 ? quote.bestBuyValueString : str8;
        Double d33 = (i & 16384) != 0 ? quote.bestBuyQuantity : d7;
        String str44 = (i & 32768) != 0 ? quote.bestBuyQuantityString : str9;
        Double d34 = (i & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? quote.bestSellValue : d8;
        String str45 = (i & 131072) != 0 ? quote.bestSellValueString : str10;
        Double d35 = (i & 262144) != 0 ? quote.bestSellQuantity : d9;
        if ((i & 524288) != 0) {
            d25 = d35;
            int i12 = ColorUtilsCompanion + 123;
            d24 = d23;
            IsEnabledMessageCompanion = i12 % 128;
            int i13 = i12 % 2;
            str29 = quote.bestSellQuantityString;
            if (i13 == 0) {
                int i14 = 89 / 0;
            }
        } else {
            d24 = d23;
            d25 = d35;
            str29 = str11;
        }
        Double d36 = (1048576 & i) != 0 ? quote.lowValue : d10;
        String str46 = (i & 2097152) != 0 ? quote.lowValueString : str12;
        Double d37 = (i & ErrorCode.YT_SDK_VERIFY_ERROR) != 0 ? quote.highValue : d11;
        String str47 = (i & 8388608) != 0 ? quote.highValueString : str13;
        if ((i & 16777216) != 0) {
            str31 = str47;
            int i15 = ColorUtilsCompanion + 49;
            str30 = str29;
            IsEnabledMessageCompanion = i15 % 128;
            int i16 = i15 % 2;
            str32 = quote.status;
        } else {
            str30 = str29;
            str31 = str47;
            str32 = str14;
        }
        String str48 = (33554432 & i) != 0 ? quote.statusIsSale : str15;
        String str49 = (i & 67108864) != 0 ? quote.lastTime : str16;
        String str50 = (i & C.BUFFER_FLAG_FIRST_SAMPLE) != 0 ? quote.lastTimeString : str17;
        Double d38 = (i & 268435456) != 0 ? quote.availableQuantity : d12;
        Double d39 = (i & 536870912) != 0 ? quote.winLossValue : d13;
        Integer num4 = (i & 1073741824) != 0 ? quote.tickDirection : num;
        Integer num5 = (i & Integer.MIN_VALUE) != 0 ? quote.decimalPlaces : num2;
        Double d40 = (i2 & 1) != 0 ? quote.vWap : d14;
        String str51 = (i2 & 2) != 0 ? quote.vWapString : str18;
        Double d41 = (i2 & 4) != 0 ? quote.financialVolume : d15;
        if ((i2 & 8) != 0) {
            d26 = d41;
            int i17 = IsEnabledMessageCompanion + 77;
            num3 = num4;
            ColorUtilsCompanion = i17 % 128;
            int i18 = i17 % 2;
            str33 = quote.financialVolumeString;
        } else {
            d26 = d41;
            num3 = num4;
            str33 = str19;
        }
        Double d42 = (i2 & 16) != 0 ? quote.numberOfTrades : d16;
        String str52 = (i2 & 32) != 0 ? quote.numberOfTradesString : str20;
        if ((i2 & 64) != 0) {
            str35 = str52;
            int i19 = ColorUtilsCompanion + 95;
            str34 = str33;
            IsEnabledMessageCompanion = i19 % 128;
            if (i19 % 2 == 0) {
                Double d43 = quote.theoreticalOpeningQty;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            d27 = quote.theoreticalOpeningQty;
        } else {
            str34 = str33;
            str35 = str52;
            d27 = d17;
        }
        String str53 = (i2 & 128) != 0 ? quote.theoreticalOpeningQtyString : str21;
        Double d44 = (i2 & 256) != 0 ? quote.theoreticalOpeningPrice : d18;
        String str54 = (i2 & 512) != 0 ? quote.theoreticalOpeningPriceString : str22;
        if ((i2 & 1024) != 0) {
            int i20 = IsEnabledMessageCompanion + 65;
            d28 = d27;
            int i21 = i20 % 128;
            ColorUtilsCompanion = i21;
            int i22 = i20 % 2;
            Exchange exchange3 = quote.exchange;
            int i23 = i21 + 61;
            IsEnabledMessageCompanion = i23 % 128;
            int i24 = i23 % 2;
            exchange2 = exchange3;
        } else {
            d28 = d27;
            exchange2 = exchange;
        }
        return quote.copy(d29, str36, str37, str38, d22, str27, str40, d30, d31, str41, d32, str28, d24, str43, d33, str44, d34, str45, d25, str30, d36, str46, d37, str31, str32, str48, str49, str50, d38, d39, num3, num5, d40, str51, d26, str34, d42, str35, d28, str53, d44, str54, exchange2, (i2 & 2048) != 0 ? quote.minOrderQuantity : d19, (i2 & 4096) != 0 ? quote.stockType : str23, (i2 & 8192) != 0 ? quote.currencyIndex : d20, (i2 & 16384) != 0 ? quote.multiplier : d21, (i2 & 32768) != 0 ? quote.securityType : str24, (i2 & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? quote.shortSecurityTypeText : str25, (i2 & 131072) != 0 ? quote.typeAction : str26, (i2 & 262144) != 0 ? quote.detail : stockDetail);
    }

    public Quote() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, null, null, null, null, null, null, -1, 524287, null);
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ColorUtils + 93;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
