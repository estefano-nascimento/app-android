package br.com.xpinc.soma.riskgenius;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import br.com.xpinc.soma.riskgenius.SomaRiskGeniusProgress;
import br.com.xpinc.soma.riskgenius.databinding.SomaCardRiskBinding;
import br.com.xpinc.soma.riskgenius.databinding.SomaCardRiskErrorBinding;
import br.com.xpinc.soma.riskgenius.databinding.SomaCardRiskSkeletonBinding;
import br.com.xpinc.soma.riskgenius.model.SomaRiskGeniusHeaderItemVO;
import br.com.xpinc.soma.riskgenius.model.SomaRiskGeniusHeaderVO;
import br.com.xpinc.soma.riskgenius.model.SomaRiskGeniusSubtitleIcon;
import br.com.xpinc.soma.riskgenius.model.SomaRiskGeniusVO;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.dynatrace.android.callback.Callback;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.samsung.android.sdk.samsungpay.v2.AppToAppConstants;
import com.xpinc.soma.progress.SomaProgressView;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.ViewExtentionKt;
import com.xpinc.soma.view.StateComponent;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeConstructor;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\bk\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0007\n\u0002\b\u0017\u0018\u0000 ù\u00012\u00020\u00012\u00020\u0002:\u0002ù\u0001B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u000eJ!\u0010\u0016\u001a\u00020\f2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0006\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\f2\b\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\f2\u0006\u0010#\u001a\u00020\u0007H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020&H\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020)H\u0002¢\u0006\u0004\b\u0011\u0010*J\u001d\u0010'\u001a\u00020\f2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020,0+H\u0002¢\u0006\u0004\b'\u0010-J\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u000f\u0010\u0012J\u000f\u0010\u0016\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u000eJ+\u0010\u0011\u001a\u00020\f2\b\u0010\u0004\u001a\u0004\u0018\u00010.2\b\u0010\u0006\u001a\u0004\u0018\u00010/2\u0006\u0010\b\u001a\u000200H\u0002¢\u0006\u0004\b\u0011\u00101J\u000f\u0010'\u001a\u00020\fH\u0002¢\u0006\u0004\b'\u0010\u000eJ\u000f\u0010\u0013\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0013\u0010\u000eJ\u000f\u00102\u001a\u00020\fH\u0002¢\u0006\u0004\b2\u0010\u000eJ\u000f\u00103\u001a\u00020\fH\u0002¢\u0006\u0004\b3\u0010\u000eR$\u00105\u001a\u0004\u0018\u0001048\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R$\u0010<\u001a\u0004\u0018\u00010;8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR$\u0010C\u001a\u0004\u0018\u00010B8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010I\u001a\u00020\u00158\u0017@\u0017X\u0097.¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR*\u0010Q\u001a\u00020O2\u0006\u0010P\u001a\u00020O8\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR.\u0010X\u001a\u0004\u0018\u00010W2\b\u0010P\u001a\u0004\u0018\u00010W8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R*\u0010^\u001a\u00020\u00072\u0006\u0010P\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010%R.\u0010c\u001a\u0004\u0018\u00010W2\b\u0010P\u001a\u0004\u0018\u00010W8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bc\u0010Y\u001a\u0004\bd\u0010[\"\u0004\be\u0010]R.\u0010f\u001a\u0004\u0018\u00010W2\b\u0010P\u001a\u0004\u0018\u00010W8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bf\u0010Y\u001a\u0004\bg\u0010[\"\u0004\bh\u0010]R*\u0010i\u001a\u00020\u00072\u0006\u0010P\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bi\u0010_\u001a\u0004\bj\u0010a\"\u0004\bk\u0010%R*\u0010l\u001a\u00020\u00072\u0006\u0010P\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bl\u0010_\u001a\u0004\bm\u0010a\"\u0004\bn\u0010%R*\u0010o\u001a\u0002002\u0006\u0010P\u001a\u0002008\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bo\u0010p\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR.\u0010u\u001a\u0004\u0018\u00010W2\b\u0010P\u001a\u0004\u0018\u00010W8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bu\u0010Y\u001a\u0004\bv\u0010[\"\u0004\bw\u0010]R.\u0010x\u001a\u0004\u0018\u00010W2\b\u0010P\u001a\u0004\u0018\u00010W8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bx\u0010Y\u001a\u0004\by\u0010[\"\u0004\bz\u0010]R.\u0010{\u001a\u0004\u0018\u00010W2\b\u0010P\u001a\u0004\u0018\u00010W8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b{\u0010Y\u001a\u0004\b|\u0010[\"\u0004\b}\u0010]R+\u0010~\u001a\u00020\u00072\u0006\u0010P\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0013\n\u0004\b~\u0010_\u001a\u0004\b\u007f\u0010a\"\u0005\b\u0080\u0001\u0010%R.\u0010\u0081\u0001\u001a\u00020\u00072\u0006\u0010P\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b\u0081\u0001\u0010_\u001a\u0005\b\u0082\u0001\u0010a\"\u0005\b\u0083\u0001\u0010%R.\u0010\u0084\u0001\u001a\u0002002\u0006\u0010P\u001a\u0002008\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b\u0084\u0001\u0010p\u001a\u0005\b\u0085\u0001\u0010r\"\u0005\b\u0086\u0001\u0010tR2\u0010\u0087\u0001\u001a\u0004\u0018\u00010W2\b\u0010P\u001a\u0004\u0018\u00010W8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b\u0087\u0001\u0010Y\u001a\u0005\b\u0088\u0001\u0010[\"\u0005\b\u0089\u0001\u0010]R2\u0010\u008a\u0001\u001a\u0004\u0018\u00010W2\b\u0010P\u001a\u0004\u0018\u00010W8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b\u008a\u0001\u0010Y\u001a\u0005\b\u008b\u0001\u0010[\"\u0005\b\u008c\u0001\u0010]R2\u0010\u008d\u0001\u001a\u0004\u0018\u00010W2\b\u0010P\u001a\u0004\u0018\u00010W8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b\u008d\u0001\u0010Y\u001a\u0005\b\u008e\u0001\u0010[\"\u0005\b\u008f\u0001\u0010]R.\u0010\u0090\u0001\u001a\u0002002\u0006\u0010P\u001a\u0002008\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b\u0090\u0001\u0010p\u001a\u0005\b\u0091\u0001\u0010r\"\u0005\b\u0092\u0001\u0010tR2\u0010\u0093\u0001\u001a\u0004\u0018\u00010W2\b\u0010P\u001a\u0004\u0018\u00010W8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b\u0093\u0001\u0010Y\u001a\u0005\b\u0094\u0001\u0010[\"\u0005\b\u0095\u0001\u0010]R2\u0010\u0096\u0001\u001a\u0004\u0018\u00010W2\b\u0010P\u001a\u0004\u0018\u00010W8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b\u0096\u0001\u0010Y\u001a\u0005\b\u0097\u0001\u0010[\"\u0005\b\u0098\u0001\u0010]R.\u0010\u0099\u0001\u001a\u00020\u00072\u0006\u0010P\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b\u0099\u0001\u0010_\u001a\u0005\b\u009a\u0001\u0010a\"\u0005\b\u009b\u0001\u0010%R2\u0010\u009c\u0001\u001a\u0004\u0018\u00010W2\b\u0010P\u001a\u0004\u0018\u00010W8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b\u009c\u0001\u0010Y\u001a\u0005\b\u009d\u0001\u0010[\"\u0005\b\u009e\u0001\u0010]R2\u0010\u009f\u0001\u001a\u0004\u0018\u00010W2\b\u0010P\u001a\u0004\u0018\u00010W8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b\u009f\u0001\u0010Y\u001a\u0005\b \u0001\u0010[\"\u0005\b¡\u0001\u0010]R.\u0010¢\u0001\u001a\u0002002\u0006\u0010P\u001a\u0002008\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b¢\u0001\u0010p\u001a\u0005\b£\u0001\u0010r\"\u0005\b¤\u0001\u0010tR2\u0010¥\u0001\u001a\u0004\u0018\u00010W2\b\u0010P\u001a\u0004\u0018\u00010W8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b¥\u0001\u0010Y\u001a\u0005\b¦\u0001\u0010[\"\u0005\b§\u0001\u0010]R.\u0010¨\u0001\u001a\u00020\u00072\u0006\u0010P\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b¨\u0001\u0010_\u001a\u0005\b©\u0001\u0010a\"\u0005\bª\u0001\u0010%R2\u0010«\u0001\u001a\u0004\u0018\u00010W2\b\u0010P\u001a\u0004\u0018\u00010W8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b«\u0001\u0010Y\u001a\u0005\b¬\u0001\u0010[\"\u0005\b\u00ad\u0001\u0010]R.\u0010®\u0001\u001a\u00020\u00072\u0006\u0010P\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b®\u0001\u0010_\u001a\u0005\b¯\u0001\u0010a\"\u0005\b°\u0001\u0010%R.\u0010±\u0001\u001a\u00020\u00072\u0006\u0010P\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b±\u0001\u0010_\u001a\u0005\b²\u0001\u0010a\"\u0005\b³\u0001\u0010%R.\u0010´\u0001\u001a\u00020\u00072\u0006\u0010P\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b´\u0001\u0010_\u001a\u0005\bµ\u0001\u0010a\"\u0005\b¶\u0001\u0010%R.\u0010·\u0001\u001a\u00020\u00072\u0006\u0010P\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b·\u0001\u0010_\u001a\u0005\b¸\u0001\u0010a\"\u0005\b¹\u0001\u0010%R.\u0010º\u0001\u001a\u00020\u00072\u0006\u0010P\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\bº\u0001\u0010_\u001a\u0005\b»\u0001\u0010a\"\u0005\b¼\u0001\u0010%R.\u0010½\u0001\u001a\u00020W2\u0006\u0010P\u001a\u00020W8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b½\u0001\u0010Y\u001a\u0005\b¾\u0001\u0010[\"\u0005\b¿\u0001\u0010]R.\u0010À\u0001\u001a\u00020W2\u0006\u0010P\u001a\u00020W8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\bÀ\u0001\u0010Y\u001a\u0005\bÁ\u0001\u0010[\"\u0005\bÂ\u0001\u0010]R2\u0010Ä\u0001\u001a\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010Ã\u00018\u0007@\u0007X\u0087\u000e¢\u0006\u0018\n\u0006\bÄ\u0001\u0010Å\u0001\u001a\u0006\bÆ\u0001\u0010Ç\u0001\"\u0006\bÈ\u0001\u0010É\u0001R(\u0010Ê\u0001\u001a\u00020\u00108\u0007@\u0007X\u0087\u000e¢\u0006\u0017\n\u0006\bÊ\u0001\u0010Ë\u0001\u001a\u0006\bÌ\u0001\u0010Í\u0001\"\u0005\bÎ\u0001\u0010\u0012R,\u0010Ð\u0001\u001a\u0005\u0018\u00010Ï\u00018\u0007@\u0007X\u0087\u000e¢\u0006\u0018\n\u0006\bÐ\u0001\u0010Ñ\u0001\u001a\u0006\bÒ\u0001\u0010Ó\u0001\"\u0006\bÔ\u0001\u0010Õ\u0001R.\u0010Ö\u0001\u001a\u00020\u00072\u0006\u0010P\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\bÖ\u0001\u0010_\u001a\u0005\b×\u0001\u0010a\"\u0005\bØ\u0001\u0010%R.\u0010Ù\u0001\u001a\u00020\u00072\u0006\u0010P\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\bÙ\u0001\u0010_\u001a\u0005\bÚ\u0001\u0010a\"\u0005\bÛ\u0001\u0010%R.\u0010Ü\u0001\u001a\u00020\u00072\u0006\u0010P\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\bÜ\u0001\u0010_\u001a\u0005\bÝ\u0001\u0010a\"\u0005\bÞ\u0001\u0010%R0\u0010ß\u0001\u001a\u00020\u00102\u0006\u0010P\u001a\u00020\u00108\u0007@GX\u0087\u000e¢\u0006\u0017\n\u0006\bß\u0001\u0010Ë\u0001\u001a\u0006\bà\u0001\u0010Í\u0001\"\u0005\bá\u0001\u0010\u0012R*\u0010ã\u0001\u001a\u00030â\u00018\u0007@\u0007X\u0087\u000e¢\u0006\u0018\n\u0006\bã\u0001\u0010ä\u0001\u001a\u0006\bå\u0001\u0010æ\u0001\"\u0006\bç\u0001\u0010è\u0001R3\u0010é\u0001\u001a\u00030â\u00012\u0007\u0010P\u001a\u00030â\u00018\u0007@GX\u0087\u000e¢\u0006\u0018\n\u0006\bé\u0001\u0010ä\u0001\u001a\u0006\bê\u0001\u0010æ\u0001\"\u0006\bë\u0001\u0010è\u0001R3\u0010ì\u0001\u001a\u00030â\u00012\u0007\u0010P\u001a\u00030â\u00018\u0007@GX\u0087\u000e¢\u0006\u0018\n\u0006\bì\u0001\u0010ä\u0001\u001a\u0006\bí\u0001\u0010æ\u0001\"\u0006\bî\u0001\u0010è\u0001R.\u0010ï\u0001\u001a\u00020\u00072\u0006\u0010P\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\bï\u0001\u0010_\u001a\u0005\bð\u0001\u0010a\"\u0005\bñ\u0001\u0010%R3\u0010ò\u0001\u001a\u00030â\u00012\u0007\u0010P\u001a\u00030â\u00018\u0007@GX\u0087\u000e¢\u0006\u0018\n\u0006\bò\u0001\u0010ä\u0001\u001a\u0006\bó\u0001\u0010æ\u0001\"\u0006\bô\u0001\u0010è\u0001R3\u0010õ\u0001\u001a\u00030â\u00012\u0007\u0010P\u001a\u00030â\u00018\u0007@GX\u0087\u000e¢\u0006\u0018\n\u0006\bõ\u0001\u0010ä\u0001\u001a\u0006\bö\u0001\u0010æ\u0001\"\u0006\b÷\u0001\u0010è\u0001R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b\u000f\u0010ø\u0001"}, d2 = {"Lbr/com/xpinc/soma/riskgenius/SomaCardRisk;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/xpinc/soma/view/StateComponent;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "WakelockPlusApiCompanion", "()V", "ColorUtils", "", "IsEnabledMessageCompanion", "(Z)V", "FlutterError", "ToggleMessageCompanion", "Landroid/view/View;", "ColorUtilsCompanion", "(Landroid/view/View;Z)V", "Lbr/com/xpinc/soma/riskgenius/SomaRiskGeniusProgress$OnRiskChangeListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnRiskChangeListener", "(Lbr/com/xpinc/soma/riskgenius/SomaRiskGeniusProgress$OnRiskChangeListener;)V", "Landroid/view/View$OnClickListener;", "setOnInfoClickListener", "(Landroid/view/View$OnClickListener;)V", "Lbr/com/xpinc/soma/riskgenius/model/SomaRiskGeniusVO;", "cardRisk", "setCardRisk", "(Lbr/com/xpinc/soma/riskgenius/model/SomaRiskGeniusVO;)V", TtmlNode.ATTR_TTS_COLOR, "setBackgroundColor", "(I)V", "Lbr/com/xpinc/soma/riskgenius/model/SomaRiskGeniusHeaderVO;", "IsEnabledMessage", "(Lbr/com/xpinc/soma/riskgenius/model/SomaRiskGeniusHeaderVO;)V", "Lbr/com/xpinc/soma/riskgenius/model/SomaRiskGeniusChartData;", "(Lbr/com/xpinc/soma/riskgenius/model/SomaRiskGeniusChartData;)V", "", "Lbr/com/xpinc/soma/riskgenius/model/SomaRiskGeniusSubtitle;", "(Ljava/util/List;)V", "Lcom/xpinc/soma/typography/SomaTextView;", "Landroid/widget/ImageView;", "", "(Lcom/xpinc/soma/typography/SomaTextView;Landroid/widget/ImageView;J)V", "WakelockPlusApi", "Messages_gKt", "Lbr/com/xpinc/soma/riskgenius/databinding/SomaCardRiskBinding;", "normalBinding", "Lbr/com/xpinc/soma/riskgenius/databinding/SomaCardRiskBinding;", "getNormalBinding", "()Lbr/com/xpinc/soma/riskgenius/databinding/SomaCardRiskBinding;", "setNormalBinding", "(Lbr/com/xpinc/soma/riskgenius/databinding/SomaCardRiskBinding;)V", "Lbr/com/xpinc/soma/riskgenius/databinding/SomaCardRiskSkeletonBinding;", "skeletonBinding", "Lbr/com/xpinc/soma/riskgenius/databinding/SomaCardRiskSkeletonBinding;", "getSkeletonBinding", "()Lbr/com/xpinc/soma/riskgenius/databinding/SomaCardRiskSkeletonBinding;", "setSkeletonBinding", "(Lbr/com/xpinc/soma/riskgenius/databinding/SomaCardRiskSkeletonBinding;)V", "Lbr/com/xpinc/soma/riskgenius/databinding/SomaCardRiskErrorBinding;", "errorBinding", "Lbr/com/xpinc/soma/riskgenius/databinding/SomaCardRiskErrorBinding;", "getErrorBinding", "()Lbr/com/xpinc/soma/riskgenius/databinding/SomaCardRiskErrorBinding;", "setErrorBinding", "(Lbr/com/xpinc/soma/riskgenius/databinding/SomaCardRiskErrorBinding;)V", "currentView", "Landroid/view/View;", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "Lcom/xpinc/soma/view/StateComponent$State;", "value", "currentState", "Lcom/xpinc/soma/view/StateComponent$State;", "getCurrentState", "()Lcom/xpinc/soma/view/StateComponent$State;", "setCurrentState", "(Lcom/xpinc/soma/view/StateComponent$State;)V", "", "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "titleGravity", "I", "getTitleGravity", "()I", "setTitleGravity", "beforeLabel", "getBeforeLabel", "setBeforeLabel", "beforeIconRef", "getBeforeIconRef", "setBeforeIconRef", "beforeIcon", "getBeforeIcon", "setBeforeIcon", "beforeIconColor", "getBeforeIconColor", "setBeforeIconColor", "beforeValue", "J", "getBeforeValue", "()J", "setBeforeValue", "(J)V", "beforeFormattedValue", "getBeforeFormattedValue", "setBeforeFormattedValue", "afterLabel", "getAfterLabel", "setAfterLabel", "afterIconRef", "getAfterIconRef", "setAfterIconRef", "afterIcon", "getAfterIcon", "setAfterIcon", "afterIconColor", "getAfterIconColor", "setAfterIconColor", "afterValue", "getAfterValue", "setAfterValue", "afterFormattedValue", "getAfterFormattedValue", "setAfterFormattedValue", "policyLimitLabel", "getPolicyLimitLabel", "setPolicyLimitLabel", "policyLimitTitle", "getPolicyLimitTitle", "setPolicyLimitTitle", "policyLimitValue", "getPolicyLimitValue", "setPolicyLimitValue", "policyLimitFormattedValue", "getPolicyLimitFormattedValue", "setPolicyLimitFormattedValue", "policyLimitIconRef", "getPolicyLimitIconRef", "setPolicyLimitIconRef", "policyLimitIcon", "getPolicyLimitIcon", "setPolicyLimitIcon", "profileLimitLabel", "getProfileLimitLabel", "setProfileLimitLabel", "profileLimitTitle", "getProfileLimitTitle", "setProfileLimitTitle", "profileLimitValue", "getProfileLimitValue", "setProfileLimitValue", "profileLimitIconRef", "getProfileLimitIconRef", "setProfileLimitIconRef", "profileLimitIcon", "getProfileLimitIcon", "setProfileLimitIcon", "profileLimitFormattedValue", "getProfileLimitFormattedValue", "setProfileLimitFormattedValue", "highRiskColor", "getHighRiskColor", "setHighRiskColor", "lowRiskColor", "getLowRiskColor", "setLowRiskColor", "riskIconColor", "getRiskIconColor", "setRiskIconColor", "riskMainTextColor", "getRiskMainTextColor", "setRiskMainTextColor", "riskSecondaryTextColor", "getRiskSecondaryTextColor", "setRiskSecondaryTextColor", "cardRiskErrorTitle", "getCardRiskErrorTitle", "setCardRiskErrorTitle", "cardRiskErrorMessage", "getCardRiskErrorMessage", "setCardRiskErrorMessage", "Lkotlin/Function0;", "onRetryClickListener", "Lkotlin/jvm/functions/Function0;", "getOnRetryClickListener", "()Lkotlin/jvm/functions/Function0;", "setOnRetryClickListener", "(Lkotlin/jvm/functions/Function0;)V", "shouldShowRetryAction", "Z", "getShouldShowRetryAction", "()Z", "setShouldShowRetryAction", "Landroid/graphics/drawable/Drawable;", "retryActionIcon", "Landroid/graphics/drawable/Drawable;", "getRetryActionIcon", "()Landroid/graphics/drawable/Drawable;", "setRetryActionIcon", "(Landroid/graphics/drawable/Drawable;)V", "retryActionIconColor", "getRetryActionIconColor", "setRetryActionIconColor", "cardRiskComparatorIcon", "getCardRiskComparatorIcon", "setCardRiskComparatorIcon", "cardRiskComparatorIconColor", "getCardRiskComparatorIconColor", "setCardRiskComparatorIconColor", "cardRiskComparatorIconVisible", "getCardRiskComparatorIconVisible", "setCardRiskComparatorIconVisible", "", "itemMarginSeparator", CoreConstants.Wrapper.Type.FLUTTER, "getItemMarginSeparator", "()F", "setItemMarginSeparator", "(F)V", "recommendationBarLineSpacing", "getRecommendationBarLineSpacing", "setRecommendationBarLineSpacing", "recommendationBarLineWidth", "getRecommendationBarLineWidth", "setRecommendationBarLineWidth", "recommendationBarLineColor", "getRecommendationBarLineColor", "setRecommendationBarLineColor", "recommendationBarCornerRadius", "getRecommendationBarCornerRadius", "setRecommendationBarCornerRadius", "recommendationBarHeight", "getRecommendationBarHeight", "setRecommendationBarHeight", "Lbr/com/xpinc/soma/riskgenius/model/SomaRiskGeniusVO;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaCardRisk extends ConstraintLayout implements StateComponent {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private SomaRiskGeniusVO ColorUtils;
    private String afterFormattedValue;
    private int afterIcon;
    private int afterIconColor;
    private String afterIconRef;
    private String afterLabel;
    private long afterValue;
    private String beforeFormattedValue;
    private int beforeIcon;
    private int beforeIconColor;
    private String beforeIconRef;
    private String beforeLabel;
    private long beforeValue;
    private int cardRiskComparatorIcon;
    private int cardRiskComparatorIconColor;
    private boolean cardRiskComparatorIconVisible;
    private String cardRiskErrorMessage;
    private String cardRiskErrorTitle;
    private StateComponent.State currentState;
    public View currentView;
    private SomaCardRiskErrorBinding errorBinding;
    private int highRiskColor;
    private float itemMarginSeparator;
    private int lowRiskColor;
    private SomaCardRiskBinding normalBinding;
    private Function0<Unit> onRetryClickListener;
    private String policyLimitFormattedValue;
    private int policyLimitIcon;
    private String policyLimitIconRef;
    private String policyLimitLabel;
    private String policyLimitTitle;
    private long policyLimitValue;
    private String profileLimitFormattedValue;
    private int profileLimitIcon;
    private String profileLimitIconRef;
    private String profileLimitLabel;
    private String profileLimitTitle;
    private long profileLimitValue;
    private float recommendationBarCornerRadius;
    private float recommendationBarHeight;
    private int recommendationBarLineColor;
    private float recommendationBarLineSpacing;
    private float recommendationBarLineWidth;
    private Drawable retryActionIcon;
    private int retryActionIconColor;
    private int riskIconColor;
    private int riskMainTextColor;
    private int riskSecondaryTextColor;
    private boolean shouldShowRetryAction;
    private SomaCardRiskSkeletonBinding skeletonBinding;
    private String title;
    private int titleGravity;

    public static /* synthetic */ Object ColorUtils(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~i5;
        int i9 = (~(i7 | i8)) | i3;
        int i10 = i5 | i7;
        int i11 = (~(i5 | i3)) | (~(i7 | (~i3) | i8)) | (~(i3 | i4));
        int i12 = i3 + i4 + i + (764943627 * i2) + (189947931 * i6);
        int i13 = i12 * i12;
        int i14 = ((i3 * (-973936384)) - 801505280) + ((-973936384) * i4) + (1838296578 * i9) + (1228335359 * i10) + ((-1228335359) * i11) + (2092695552 * i) + ((-1475084288) * i2) + ((-1479278592) * i6) + ((-626393088) * i13);
        int i15 = (i3 * 1860537600) + 224780607 + (i4 * 1860537600) + (i9 * 1034) + (i10 * AppToAppConstants.ERROR_AUTH_CODE_INVALID) + (i11 * 517) + (i * 1860538117) + (i2 * (-1861700041)) + (i6 * (-831392377)) + (i13 * 995229696);
        int i16 = i14 + (i15 * i15 * 1053163520);
        return i16 != 1 ? i16 != 2 ? i16 != 3 ? FlutterError(objArr) : IsEnabledMessage(objArr) : ColorUtilsCompanion(objArr) : ColorUtils(objArr);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaCardRisk(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = FlutterError + 89;
            int i5 = i4 % 128;
            IsEnabledMessageCompanion = i5;
            int i6 = i4 % 2;
            int i7 = i5 + 85;
            FlutterError = i7 % 128;
            if (i7 % 2 == 0) {
                int i8 = 4 % 4;
            } else {
                int i9 = 2 % 2;
            }
            attributeSet = null;
        }
        i = (i3 & 4) != 0 ? R.attr.IsEnabledMessage : i;
        if ((i3 & 8) != 0) {
            i2 = R.style.IsEnabledMessage;
            int i10 = 2 % 2;
        }
        this(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaCardRisk(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.currentState = StateComponent.State.IsEnabledMessageCompanion;
        this.titleGravity = 17;
        this.cardRiskErrorTitle = "";
        this.cardRiskErrorMessage = "";
        this.shouldShowRetryAction = true;
        this.cardRiskComparatorIconVisible = true;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.IMediaControllerCallbackStubProxy, i, i2);
        setHighRiskColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaSession_Parcel, ContextCompat.getColor(context, R.color.ColorUtils)));
        setLowRiskColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatCallback, ContextCompat.getColor(context, R.color.ColorUtilsCompanion)));
        setTitle(typedArrayObtainStyledAttributes.getString(R.styleable.MediaSessionCompatMediaSessionImplApi21ExtraSession));
        setBeforeLabel(typedArrayObtainStyledAttributes.getString(R.styleable.IMediaControllerCallback_Parcel));
        setBeforeValue(typedArrayObtainStyledAttributes.getInt(R.styleable.MediaControllerCompatCallbackMessageHandler, 0));
        setBeforeFormattedValue(typedArrayObtainStyledAttributes.getString(R.styleable.IMediaSessionStubProxy));
        setAfterLabel(typedArrayObtainStyledAttributes.getString(R.styleable.IMediaSession));
        setAfterValue(typedArrayObtainStyledAttributes.getInt(R.styleable.IMediaSessionStub, 0));
        setAfterFormattedValue(typedArrayObtainStyledAttributes.getString(R.styleable.IMediaControllerCallbackStub));
        setPolicyLimitLabel(typedArrayObtainStyledAttributes.getString(R.styleable.MediaControllerCompatMediaControllerImplApi21ExtraCallback));
        setPolicyLimitTitle(typedArrayObtainStyledAttributes.getString(R.styleable.MediaControllerCompatMediaControllerImplApi21ExtraBinderRequestResultReceiver));
        setPolicyLimitValue(typedArrayObtainStyledAttributes.getInt(R.styleable.MediaControllerCompatMediaControllerImplApi21, 0));
        setPolicyLimitFormattedValue(typedArrayObtainStyledAttributes.getString(R.styleable.MediaControllerCompatCallbackMediaControllerCallbackApi21));
        setPolicyLimitIcon(typedArrayObtainStyledAttributes.getResourceId(R.styleable.MediaControllerCompat, this.policyLimitIcon));
        setProfileLimitLabel(typedArrayObtainStyledAttributes.getString(R.styleable.MediaControllerCompatTransportControlsApi21));
        setProfileLimitTitle(typedArrayObtainStyledAttributes.getString(R.styleable.MediaControllerCompatMediaControllerImplApi29));
        setProfileLimitValue(typedArrayObtainStyledAttributes.getInt(R.styleable.MediaControllerCompatTransportControls, 0));
        setProfileLimitFormattedValue(typedArrayObtainStyledAttributes.getString(R.styleable.MediaControllerCompatMediaControllerImpl));
        setProfileLimitIcon(typedArrayObtainStyledAttributes.getResourceId(R.styleable.MediaControllerCompatCallbackStubCompat, this.profileLimitIcon));
        setRiskIconColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatTransportControlsBase, ContextCompat.getColor(context, R.color.FlutterError)));
        setRiskMainTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatTransportControlsApi29, ContextCompat.getColor(context, R.color.FlutterError)));
        setRiskSecondaryTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatMediaSessionImplApi191, ContextCompat.getColor(context, R.color.IsEnabledMessageCompanion)));
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.MediaSessionCompat);
        setCardRiskErrorTitle(string == null ? "" : string);
        String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.MediaControllerCompatTransportControlsApi23);
        setCardRiskErrorMessage(string2 != null ? string2 : "");
        this.shouldShowRetryAction = typedArrayObtainStyledAttributes.getBoolean(R.styleable.MediaSessionCompatMediaSessionImplApi181, true);
        Integer numValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getResourceId(R.styleable.MediaSessionCompatMediaSessionImplApi19, 0));
        if (numValueOf.intValue() == 0) {
            int i3 = FlutterError + 107;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            numValueOf = null;
        }
        if (numValueOf != null) {
            int i5 = IsEnabledMessageCompanion + 85;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            this.retryActionIcon = ContextCompat.getDrawable(context, numValueOf.intValue());
            int i7 = 2 % 2;
        }
        setRetryActionIconColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatMediaSessionImplApi21, ContextCompat.getColor(context, R.color.ColorUtilsCompanion)));
        setBeforeIcon(typedArrayObtainStyledAttributes.getResourceId(R.styleable.IMediaSessionDefault, 0));
        setAfterIcon(typedArrayObtainStyledAttributes.getResourceId(R.styleable.RatingCompatStyle, 0));
        setAfterIconColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaControllerCallback, 0));
        setCardRiskComparatorIcon(typedArrayObtainStyledAttributes.getResourceId(R.styleable.MediaControllerCompatMediaControllerImplBase, 0));
        setCardRiskComparatorIconColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatPlaybackInfo, 0));
        setCardRiskComparatorIconVisible(typedArrayObtainStyledAttributes.getBoolean(R.styleable.MediaControllerCompatTransportControlsApi24, this.cardRiskComparatorIconVisible));
        this.itemMarginSeparator = typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompatMediaSessionImplApi18, 0.0f);
        setRecommendationBarHeight(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompatCallback, 0.0f));
        setRecommendationBarLineWidth(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompat1, 0.0f));
        setRecommendationBarLineSpacing(typedArrayObtainStyledAttributes.getFloat(R.styleable.MediaSessionCompatMediaSessionImpl, 0.0f));
        setRecommendationBarCornerRadius(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompatCallbackMediaSessionCallbackApi21, 0.0f));
        setRecommendationBarLineColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatCallbackCallbackHandler, 0));
        typedArrayObtainStyledAttributes.recycle();
        WakelockPlusApiCompanion();
        int i8 = IsEnabledMessageCompanion + 57;
        FlutterError = i8 % 128;
        if (i8 % 2 == 0) {
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/soma/riskgenius/SomaCardRisk$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final View getCurrentView() {
        int i = 2 % 2;
        View view = this.currentView;
        if (view != null) {
            int i2 = FlutterError + 99;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 62 / 0;
            }
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i4 = FlutterError + 95;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    public final void setCurrentState(StateComponent.State state) {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(state, "");
            this.currentState = state;
            WakelockPlusApiCompanion();
        } else {
            Intrinsics.checkNotNullParameter(state, "");
            this.currentState = state;
            WakelockPlusApiCompanion();
            int i3 = 76 / 0;
        }
    }

    public final void setTitle(String str) {
        SomaTextView somaTextView;
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.title = str;
            throw null;
        }
        this.title = str;
        SomaCardRiskBinding somaCardRiskBinding = this.normalBinding;
        if (somaCardRiskBinding == null || (somaTextView = somaCardRiskBinding.ICustomTabsCallbackDefault) == null) {
            return;
        }
        somaTextView.setText(str);
        int i3 = IsEnabledMessageCompanion + 103;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void setTitleGravity(int i) {
        SomaTextView somaTextView;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 85;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        this.titleGravity = i;
        SomaCardRiskBinding somaCardRiskBinding = this.normalBinding;
        if (somaCardRiskBinding == null || (somaTextView = somaCardRiskBinding.ICustomTabsCallbackDefault) == null) {
            return;
        }
        int i5 = FlutterError + 25;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        somaTextView.setGravity(i);
        if (i6 != 0) {
            int i7 = 70 / 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002b A[PHI: r1
      0x002b: PHI (r1v6 com.xpinc.soma.typography.SomaTextView) = (r1v5 com.xpinc.soma.typography.SomaTextView), (r1v7 com.xpinc.soma.typography.SomaTextView) binds: [B:12:0x0029, B:9:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setBeforeLabel(java.lang.String r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.soma.riskgenius.SomaCardRisk.IsEnabledMessageCompanion
            int r2 = r1 + 79
            int r3 = r2 % 128
            br.com.xpinc.soma.riskgenius.SomaCardRisk.FlutterError = r3
            int r2 = r2 % r0
            r3 = 0
            if (r2 == 0) goto L46
            r5.beforeLabel = r6
            br.com.xpinc.soma.riskgenius.databinding.SomaCardRiskBinding r2 = r5.normalBinding
            if (r2 == 0) goto L39
            int r1 = r1 + 63
            int r4 = r1 % 128
            br.com.xpinc.soma.riskgenius.SomaCardRisk.FlutterError = r4
            int r1 = r1 % r0
            if (r1 != 0) goto L27
            com.xpinc.soma.typography.SomaTextView r1 = r2.IsEnabledMessageCompanion
            r2 = 56
            int r2 = r2 / 0
            if (r1 == 0) goto L39
            goto L2b
        L27:
            com.xpinc.soma.typography.SomaTextView r1 = r2.IsEnabledMessageCompanion
            if (r1 == 0) goto L39
        L2b:
            int r2 = br.com.xpinc.soma.riskgenius.SomaCardRisk.FlutterError
            int r2 = r2 + 73
            int r4 = r2 % 128
            br.com.xpinc.soma.riskgenius.SomaCardRisk.IsEnabledMessageCompanion = r4
            int r2 = r2 % r0
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            r1.setText(r6)
        L39:
            int r6 = br.com.xpinc.soma.riskgenius.SomaCardRisk.IsEnabledMessageCompanion
            int r6 = r6 + 47
            int r1 = r6 % 128
            br.com.xpinc.soma.riskgenius.SomaCardRisk.FlutterError = r1
            int r6 = r6 % r0
            if (r6 == 0) goto L45
            return
        L45:
            throw r3
        L46:
            r5.beforeLabel = r6
            r3.hashCode()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.soma.riskgenius.SomaCardRisk.setBeforeLabel(java.lang.String):void");
    }

    public final void setBeforeIconRef(String str) {
        int iIntValue;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.beforeIconRef = str;
        SomaRiskGeniusSubtitleIcon.Companion companion = br.com.xpinc.soma.riskgenius.model.SomaRiskGeniusSubtitleIcon.INSTANCE;
        Integer numIsEnabledMessageCompanion = SomaRiskGeniusSubtitleIcon.Companion.IsEnabledMessageCompanion(str);
        if (numIsEnabledMessageCompanion != null) {
            int i4 = IsEnabledMessageCompanion + 7;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            iIntValue = numIsEnabledMessageCompanion.intValue();
        } else {
            int i6 = FlutterError + 27;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            iIntValue = 0;
        }
        setBeforeIcon(iIntValue);
        int i8 = FlutterError + 57;
        IsEnabledMessageCompanion = i8 % 128;
        int i9 = i8 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setBeforeIcon(int r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            r5.beforeIcon = r6
            br.com.xpinc.soma.riskgenius.databinding.SomaCardRiskBinding r1 = r5.normalBinding
            r2 = 0
            if (r1 == 0) goto L16
            int r3 = br.com.xpinc.soma.riskgenius.SomaCardRisk.FlutterError
            int r3 = r3 + 81
            int r4 = r3 % 128
            br.com.xpinc.soma.riskgenius.SomaCardRisk.IsEnabledMessageCompanion = r4
            int r3 = r3 % r0
            android.widget.ImageView r1 = r1.IsEnabledMessage
            goto L17
        L16:
            r1 = r2
        L17:
            if (r6 == 0) goto L38
            int r3 = br.com.xpinc.soma.riskgenius.SomaCardRisk.FlutterError
            int r3 = r3 + 119
            int r4 = r3 % 128
            br.com.xpinc.soma.riskgenius.SomaCardRisk.IsEnabledMessageCompanion = r4
            int r3 = r3 % r0
            if (r3 == 0) goto L2b
            r3 = 46
            int r3 = r3 / 0
            if (r1 == 0) goto L30
            goto L2d
        L2b:
            if (r1 == 0) goto L30
        L2d:
            r1.setImageResource(r6)
        L30:
            if (r1 == 0) goto L4e
            android.view.View r1 = (android.view.View) r1
            com.xpinc.soma.utils.ViewExtentionKt.FlutterError(r1)
            return
        L38:
            if (r1 == 0) goto L4e
            int r6 = br.com.xpinc.soma.riskgenius.SomaCardRisk.IsEnabledMessageCompanion
            int r6 = r6 + 101
            int r3 = r6 % 128
            br.com.xpinc.soma.riskgenius.SomaCardRisk.FlutterError = r3
            int r6 = r6 % r0
            android.view.View r1 = (android.view.View) r1
            com.xpinc.soma.utils.ViewExtentionKt.IsEnabledMessageCompanion(r1)
            if (r6 != 0) goto L4e
            r6 = 16
            int r6 = r6 / 0
        L4e:
            int r6 = br.com.xpinc.soma.riskgenius.SomaCardRisk.FlutterError
            int r6 = r6 + 31
            int r1 = r6 % 128
            br.com.xpinc.soma.riskgenius.SomaCardRisk.IsEnabledMessageCompanion = r1
            int r6 = r6 % r0
            if (r6 != 0) goto L5a
            return
        L5a:
            r2.hashCode()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.soma.riskgenius.SomaCardRisk.setBeforeIcon(int):void");
    }

    public final void setBeforeIconColor(int i) {
        SomaCardRiskBinding somaCardRiskBinding;
        int i2 = 2 % 2;
        int i3 = FlutterError + 99;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        if (i3 % 2 != 0) {
            this.beforeIconColor = i;
            throw null;
        }
        this.beforeIconColor = i;
        if (i == 0 || (somaCardRiskBinding = this.normalBinding) == null) {
            return;
        }
        int i5 = i4 + 37;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            ImageView imageView = somaCardRiskBinding.IsEnabledMessage;
            throw null;
        }
        ImageView imageView2 = somaCardRiskBinding.IsEnabledMessage;
        if (imageView2 != null) {
            imageView2.setColorFilter(i, PorterDuff.Mode.SRC_IN);
            int i6 = FlutterError + 119;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
    }

    public final void setBeforeValue(long j) {
        int i = 2 % 2;
        this.beforeValue = j;
        SomaCardRiskBinding somaCardRiskBinding = this.normalBinding;
        if (somaCardRiskBinding != null) {
            int i2 = IsEnabledMessageCompanion + 97;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            SomaRiskGeniusProgress somaRiskGeniusProgress = somaCardRiskBinding.ICustomTabsCallbackStubProxy;
            if (i3 == 0) {
                int i4 = 36 / 0;
                if (somaRiskGeniusProgress == null) {
                    return;
                }
            } else if (somaRiskGeniusProgress == null) {
                return;
            }
            int i5 = FlutterError + 67;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            somaRiskGeniusProgress.setBeforeRiskValue(j);
            if (i6 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final void setBeforeFormattedValue(String str) {
        SomaTextView somaTextView;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            this.beforeFormattedValue = str;
            throw null;
        }
        this.beforeFormattedValue = str;
        SomaCardRiskBinding somaCardRiskBinding = this.normalBinding;
        if (somaCardRiskBinding == null || (somaTextView = somaCardRiskBinding.WakelockPlusApiCompanion) == null) {
            return;
        }
        int i3 = IsEnabledMessageCompanion + 55;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        somaTextView.setText(str);
    }

    public final void setAfterLabel(String str) {
        SomaCardRiskBinding somaCardRiskBinding;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            this.afterLabel = str;
            somaCardRiskBinding = this.normalBinding;
            int i3 = 35 / 0;
            if (somaCardRiskBinding == null) {
                return;
            }
        } else {
            this.afterLabel = str;
            somaCardRiskBinding = this.normalBinding;
            if (somaCardRiskBinding == null) {
                return;
            }
        }
        SomaTextView somaTextView = somaCardRiskBinding.ColorUtilsCompanion;
        if (somaTextView != null) {
            int i4 = IsEnabledMessageCompanion + 23;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            somaTextView.setText(str);
        }
    }

    public final void setAfterIconRef(String str) {
        int iIntValue;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.afterIconRef = str;
        SomaRiskGeniusSubtitleIcon.Companion companion = br.com.xpinc.soma.riskgenius.model.SomaRiskGeniusSubtitleIcon.INSTANCE;
        Integer numIsEnabledMessageCompanion = SomaRiskGeniusSubtitleIcon.Companion.IsEnabledMessageCompanion(str);
        if (numIsEnabledMessageCompanion != null) {
            iIntValue = numIsEnabledMessageCompanion.intValue();
            int i4 = FlutterError + 55;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        } else {
            iIntValue = 0;
        }
        setAfterIcon(iIntValue);
    }

    public final void setAfterIcon(int i) {
        int i2 = 2 % 2;
        this.afterIcon = i;
        SomaCardRiskBinding somaCardRiskBinding = this.normalBinding;
        ImageView imageView = somaCardRiskBinding != null ? somaCardRiskBinding.ColorUtils : null;
        if (i == 0) {
            if (imageView != null) {
                int i3 = IsEnabledMessageCompanion + 53;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                ViewExtentionKt.IsEnabledMessageCompanion(imageView);
                return;
            }
            return;
        }
        int i5 = FlutterError + 81;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        if (imageView != null) {
            imageView.setImageResource(i);
        }
        if (imageView != null) {
            int i7 = FlutterError + 97;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            ViewExtentionKt.FlutterError(imageView);
        }
        setAfterIconColor(this.afterIconColor);
    }

    public final void setAfterIconColor(int i) {
        SomaCardRiskBinding somaCardRiskBinding;
        int i2 = 2 % 2;
        this.afterIconColor = i;
        if (i != 0 && (somaCardRiskBinding = this.normalBinding) != null) {
            int i3 = IsEnabledMessageCompanion + 89;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            ImageView imageView = somaCardRiskBinding.ColorUtils;
            if (imageView != null) {
                imageView.setColorFilter(i, PorterDuff.Mode.SRC_IN);
            }
        }
        int i5 = IsEnabledMessageCompanion + 47;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setAfterValue(long j) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 47;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        this.afterValue = j;
        SomaCardRiskBinding somaCardRiskBinding = this.normalBinding;
        if (somaCardRiskBinding != null) {
            int i5 = i2 + 23;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            SomaRiskGeniusProgress somaRiskGeniusProgress = somaCardRiskBinding.ICustomTabsCallbackStubProxy;
            if (somaRiskGeniusProgress != null) {
                somaRiskGeniusProgress.setAfterRiskValue(j);
            }
        }
        int i7 = FlutterError + 5;
        IsEnabledMessageCompanion = i7 % 128;
        if (i7 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setAfterFormattedValue(String str) {
        int i = 2 % 2;
        this.afterFormattedValue = str;
        SomaCardRiskBinding somaCardRiskBinding = this.normalBinding;
        if (somaCardRiskBinding != null) {
            int i2 = FlutterError + 45;
            IsEnabledMessageCompanion = i2 % 128;
            Object obj = null;
            if (i2 % 2 != 0) {
                SomaTextView somaTextView = somaCardRiskBinding.FlutterError;
                obj.hashCode();
                throw null;
            }
            SomaTextView somaTextView2 = somaCardRiskBinding.FlutterError;
            if (somaTextView2 != null) {
                int i3 = FlutterError + 93;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                somaTextView2.setText(str);
                if (i4 == 0) {
                    return;
                }
                obj.hashCode();
                throw null;
            }
        }
    }

    public final void setPolicyLimitLabel(String str) {
        int i = 2 % 2;
        this.policyLimitLabel = str;
        SomaCardRiskBinding somaCardRiskBinding = this.normalBinding;
        if (somaCardRiskBinding != null) {
            int i2 = IsEnabledMessageCompanion + 7;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            SomaTextView somaTextView = somaCardRiskBinding.WakelockPlusApiCompanionExternalSyntheticLambda1;
            if (somaTextView != null) {
                somaTextView.setText(str);
                int i4 = FlutterError + 5;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 2 % 4;
                }
            }
        }
    }

    public final void setPolicyLimitTitle(String str) {
        int i = 2 % 2;
        this.policyLimitTitle = str;
        SomaCardRiskBinding somaCardRiskBinding = this.normalBinding;
        if (somaCardRiskBinding != null) {
            int i2 = FlutterError + 5;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            SomaTextView somaTextView = somaCardRiskBinding.WakelockPlusApiCompanioncodec2;
            if (somaTextView != null) {
                somaTextView.setText(str);
                int i4 = FlutterError + 41;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
        }
    }

    public final void setPolicyLimitValue(long j) {
        SomaTextView somaTextView;
        SomaRiskGeniusProgress somaRiskGeniusProgress;
        int i = 2 % 2;
        this.policyLimitValue = j;
        SomaCardRiskBinding somaCardRiskBinding = this.normalBinding;
        if (somaCardRiskBinding != null) {
            int i2 = IsEnabledMessageCompanion + 111;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            somaTextView = somaCardRiskBinding.WakelockPlusApiCompanioncodec2;
        } else {
            somaTextView = null;
        }
        SomaCardRiskBinding somaCardRiskBinding2 = this.normalBinding;
        IsEnabledMessageCompanion(somaTextView, somaCardRiskBinding2 != null ? somaCardRiskBinding2.WakelockPlusApiCompanionExternalSyntheticLambda0 : null, j);
        SomaCardRiskBinding somaCardRiskBinding3 = this.normalBinding;
        if (somaCardRiskBinding3 == null || (somaRiskGeniusProgress = somaCardRiskBinding3.ICustomTabsCallbackStubProxy) == null) {
            return;
        }
        int i4 = IsEnabledMessageCompanion + 55;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        somaRiskGeniusProgress.setPolicyRiskValue(j);
        if (i5 == 0) {
            int i6 = 93 / 0;
        }
    }

    public final void setPolicyLimitFormattedValue(String str) {
        int i = 2 % 2;
        this.policyLimitFormattedValue = str;
        SomaCardRiskBinding somaCardRiskBinding = this.normalBinding;
        if (somaCardRiskBinding != null) {
            int i2 = FlutterError + 65;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            SomaTextView somaTextView = somaCardRiskBinding.WakelockPlusApiCodec;
            if (somaTextView != null) {
                somaTextView.setText(str);
            }
        }
        int i4 = FlutterError + 23;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public final void setPolicyLimitIconRef(String str) {
        int iIntValue;
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.policyLimitIconRef = str;
        SomaRiskGeniusSubtitleIcon.Companion companion = br.com.xpinc.soma.riskgenius.model.SomaRiskGeniusSubtitleIcon.INSTANCE;
        Integer numIsEnabledMessageCompanion = SomaRiskGeniusSubtitleIcon.Companion.IsEnabledMessageCompanion(str);
        if (numIsEnabledMessageCompanion != null) {
            int i4 = IsEnabledMessageCompanion + 59;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            iIntValue = numIsEnabledMessageCompanion.intValue();
        } else {
            iIntValue = 0;
        }
        setPolicyLimitIcon(iIntValue);
    }

    public final void setPolicyLimitIcon(int i) {
        SomaCardRiskBinding somaCardRiskBinding;
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 119;
        IsEnabledMessageCompanion = i4 % 128;
        Object obj = null;
        if (i4 % 2 != 0) {
            this.policyLimitIcon = i;
            obj.hashCode();
            throw null;
        }
        this.policyLimitIcon = i;
        if (i == 0 || (somaCardRiskBinding = this.normalBinding) == null) {
            return;
        }
        int i5 = i3 + 73;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            ImageView imageView = somaCardRiskBinding.WakelockPlusApiCompanionExternalSyntheticLambda0;
            obj.hashCode();
            throw null;
        }
        ImageView imageView2 = somaCardRiskBinding.WakelockPlusApiCompanionExternalSyntheticLambda0;
        if (imageView2 != null) {
            imageView2.setImageResource(i);
        }
    }

    public final void setProfileLimitLabel(String str) {
        SomaTextView somaTextView;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.profileLimitLabel = str;
        SomaCardRiskBinding somaCardRiskBinding = this.normalBinding;
        if (somaCardRiskBinding == null || (somaTextView = somaCardRiskBinding.ICustomTabsCallback) == null) {
            return;
        }
        somaTextView.setText(str);
        int i4 = IsEnabledMessageCompanion + 95;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setProfileLimitTitle(String str) {
        SomaTextView somaTextView;
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.profileLimitTitle = str;
            throw null;
        }
        this.profileLimitTitle = str;
        SomaCardRiskBinding somaCardRiskBinding = this.normalBinding;
        if (somaCardRiskBinding == null || (somaTextView = somaCardRiskBinding._BOUNDARY) == null) {
            return;
        }
        somaTextView.setText(str);
        int i3 = IsEnabledMessageCompanion + 21;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void setProfileLimitValue(long j) {
        SomaTextView somaTextView;
        SomaRiskGeniusProgress somaRiskGeniusProgress;
        int i = 2 % 2;
        this.profileLimitValue = j;
        SomaCardRiskBinding somaCardRiskBinding = this.normalBinding;
        ImageView imageView = null;
        if (somaCardRiskBinding != null) {
            int i2 = FlutterError + 79;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                SomaTextView somaTextView2 = somaCardRiskBinding._BOUNDARY;
                throw null;
            }
            somaTextView = somaCardRiskBinding._BOUNDARY;
        } else {
            somaTextView = null;
        }
        SomaCardRiskBinding somaCardRiskBinding2 = this.normalBinding;
        if (somaCardRiskBinding2 != null) {
            int i3 = FlutterError + 51;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            imageView = somaCardRiskBinding2.ArtificialStackFrames;
        }
        IsEnabledMessageCompanion(somaTextView, imageView, j);
        SomaCardRiskBinding somaCardRiskBinding3 = this.normalBinding;
        if (somaCardRiskBinding3 != null && (somaRiskGeniusProgress = somaCardRiskBinding3.ICustomTabsCallbackStubProxy) != null) {
            somaRiskGeniusProgress.setProfileRiskValue(j);
        }
        int i5 = FlutterError + 69;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setProfileLimitIconRef(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            this.profileLimitIconRef = str;
            SomaRiskGeniusSubtitleIcon.Companion companion = br.com.xpinc.soma.riskgenius.model.SomaRiskGeniusSubtitleIcon.INSTANCE;
            SomaRiskGeniusSubtitleIcon.Companion.IsEnabledMessageCompanion(str);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.profileLimitIconRef = str;
        SomaRiskGeniusSubtitleIcon.Companion companion2 = br.com.xpinc.soma.riskgenius.model.SomaRiskGeniusSubtitleIcon.INSTANCE;
        Integer numIsEnabledMessageCompanion = SomaRiskGeniusSubtitleIcon.Companion.IsEnabledMessageCompanion(str);
        setProfileLimitIcon(numIsEnabledMessageCompanion != null ? numIsEnabledMessageCompanion.intValue() : 0);
        int i3 = FlutterError + 15;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void setProfileLimitIcon(int i) {
        SomaCardRiskBinding somaCardRiskBinding;
        ImageView imageView;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 19;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        this.profileLimitIcon = i;
        if (i != 0 && (somaCardRiskBinding = this.normalBinding) != null && (imageView = somaCardRiskBinding.ArtificialStackFrames) != null) {
            imageView.setImageResource(i);
        }
        int i5 = FlutterError + 67;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 17 / 0;
        }
    }

    public final void setProfileLimitFormattedValue(String str) {
        int i = 2 % 2;
        this.profileLimitFormattedValue = str;
        SomaCardRiskBinding somaCardRiskBinding = this.normalBinding;
        if (somaCardRiskBinding != null) {
            int i2 = IsEnabledMessageCompanion + 7;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            SomaTextView somaTextView = somaCardRiskBinding._CREATION;
            if (somaTextView != null) {
                int i4 = FlutterError + 105;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                somaTextView.setText(str);
                if (i5 != 0) {
                    throw null;
                }
            }
        }
    }

    public final void setHighRiskColor(int i) {
        SomaCardRiskBinding somaCardRiskBinding;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 95;
        int i4 = i3 % 128;
        FlutterError = i4;
        if (i3 % 2 == 0) {
            this.highRiskColor = i;
            throw null;
        }
        this.highRiskColor = i;
        if (i == 0 || (somaCardRiskBinding = this.normalBinding) == null) {
            return;
        }
        int i5 = i4 + 77;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        SomaRiskGeniusProgress somaRiskGeniusProgress = somaCardRiskBinding.ICustomTabsCallbackStubProxy;
        if (somaRiskGeniusProgress != null) {
            somaRiskGeniusProgress.setHighRiskColor(i);
        }
    }

    public final void setLowRiskColor(int i) {
        SomaCardRiskBinding somaCardRiskBinding;
        int i2 = 2 % 2;
        this.lowRiskColor = i;
        if (i == 0 || (somaCardRiskBinding = this.normalBinding) == null) {
            return;
        }
        int i3 = FlutterError + 79;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            SomaRiskGeniusProgress somaRiskGeniusProgress = somaCardRiskBinding.ICustomTabsCallbackStubProxy;
            throw null;
        }
        SomaRiskGeniusProgress somaRiskGeniusProgress2 = somaCardRiskBinding.ICustomTabsCallbackStubProxy;
        if (somaRiskGeniusProgress2 != null) {
            somaRiskGeniusProgress2.setLowRiskColor(i);
            int i4 = IsEnabledMessageCompanion + 101;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    public final void setRiskIconColor(int i) {
        ImageView imageView;
        int i2 = 2 % 2;
        this.riskIconColor = i;
        if (i != 0) {
            int i3 = FlutterError + 63;
            IsEnabledMessageCompanion = i3 % 128;
            Object obj = null;
            if (i3 % 2 != 0) {
                throw null;
            }
            SomaCardRiskBinding somaCardRiskBinding = this.normalBinding;
            if (somaCardRiskBinding != null && (imageView = somaCardRiskBinding.ArtificialStackFrames) != null) {
                imageView.setColorFilter(i, PorterDuff.Mode.SRC_IN);
            }
            SomaCardRiskBinding somaCardRiskBinding2 = this.normalBinding;
            if (somaCardRiskBinding2 != null) {
                int i4 = IsEnabledMessageCompanion + 19;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    ImageView imageView2 = somaCardRiskBinding2.WakelockPlusApiCompanionExternalSyntheticLambda0;
                    obj.hashCode();
                    throw null;
                }
                ImageView imageView3 = somaCardRiskBinding2.WakelockPlusApiCompanionExternalSyntheticLambda0;
                if (imageView3 != null) {
                    int i5 = IsEnabledMessageCompanion + 119;
                    FlutterError = i5 % 128;
                    int i6 = i5 % 2;
                    imageView3.setColorFilter(i, PorterDuff.Mode.SRC_IN);
                }
            }
        }
    }

    public final void setRiskMainTextColor(int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 81;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.riskMainTextColor = i;
        if (i != 0) {
            ColorUtils(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), new Object[]{this}, 2013851039, -2013851037, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils());
        }
        int i5 = FlutterError + 17;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final void setRiskSecondaryTextColor(int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 21;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            this.riskSecondaryTextColor = i;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.riskSecondaryTextColor = i;
        if (i != 0) {
            FlutterError();
        }
        int i4 = FlutterError + 29;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setCardRiskErrorTitle(String str) {
        SomaTextView somaTextView;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.cardRiskErrorTitle = str;
        SomaCardRiskErrorBinding somaCardRiskErrorBinding = this.errorBinding;
        if (somaCardRiskErrorBinding == null || (somaTextView = somaCardRiskErrorBinding.ColorUtils) == null) {
            return;
        }
        int i4 = FlutterError + 43;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        somaTextView.setText(str);
        if (i5 != 0) {
            int i6 = 60 / 0;
        }
    }

    public final void setCardRiskErrorMessage(String str) {
        SomaTextView somaTextView;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.cardRiskErrorMessage = str;
        SomaCardRiskErrorBinding somaCardRiskErrorBinding = this.errorBinding;
        if (somaCardRiskErrorBinding != null && (somaTextView = somaCardRiskErrorBinding.IsEnabledMessageCompanion) != null) {
            int i4 = FlutterError + 111;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            somaTextView.setText(str);
        }
        int i6 = FlutterError + 37;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setRetryActionIconColor(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 75;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        this.retryActionIconColor = i;
        Drawable drawable = this.retryActionIcon;
        if (drawable != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            int i5 = FlutterError + 1;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        int i7 = FlutterError + 119;
        IsEnabledMessageCompanion = i7 % 128;
        if (i7 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setCardRiskComparatorIcon(int i) {
        SomaCardRiskBinding somaCardRiskBinding;
        ImageView imageView;
        int i2 = 2 % 2;
        this.cardRiskComparatorIcon = i;
        if (i != 0 && (somaCardRiskBinding = this.normalBinding) != null && (imageView = somaCardRiskBinding.WakelockPlusApi) != null) {
            int i3 = IsEnabledMessageCompanion + 77;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            imageView.setImageResource(i);
            if (i4 == 0) {
                throw null;
            }
        }
        int i5 = FlutterError + 19;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 3 / 0;
        }
    }

    public final void setCardRiskComparatorIconColor(int i) {
        SomaCardRiskBinding somaCardRiskBinding;
        ImageView imageView;
        int i2 = 2 % 2;
        int i3 = FlutterError + 17;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            this.cardRiskComparatorIconColor = i;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.cardRiskComparatorIconColor = i;
        if (i == 0 || (somaCardRiskBinding = this.normalBinding) == null || (imageView = somaCardRiskBinding.WakelockPlusApi) == null) {
            return;
        }
        int i4 = FlutterError + 59;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            imageView.setColorFilter(i, PorterDuff.Mode.SRC_IN);
        } else {
            imageView.setColorFilter(i, PorterDuff.Mode.SRC_IN);
            int i5 = 69 / 0;
        }
    }

    public final void setCardRiskComparatorIconVisible(boolean z) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            this.cardRiskComparatorIconVisible = z;
            throw null;
        }
        this.cardRiskComparatorIconVisible = z;
        SomaCardRiskBinding somaCardRiskBinding = this.normalBinding;
        ImageView imageView = somaCardRiskBinding != null ? somaCardRiskBinding.WakelockPlusApi : null;
        if (!z) {
            if (imageView != null) {
                ViewExtentionKt.IsEnabledMessageCompanion(imageView);
                return;
            }
            return;
        }
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 67;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        if (imageView != null) {
            int i6 = i3 + 95;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            ViewExtentionKt.FlutterError(imageView);
        }
    }

    public final void setRecommendationBarLineSpacing(float f) {
        SomaRiskGeniusProgress somaRiskGeniusProgress;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.recommendationBarLineSpacing = f;
        SomaCardRiskBinding somaCardRiskBinding = this.normalBinding;
        if (somaCardRiskBinding != null && (somaRiskGeniusProgress = somaCardRiskBinding.ICustomTabsCallbackStubProxy) != null) {
            somaRiskGeniusProgress.setRecommendationBarLineSpacing(f);
        }
        int i4 = FlutterError + 73;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setRecommendationBarLineWidth(float f) {
        SomaRiskGeniusProgress somaRiskGeniusProgress;
        int i = 2 % 2;
        this.recommendationBarLineWidth = f;
        SomaCardRiskBinding somaCardRiskBinding = this.normalBinding;
        Object obj = null;
        if (somaCardRiskBinding != null && (somaRiskGeniusProgress = somaCardRiskBinding.ICustomTabsCallbackStubProxy) != null) {
            int i2 = FlutterError + 31;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            somaRiskGeniusProgress.setRecommendationBarLineWidth(f);
            if (i3 != 0) {
                obj.hashCode();
                throw null;
            }
        }
        int i4 = FlutterError + 81;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public final void setRecommendationBarLineColor(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 77;
        int i4 = i3 % 128;
        FlutterError = i4;
        if (i3 % 2 == 0) {
            this.recommendationBarLineColor = i;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.recommendationBarLineColor = i;
        SomaCardRiskBinding somaCardRiskBinding = this.normalBinding;
        if (somaCardRiskBinding != null) {
            int i5 = i4 + 111;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            SomaRiskGeniusProgress somaRiskGeniusProgress = somaCardRiskBinding.ICustomTabsCallbackStubProxy;
            if (somaRiskGeniusProgress != null) {
                somaRiskGeniusProgress.setRecommendationBarLineColor(i);
            }
        }
    }

    public final void setRecommendationBarCornerRadius(float f) {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        this.recommendationBarCornerRadius = f;
        SomaCardRiskBinding somaCardRiskBinding = this.normalBinding;
        if (somaCardRiskBinding != null) {
            int i5 = i3 + 35;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            SomaRiskGeniusProgress somaRiskGeniusProgress = somaCardRiskBinding.ICustomTabsCallbackStubProxy;
            if (i6 == 0) {
                int i7 = 54 / 0;
                if (somaRiskGeniusProgress == null) {
                    return;
                }
            } else if (somaRiskGeniusProgress == null) {
                return;
            }
            somaRiskGeniusProgress.setRecommendationBarCornerRadius(f);
        }
    }

    public final void setRecommendationBarHeight(float f) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 109;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            this.recommendationBarHeight = f;
            throw null;
        }
        this.recommendationBarHeight = f;
        SomaCardRiskBinding somaCardRiskBinding = this.normalBinding;
        if (somaCardRiskBinding != null) {
            int i4 = i2 + 61;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                SomaRiskGeniusProgress somaRiskGeniusProgress = somaCardRiskBinding.ICustomTabsCallbackStubProxy;
                obj.hashCode();
                throw null;
            }
            SomaRiskGeniusProgress somaRiskGeniusProgress2 = somaCardRiskBinding.ICustomTabsCallbackStubProxy;
            if (somaRiskGeniusProgress2 != null) {
                somaRiskGeniusProgress2.setRecommendationBarHeight(f);
                int i5 = IsEnabledMessageCompanion + 33;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 5 / 5;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003f A[PHI: r1
      0x003f: PHI (r1v7 int) = (r1v6 int), (r1v25 int) binds: [B:8:0x003d, B:5:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void WakelockPlusApiCompanion() {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.soma.riskgenius.SomaCardRisk.FlutterError
            int r1 = r1 + 37
            int r2 = r1 % 128
            br.com.xpinc.soma.riskgenius.SomaCardRisk.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L27
            r3.normalBinding = r2
            r3.skeletonBinding = r2
            r3.errorBinding = r2
            r3.removeAllViews()
            com.xpinc.soma.view.StateComponent$State r1 = r3.getCurrentState()
            int[] r2 = br.com.xpinc.soma.riskgenius.SomaCardRisk.WhenMappings.$EnumSwitchMapping$0
            int r1 = r1.ordinal()
            r1 = r2[r1]
            if (r1 == 0) goto L93
            goto L3f
        L27:
            r3.normalBinding = r2
            r3.skeletonBinding = r2
            r3.errorBinding = r2
            r3.removeAllViews()
            com.xpinc.soma.view.StateComponent$State r1 = r3.getCurrentState()
            int[] r2 = br.com.xpinc.soma.riskgenius.SomaCardRisk.WhenMappings.$EnumSwitchMapping$0
            int r1 = r1.ordinal()
            r1 = r2[r1]
            r2 = 1
            if (r1 == r2) goto L93
        L3f:
            if (r1 == r0) goto L78
            r2 = 3
            if (r1 == r2) goto L54
            int r1 = br.com.xpinc.soma.riskgenius.SomaCardRisk.FlutterError
            int r1 = r1 + 5
            int r2 = r1 % 128
            br.com.xpinc.soma.riskgenius.SomaCardRisk.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            r0 = r3
            android.view.View r0 = (android.view.View) r0
            com.xpinc.soma.utils.ViewExtentionKt.IsEnabledMessageCompanion(r0)
            goto Laa
        L54:
            android.content.Context r1 = r3.getContext()
            android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r1)
            r2 = r3
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            br.com.xpinc.soma.riskgenius.databinding.SomaCardRiskBinding r1 = br.com.xpinc.soma.riskgenius.databinding.SomaCardRiskBinding.IsEnabledMessageCompanion(r1, r2)
            r3.normalBinding = r1
            r3.ColorUtils()
            r1 = r3
            android.view.View r1 = (android.view.View) r1
            com.xpinc.soma.utils.ViewExtentionKt.FlutterError(r1)
            int r1 = br.com.xpinc.soma.riskgenius.SomaCardRisk.FlutterError
            int r1 = r1 + 9
            int r2 = r1 % 128
            br.com.xpinc.soma.riskgenius.SomaCardRisk.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            goto Laa
        L78:
            android.content.Context r0 = r3.getContext()
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            r1 = r3
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            br.com.xpinc.soma.riskgenius.databinding.SomaCardRiskErrorBinding r0 = br.com.xpinc.soma.riskgenius.databinding.SomaCardRiskErrorBinding.IsEnabledMessageCompanion(r0, r1)
            r3.errorBinding = r0
            r3.WakelockPlusApi()
            r0 = r3
            android.view.View r0 = (android.view.View) r0
            com.xpinc.soma.utils.ViewExtentionKt.FlutterError(r0)
            goto Laa
        L93:
            android.content.Context r0 = r3.getContext()
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            r1 = r3
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            br.com.xpinc.soma.riskgenius.databinding.SomaCardRiskSkeletonBinding r0 = br.com.xpinc.soma.riskgenius.databinding.SomaCardRiskSkeletonBinding.IsEnabledMessage(r0, r1)
            r3.skeletonBinding = r0
            r0 = r3
            android.view.View r0 = (android.view.View) r0
            com.xpinc.soma.utils.ViewExtentionKt.FlutterError(r0)
        Laa:
            r3.IsEnabledMessageCompanion()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.soma.riskgenius.SomaCardRisk.WakelockPlusApiCompanion():void");
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion(true);
            setCardRisk(this.ColorUtils);
            ColorUtils(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), new Object[]{this}, 1805608549, -1805608546, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils());
        } else {
            IsEnabledMessageCompanion(false);
            setCardRisk(this.ColorUtils);
            ColorUtils(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), new Object[]{this}, 1805608549, -1805608546, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils());
        }
    }

    public final void IsEnabledMessageCompanion(boolean p0) {
        SomaProgressView somaProgressView;
        int i = 2 % 2;
        SomaCardRiskBinding somaCardRiskBinding = this.normalBinding;
        if (somaCardRiskBinding != null) {
            int i2 = FlutterError + 119;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            somaProgressView = somaCardRiskBinding.ToggleMessage;
        } else {
            somaProgressView = null;
        }
        ColorUtilsCompanion(somaProgressView, p0);
        SomaCardRiskBinding somaCardRiskBinding2 = this.normalBinding;
        ColorUtilsCompanion(somaCardRiskBinding2 != null ? somaCardRiskBinding2.ICustomTabsCallbackDefault : null, !p0);
        int i4 = IsEnabledMessageCompanion + 83;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void FlutterError(boolean p0) {
        int i = 2 % 2;
        SomaCardRiskBinding somaCardRiskBinding = this.normalBinding;
        ConstraintLayout constraintLayout = null;
        if (somaCardRiskBinding != null) {
            int i2 = IsEnabledMessageCompanion + 81;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                ConstraintLayout constraintLayout2 = somaCardRiskBinding.ToggleMessageCompanion;
                throw null;
            }
            constraintLayout = somaCardRiskBinding.ToggleMessageCompanion;
        }
        ColorUtilsCompanion(constraintLayout, p0);
        int i3 = IsEnabledMessageCompanion + 61;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        SomaCardRisk somaCardRisk = (SomaCardRisk) objArr[0];
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        somaCardRisk.setBeforeIcon(somaCardRisk.beforeIcon);
        somaCardRisk.setAfterIcon(somaCardRisk.afterIcon);
        somaCardRisk.setPolicyLimitIcon(somaCardRisk.policyLimitIcon);
        somaCardRisk.setProfileLimitIcon(somaCardRisk.profileLimitIcon);
        somaCardRisk.setCardRiskComparatorIconColor(somaCardRisk.cardRiskComparatorIconColor);
        somaCardRisk.setRecommendationBarHeight(somaCardRisk.recommendationBarHeight);
        somaCardRisk.setRecommendationBarCornerRadius(somaCardRisk.recommendationBarCornerRadius);
        somaCardRisk.setRecommendationBarLineColor(somaCardRisk.recommendationBarLineColor);
        somaCardRisk.setRecommendationBarLineWidth(somaCardRisk.recommendationBarLineWidth);
        somaCardRisk.setRecommendationBarLineSpacing(somaCardRisk.recommendationBarLineSpacing);
        somaCardRisk.setLowRiskColor(somaCardRisk.lowRiskColor);
        somaCardRisk.setHighRiskColor(somaCardRisk.highRiskColor);
        somaCardRisk.setProfileLimitFormattedValue(somaCardRisk.profileLimitFormattedValue);
        somaCardRisk.setProfileLimitValue(somaCardRisk.profileLimitValue);
        somaCardRisk.setProfileLimitValue(somaCardRisk.profileLimitValue);
        somaCardRisk.setProfileLimitTitle(somaCardRisk.profileLimitTitle);
        somaCardRisk.setProfileLimitLabel(somaCardRisk.profileLimitLabel);
        somaCardRisk.setPolicyLimitFormattedValue(somaCardRisk.policyLimitFormattedValue);
        somaCardRisk.setPolicyLimitValue(somaCardRisk.policyLimitValue);
        somaCardRisk.setPolicyLimitValue(somaCardRisk.policyLimitValue);
        somaCardRisk.setPolicyLimitTitle(somaCardRisk.policyLimitTitle);
        somaCardRisk.setPolicyLimitLabel(somaCardRisk.policyLimitLabel);
        somaCardRisk.setAfterFormattedValue(somaCardRisk.afterFormattedValue);
        somaCardRisk.setAfterValue(somaCardRisk.afterValue);
        somaCardRisk.setAfterLabel(somaCardRisk.afterLabel);
        somaCardRisk.setBeforeFormattedValue(somaCardRisk.beforeFormattedValue);
        somaCardRisk.setBeforeValue(somaCardRisk.beforeValue);
        somaCardRisk.setBeforeLabel(somaCardRisk.beforeLabel);
        somaCardRisk.setTitle(somaCardRisk.title);
        somaCardRisk.setTitleGravity(somaCardRisk.titleGravity);
        int i4 = FlutterError + 49;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 45 / 0;
        }
        return null;
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        setRiskMainTextColor(this.riskMainTextColor);
        setRiskSecondaryTextColor(this.riskSecondaryTextColor);
        int i4 = FlutterError + 75;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static void ColorUtilsCompanion(View p0, boolean p1) {
        int i = 2 % 2;
        if (!p1) {
            if (p0 != null) {
                ViewExtentionKt.IsEnabledMessageCompanion(p0);
                return;
            }
            return;
        }
        int i2 = FlutterError + 45;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (p0 != null) {
            ViewExtentionKt.FlutterError(p0);
            int i3 = FlutterError + 35;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 33 / 0;
            }
        }
    }

    public final void setOnRiskChangeListener(SomaRiskGeniusProgress.OnRiskChangeListener listener) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(listener, "");
        SomaCardRiskBinding somaCardRiskBinding = this.normalBinding;
        if (somaCardRiskBinding != null) {
            int i4 = FlutterError + 3;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            SomaRiskGeniusProgress somaRiskGeniusProgress = somaCardRiskBinding.ICustomTabsCallbackStubProxy;
            if (somaRiskGeniusProgress != null) {
                int i6 = IsEnabledMessageCompanion + 73;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                somaRiskGeniusProgress.setOnRiskChangeListener(listener);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0023 A[PHI: r1
      0x0023: PHI (r1v5 br.com.xpinc.soma.riskgenius.databinding.SomaCardRiskBinding) = 
      (r1v4 br.com.xpinc.soma.riskgenius.databinding.SomaCardRiskBinding)
      (r1v9 br.com.xpinc.soma.riskgenius.databinding.SomaCardRiskBinding)
     binds: [B:8:0x0021, B:5:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setOnInfoClickListener(android.view.View.OnClickListener r4) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.soma.riskgenius.SomaCardRisk.FlutterError
            int r1 = r1 + 17
            int r2 = r1 % 128
            br.com.xpinc.soma.riskgenius.SomaCardRisk.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L1c
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            br.com.xpinc.soma.riskgenius.databinding.SomaCardRiskBinding r1 = r3.normalBinding
            r2 = 88
            int r2 = r2 / 0
            if (r1 == 0) goto L33
            goto L23
        L1c:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            br.com.xpinc.soma.riskgenius.databinding.SomaCardRiskBinding r1 = r3.normalBinding
            if (r1 == 0) goto L33
        L23:
            android.widget.ImageView r1 = r1.Messages_gKt
            if (r1 == 0) goto L33
            r1.setOnClickListener(r4)
            int r4 = br.com.xpinc.soma.riskgenius.SomaCardRisk.FlutterError
            int r4 = r4 + 91
            int r1 = r4 % 128
            br.com.xpinc.soma.riskgenius.SomaCardRisk.IsEnabledMessageCompanion = r1
            int r4 = r4 % r0
        L33:
            int r4 = br.com.xpinc.soma.riskgenius.SomaCardRisk.IsEnabledMessageCompanion
            int r4 = r4 + 81
            int r1 = r4 % 128
            br.com.xpinc.soma.riskgenius.SomaCardRisk.FlutterError = r1
            int r4 = r4 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.soma.riskgenius.SomaCardRisk.setOnInfoClickListener(android.view.View$OnClickListener):void");
    }

    public final void setCardRisk(SomaRiskGeniusVO cardRisk) {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.ColorUtils = cardRisk;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.ColorUtils = cardRisk;
        if (cardRisk != null) {
            IsEnabledMessage(cardRisk.getRiskHeader());
            IsEnabledMessageCompanion(cardRisk.getRiskChart());
            IsEnabledMessage(cardRisk.getSubtitles());
            int i3 = FlutterError + 63;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    @Override // android.view.View
    public final void setBackgroundColor(int color) {
        int i = 2 % 2;
        Drawable background = getBackground();
        if (background != null) {
            background.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
            int i2 = FlutterError + 9;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
        }
        int i4 = FlutterError + 57;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void IsEnabledMessage(SomaRiskGeniusHeaderVO p0) {
        int i = 2 % 2;
        setCardRiskComparatorIconVisible(p0.isComparatorIconVisible());
        SomaRiskGeniusHeaderItemVO currentRisk = p0.getCurrentRisk();
        Integer iconRes = currentRisk.getIconRes();
        if (iconRes != null) {
            int i2 = IsEnabledMessageCompanion + 29;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            setBeforeIcon(iconRes.intValue());
        } else {
            setBeforeIconRef(currentRisk.getIconRef());
        }
        setBeforeLabel(currentRisk.getLabel());
        setBeforeFormattedValue(currentRisk.getValue());
        SomaRiskGeniusHeaderItemVO simulateRisk = p0.getSimulateRisk();
        Integer iconRes2 = simulateRisk.getIconRes();
        if (iconRes2 != null) {
            int i4 = FlutterError + 119;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            setAfterIcon(iconRes2.intValue());
        } else {
            setAfterIconRef(simulateRisk.getIconRef());
        }
        setAfterLabel(simulateRisk.getLabel());
        setAfterFormattedValue(simulateRisk.getValue());
    }

    private final void IsEnabledMessageCompanion(br.com.xpinc.soma.riskgenius.model.SomaRiskGeniusChartData p0) {
        boolean zIsHighRisk;
        int i = 2 % 2;
        SomaCardRiskBinding somaCardRiskBinding = this.normalBinding;
        SomaRiskGeniusProgress somaRiskGeniusProgress = null;
        if (somaCardRiskBinding != null) {
            int i2 = IsEnabledMessageCompanion + 45;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                SomaRiskGeniusProgress somaRiskGeniusProgress2 = somaCardRiskBinding.ICustomTabsCallbackStubProxy;
                somaRiskGeniusProgress.hashCode();
                throw null;
            }
            SomaRiskGeniusProgress somaRiskGeniusProgress3 = somaCardRiskBinding.ICustomTabsCallbackStubProxy;
            if (somaRiskGeniusProgress3 != null) {
                int i3 = FlutterError + 105;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    somaRiskGeniusProgress3.setRiskChart(p0);
                    somaRiskGeniusProgress.hashCode();
                    throw null;
                }
                somaRiskGeniusProgress3.setRiskChart(p0);
                somaRiskGeniusProgress = somaRiskGeniusProgress3;
            }
        }
        if (somaRiskGeniusProgress != null) {
            int i4 = FlutterError + 75;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                zIsHighRisk = somaRiskGeniusProgress.isHighRisk();
                int i5 = 68 / 0;
            } else {
                zIsHighRisk = somaRiskGeniusProgress.isHighRisk();
            }
        } else {
            zIsHighRisk = false;
        }
        ColorUtils(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), new Object[]{this, Boolean.valueOf(zIsHighRisk)}, 628980931, -628980931, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils());
    }

    private final void IsEnabledMessage(List<br.com.xpinc.soma.riskgenius.model.SomaRiskGeniusSubtitle> p0) {
        LinearLayout linearLayout;
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SomaCardRiskBinding somaCardRiskBinding = this.normalBinding;
        if (somaCardRiskBinding != null && (linearLayout = somaCardRiskBinding.ICustomTabsService) != null) {
            linearLayout.removeAllViews();
        }
        Iterator<T> it = p0.iterator();
        while (it.hasNext()) {
            int i4 = IsEnabledMessageCompanion + 99;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                Intrinsics.areEqual((br.com.xpinc.soma.riskgenius.model.SomaRiskGeniusSubtitle) it.next(), CollectionsKt.first((List) p0));
                throw null;
            }
            br.com.xpinc.soma.riskgenius.model.SomaRiskGeniusSubtitle somaRiskGeniusSubtitle = (br.com.xpinc.soma.riskgenius.model.SomaRiskGeniusSubtitle) it.next();
            int i5 = !Intrinsics.areEqual(somaRiskGeniusSubtitle, CollectionsKt.first((List) p0)) ? (int) this.itemMarginSeparator : 0;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            SomaRiskGeniusSubtitleItem somaRiskGeniusSubtitleItem = new SomaRiskGeniusSubtitleItem(context, null, 0, 6, null);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.setMargins(0, i5, 0, 0);
            somaRiskGeniusSubtitleItem.setLayoutParams(layoutParams);
            somaRiskGeniusSubtitleItem.setViewItem(somaRiskGeniusSubtitle);
            SomaCardRiskBinding somaCardRiskBinding2 = this.normalBinding;
            if (somaCardRiskBinding2 != null) {
                int i6 = FlutterError + 21;
                IsEnabledMessageCompanion = i6 % 128;
                if (i6 % 2 != 0) {
                    LinearLayout linearLayout2 = somaCardRiskBinding2.ICustomTabsService;
                    throw null;
                }
                LinearLayout linearLayout3 = somaCardRiskBinding2.ICustomTabsService;
                if (linearLayout3 != null) {
                    int i7 = FlutterError + 25;
                    IsEnabledMessageCompanion = i7 % 128;
                    int i8 = i7 % 2;
                    linearLayout3.addView(somaRiskGeniusSubtitleItem);
                }
            }
        }
        ColorUtilsCompanion();
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        int i;
        SomaCardRisk somaCardRisk = (SomaCardRisk) objArr[0];
        boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 5;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
        if (!zBooleanValue) {
            i = somaCardRisk.lowRiskColor;
        } else {
            i = somaCardRisk.highRiskColor;
            int i5 = i3 + 41;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
        }
        somaCardRisk.setBeforeIconColor(i);
        return null;
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        SomaCardRiskBinding somaCardRiskBinding = this.normalBinding;
        if (somaCardRiskBinding != null) {
            somaCardRiskBinding.WakelockPlusApiCompanionExternalSyntheticLambda1.setText("");
            somaCardRiskBinding.ICustomTabsCallback.setText("");
            somaCardRiskBinding.WakelockPlusApiCompanioncodec2.setText("");
            somaCardRiskBinding._BOUNDARY.setText("");
            somaCardRiskBinding.WakelockPlusApiCodec.setText("");
            somaCardRiskBinding._CREATION.setText("");
            somaCardRiskBinding.WakelockPlusApiCompanionExternalSyntheticLambda0.setImageDrawable(null);
            somaCardRiskBinding.ArtificialStackFrames.setImageDrawable(null);
            int i3 = IsEnabledMessageCompanion + 77;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 3 % 3;
            }
        }
        int i5 = FlutterError + 93;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    private static void IsEnabledMessageCompanion(SomaTextView p0, ImageView p1, long p2) {
        int i;
        int i2 = 2 % 2;
        if (p1 != null) {
            int i3 = FlutterError;
            int i4 = i3 + 83;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            if (1 > p2 || p2 >= 100) {
                int i6 = i3 + 85;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                i = 4;
            } else {
                int i8 = i3 + 67;
                IsEnabledMessageCompanion = i8 % 128;
                int i9 = i8 % 2;
                i = 0;
            }
            p1.setVisibility(i);
        }
        if (p0 != null) {
            int i10 = FlutterError + 1;
            IsEnabledMessageCompanion = i10 % 128;
            int i11 = i10 % 2;
            p0.setVisibility(p2 <= 0 ? 4 : 0);
        }
        int i12 = IsEnabledMessageCompanion + 41;
        FlutterError = i12 % 128;
        if (i12 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        SomaTextView somaTextView;
        SomaCardRisk somaCardRisk = (SomaCardRisk) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            SomaCardRiskBinding somaCardRiskBinding = somaCardRisk.normalBinding;
            throw null;
        }
        SomaCardRiskBinding somaCardRiskBinding2 = somaCardRisk.normalBinding;
        if (somaCardRiskBinding2 != null) {
            int i4 = i3 + 73;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            somaCardRiskBinding2.ICustomTabsCallbackDefault.setTextColor(somaCardRisk.riskMainTextColor);
            somaCardRiskBinding2.WakelockPlusApiCompanion.setTextColor(somaCardRisk.riskMainTextColor);
            somaCardRiskBinding2.FlutterError.setTextColor(somaCardRisk.riskMainTextColor);
            somaCardRiskBinding2.WakelockPlusApiCompanioncodec2.setTextColor(somaCardRisk.riskMainTextColor);
            somaCardRiskBinding2._BOUNDARY.setTextColor(somaCardRisk.riskMainTextColor);
            somaCardRiskBinding2.WakelockPlusApiCodec.setTextColor(somaCardRisk.riskMainTextColor);
            somaCardRiskBinding2._CREATION.setTextColor(somaCardRisk.riskMainTextColor);
        }
        SomaCardRiskErrorBinding somaCardRiskErrorBinding = somaCardRisk.errorBinding;
        if (somaCardRiskErrorBinding != null && (somaTextView = somaCardRiskErrorBinding.ColorUtils) != null) {
            somaTextView.setTextColor(somaCardRisk.riskMainTextColor);
        }
        return null;
    }

    private final void FlutterError() {
        int i = 2 % 2;
        SomaCardRiskBinding somaCardRiskBinding = this.normalBinding;
        if (somaCardRiskBinding != null) {
            int i2 = FlutterError + 21;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            somaCardRiskBinding.IsEnabledMessageCompanion.setTextColor(this.riskMainTextColor);
            somaCardRiskBinding.ColorUtilsCompanion.setTextColor(this.riskMainTextColor);
            somaCardRiskBinding.WakelockPlusApiCompanionExternalSyntheticLambda1.setTextColor(this.riskMainTextColor);
            somaCardRiskBinding.ICustomTabsCallback.setTextColor(this.riskMainTextColor);
        }
        SomaCardRiskErrorBinding somaCardRiskErrorBinding = this.errorBinding;
        if (somaCardRiskErrorBinding != null) {
            int i4 = FlutterError + 47;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            SomaTextView somaTextView = somaCardRiskErrorBinding.IsEnabledMessageCompanion;
            if (i5 != 0) {
                int i6 = 46 / 0;
                if (somaTextView == null) {
                    return;
                }
            } else if (somaTextView == null) {
                return;
            }
            somaTextView.setTextColor(this.riskMainTextColor);
        }
    }

    private final void WakelockPlusApi() {
        int i = 2 % 2;
        SomaCardRiskErrorBinding somaCardRiskErrorBinding = this.errorBinding;
        if (somaCardRiskErrorBinding != null) {
            somaCardRiskErrorBinding.ColorUtils.setText(this.cardRiskErrorTitle);
            somaCardRiskErrorBinding.IsEnabledMessageCompanion.setText(this.cardRiskErrorMessage);
            int i2 = IsEnabledMessageCompanion + 21;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
        }
        Messages_gKt();
        int i4 = IsEnabledMessageCompanion + 101;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void Messages_gKt() {
        ImageView imageView;
        int i = 2 % 2;
        SomaCardRiskErrorBinding somaCardRiskErrorBinding = this.errorBinding;
        if (somaCardRiskErrorBinding != null && (imageView = somaCardRiskErrorBinding.IsEnabledMessage) != null) {
            int i2 = FlutterError + 51;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            if (this.shouldShowRetryAction) {
                int i5 = i3 + 61;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    ViewExtentionKt.FlutterError(imageView);
                    int i6 = 36 / 0;
                } else {
                    ViewExtentionKt.FlutterError(imageView);
                }
                int i7 = IsEnabledMessageCompanion + 29;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
            } else {
                ViewExtentionKt.IsEnabledMessageCompanion(imageView);
            }
            imageView.setBackground(this.retryActionIcon);
            imageView.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.soma.riskgenius.SomaCardRisk$$ExternalSyntheticLambda0
                private static int ColorUtils = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i9 = 2 % 2;
                    int i10 = ColorUtils + 109;
                    IsEnabledMessageCompanion = i10 % 128;
                    if (i10 % 2 == 0) {
                        SomaCardRisk.ColorUtils(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), new Object[]{this.ColorUtilsCompanion, view}, -1830127481, 1830127482, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils());
                        int i11 = 95 / 0;
                    } else {
                        SomaCardRisk.ColorUtils(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), new Object[]{this.ColorUtilsCompanion, view}, -1830127481, 1830127482, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils());
                    }
                    int i12 = ColorUtils + 77;
                    IsEnabledMessageCompanion = i12 % 128;
                    int i13 = i12 % 2;
                }
            });
        }
        int i9 = FlutterError + 15;
        IsEnabledMessageCompanion = i9 % 128;
        int i10 = i9 % 2;
    }

    private static final void IsEnabledMessage(SomaCardRisk somaCardRisk) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaCardRisk, "");
        Function0<Unit> function0 = somaCardRisk.onRetryClickListener;
        if (function0 != null) {
            int i4 = IsEnabledMessageCompanion + 47;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            function0.invoke();
            if (i5 == 0) {
                int i6 = 11 / 0;
            }
        }
        int i7 = FlutterError + 65;
        IsEnabledMessageCompanion = i7 % 128;
        int i8 = i7 % 2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        SomaCardRisk somaCardRisk = (SomaCardRisk) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        FlutterError(somaCardRisk, view);
        if (i3 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    public final void setSkeletonBinding(SomaCardRiskSkeletonBinding somaCardRiskSkeletonBinding) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.skeletonBinding = somaCardRiskSkeletonBinding;
        if (i3 == 0) {
            throw null;
        }
    }

    public final void setShouldShowRetryAction(boolean z) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 27;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.shouldShowRetryAction = z;
        int i5 = i2 + 91;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setRetryActionIcon(Drawable drawable) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 53;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        this.retryActionIcon = drawable;
        int i5 = i2 + 73;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setOnRetryClickListener(Function0<Unit> function0) {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        this.onRetryClickListener = function0;
        int i5 = i3 + 21;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setNormalBinding(SomaCardRiskBinding somaCardRiskBinding) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 79;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.normalBinding = somaCardRiskBinding;
        if (i4 != 0) {
            throw null;
        }
        int i5 = i2 + 33;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setItemMarginSeparator(float f) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        this.itemMarginSeparator = f;
        int i5 = i3 + 21;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final void setErrorBinding(SomaCardRiskErrorBinding somaCardRiskErrorBinding) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 109;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        this.errorBinding = somaCardRiskErrorBinding;
        int i5 = i2 + 35;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setCurrentView(View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        this.currentView = view;
        int i4 = FlutterError + 89;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final int getTitleGravity() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = this.titleGravity;
        int i6 = i3 + 19;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        throw null;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 121;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final SomaCardRiskSkeletonBinding getSkeletonBinding() {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        SomaCardRiskSkeletonBinding somaCardRiskSkeletonBinding = this.skeletonBinding;
        int i5 = i3 + 119;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 82 / 0;
        }
        return somaCardRiskSkeletonBinding;
    }

    public final boolean getShouldShowRetryAction() {
        boolean z;
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            z = this.shouldShowRetryAction;
            int i4 = 26 / 0;
        } else {
            z = this.shouldShowRetryAction;
        }
        int i5 = i3 + 71;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final int getRiskSecondaryTextColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 7;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        int i4 = this.riskSecondaryTextColor;
        int i5 = i2 + 41;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return i4;
        }
        obj.hashCode();
        throw null;
    }

    public final int getRiskMainTextColor() {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.riskMainTextColor;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getRiskIconColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.riskIconColor;
        }
        throw null;
    }

    public final int getRetryActionIconColor() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 75;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.retryActionIconColor;
        int i6 = i2 + 95;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final Drawable getRetryActionIcon() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Drawable drawable = this.retryActionIcon;
        int i5 = i3 + 91;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return drawable;
    }

    public final float getRecommendationBarLineWidth() {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        float f = this.recommendationBarLineWidth;
        if (i3 != 0) {
            int i4 = 80 / 0;
        }
        return f;
    }

    public final float getRecommendationBarLineSpacing() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.recommendationBarLineSpacing;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getRecommendationBarLineColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 117;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        int i4 = this.recommendationBarLineColor;
        int i5 = i2 + 119;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final float getRecommendationBarHeight() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 17;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        float f = this.recommendationBarHeight;
        int i4 = i2 + 79;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return f;
    }

    public final float getRecommendationBarCornerRadius() {
        float f;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            f = this.recommendationBarCornerRadius;
            int i4 = 78 / 0;
        } else {
            f = this.recommendationBarCornerRadius;
        }
        int i5 = i3 + 53;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return f;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final long getProfileLimitValue() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 63;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        long j = this.profileLimitValue;
        int i4 = i2 + 31;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 5 / 0;
        }
        return j;
    }

    public final String getProfileLimitTitle() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            str = this.profileLimitTitle;
            int i4 = 43 / 0;
        } else {
            str = this.profileLimitTitle;
        }
        int i5 = i3 + 79;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getProfileLimitLabel() {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.profileLimitLabel;
        int i5 = i3 + 85;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 42 / 0;
        }
        return str;
    }

    public final String getProfileLimitIconRef() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.profileLimitIconRef;
        int i5 = i3 + 23;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getProfileLimitIcon() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = this.profileLimitIcon;
        int i6 = i3 + 37;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String getProfileLimitFormattedValue() {
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.profileLimitFormattedValue;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final long getPolicyLimitValue() {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        long j = this.policyLimitValue;
        if (i4 != 0) {
            int i5 = 65 / 0;
        }
        int i6 = i3 + 49;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            return j;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getPolicyLimitTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.policyLimitTitle;
        int i5 = i3 + 55;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getPolicyLimitLabel() {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.policyLimitLabel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getPolicyLimitIconRef() {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.policyLimitIconRef;
        int i5 = i3 + 81;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getPolicyLimitIcon() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.policyLimitIcon;
        if (i3 == 0) {
            int i5 = 71 / 0;
        }
        return i4;
    }

    public final String getPolicyLimitFormattedValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.policyLimitFormattedValue;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Function0<Unit> getOnRetryClickListener() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.onRetryClickListener;
        }
        throw null;
    }

    public final SomaCardRiskBinding getNormalBinding() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        SomaCardRiskBinding somaCardRiskBinding = this.normalBinding;
        int i5 = i3 + 89;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return somaCardRiskBinding;
    }

    public final int getLowRiskColor() {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.lowRiskColor;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final float getItemMarginSeparator() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 97;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        float f = this.itemMarginSeparator;
        int i5 = i2 + 33;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 13 / 0;
        }
        return f;
    }

    public final int getHighRiskColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = this.highRiskColor;
        int i6 = i3 + 95;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        throw null;
    }

    public final SomaCardRiskErrorBinding getErrorBinding() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SomaCardRiskErrorBinding somaCardRiskErrorBinding = this.errorBinding;
        if (i3 == 0) {
            int i4 = 42 / 0;
        }
        return somaCardRiskErrorBinding;
    }

    public final StateComponent.State getCurrentState() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.currentState;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getCardRiskErrorTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.cardRiskErrorTitle;
        int i4 = i3 + 43;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getCardRiskErrorMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.cardRiskErrorMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean getCardRiskComparatorIconVisible() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 13;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.cardRiskComparatorIconVisible;
        int i5 = i2 + 19;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getCardRiskComparatorIconColor() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 55;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.cardRiskComparatorIconColor;
        int i6 = i2 + 25;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getCardRiskComparatorIcon() {
        int i;
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 115;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            i = this.cardRiskComparatorIcon;
            int i5 = 79 / 0;
        } else {
            i = this.cardRiskComparatorIcon;
        }
        int i6 = i3 + 69;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return i;
        }
        throw null;
    }

    public final long getBeforeValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 1;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        long j = this.beforeValue;
        int i5 = i2 + 87;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return j;
    }

    public final String getBeforeLabel() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.beforeLabel;
        int i5 = i3 + 99;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getBeforeIconRef() {
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.beforeIconRef;
        }
        throw null;
    }

    public final int getBeforeIconColor() {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.beforeIconColor;
        if (i3 != 0) {
            int i5 = 63 / 0;
        }
        return i4;
    }

    public final int getBeforeIcon() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 51;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.beforeIcon;
        int i6 = i2 + 89;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String getBeforeFormattedValue() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 25;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.beforeFormattedValue;
        int i5 = i2 + 15;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 61 / 0;
        }
        return str;
    }

    public final long getAfterValue() {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        long j = this.afterValue;
        if (i4 != 0) {
            int i5 = 11 / 0;
        }
        int i6 = i3 + 63;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return j;
    }

    public final String getAfterLabel() {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.afterLabel;
        int i5 = i3 + 9;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getAfterIconRef() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 31;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.afterIconRef;
        int i4 = i2 + 31;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final int getAfterIconColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = this.afterIconColor;
        int i6 = i3 + 91;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int getAfterIcon() {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.afterIcon;
        if (i3 != 0) {
            int i5 = 90 / 0;
        }
        return i4;
    }

    public final String getAfterFormattedValue() {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.afterFormattedValue;
        int i5 = i3 + 115;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ToggleMessageCompanion() {
        ColorUtils(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), new Object[]{this}, 1805608549, -1805608546, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils());
    }

    private final void IsEnabledMessage() {
        ColorUtils(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), new Object[]{this}, 2013851039, -2013851037, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils());
    }

    private final void ColorUtils(boolean p0) {
        ColorUtils(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), new Object[]{this, Boolean.valueOf(p0)}, 628980931, -628980931, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils());
    }

    private static /* synthetic */ void FlutterError(SomaCardRisk somaCardRisk, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                IsEnabledMessage(somaCardRisk);
                Callback.onClick_exit();
            } else {
                IsEnabledMessage(somaCardRisk);
                Callback.onClick_exit();
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardRisk(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardRisk(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardRisk(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        static {
            int[] iArr = new int[StateComponent.State.values().length];
            try {
                iArr[StateComponent.State.WakelockPlusApi.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StateComponent.State.ColorUtils.ordinal()] = 2;
                int i = FlutterError + 123;
                IsEnabledMessageCompanion = i % 128;
                if (i % 2 == 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StateComponent.State.ColorUtilsCompanion.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i3 = FlutterError + 9;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = IsEnabledMessage + 121;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
