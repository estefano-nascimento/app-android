package androidx.compose.material3;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.text.selection.TextSelectionColors;
import androidx.compose.foundation.text.selection.TextSelectionColorsKt;
import androidx.compose.material3.tokens.FilledTextFieldTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.google.firebase.dynamiclinks.DynamicLink;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\bC\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J7\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u001f2\b\b\u0002\u0010\u001c\u001a\u00020\u0015H\u0007¢\u0006\u0002\u0010+J¦\u0002\u0010,\u001a\u00020$2\u0006\u0010-\u001a\u00020.2\u0011\u0010/\u001a\r\u0012\u0004\u0012\u00020$00¢\u0006\u0002\b12\u0006\u0010%\u001a\u00020&2\u0006\u00102\u001a\u00020&2\u0006\u00103\u001a\u0002042\u0006\u0010(\u001a\u00020)2\b\b\u0002\u0010'\u001a\u00020&2\u0015\b\u0002\u00105\u001a\u000f\u0012\u0004\u0012\u00020$\u0018\u000100¢\u0006\u0002\b12\u0015\b\u0002\u00106\u001a\u000f\u0012\u0004\u0012\u00020$\u0018\u000100¢\u0006\u0002\b12\u0015\b\u0002\u00107\u001a\u000f\u0012\u0004\u0012\u00020$\u0018\u000100¢\u0006\u0002\b12\u0015\b\u0002\u00108\u001a\u000f\u0012\u0004\u0012\u00020$\u0018\u000100¢\u0006\u0002\b12\u0015\b\u0002\u00109\u001a\u000f\u0012\u0004\u0012\u00020$\u0018\u000100¢\u0006\u0002\b12\u0015\b\u0002\u0010:\u001a\u000f\u0012\u0004\u0012\u00020$\u0018\u000100¢\u0006\u0002\b12\u0015\b\u0002\u0010;\u001a\u000f\u0012\u0004\u0012\u00020$\u0018\u000100¢\u0006\u0002\b12\b\b\u0002\u0010\u001c\u001a\u00020\u00152\b\b\u0002\u0010*\u001a\u00020\u001f2\b\b\u0002\u0010<\u001a\u00020=2\u0013\b\u0002\u0010>\u001a\r\u0012\u0004\u0012\u00020$00¢\u0006\u0002\b1H\u0007¢\u0006\u0002\u0010?J7\u0010@\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u001f2\b\b\u0002\u0010\u001c\u001a\u00020\u0015H\u0007¢\u0006\u0002\u0010+JP\u0010A\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u001f2\b\b\u0002\u0010\u001c\u001a\u00020\u00152\b\b\u0002\u0010B\u001a\u00020\u00042\b\b\u0002\u0010C\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\bD\u0010EJ\u009c\u0002\u0010F\u001a\u00020$2\u0006\u0010-\u001a\u00020.2\u0011\u0010/\u001a\r\u0012\u0004\u0012\u00020$00¢\u0006\u0002\b12\u0006\u0010%\u001a\u00020&2\u0006\u00102\u001a\u00020&2\u0006\u00103\u001a\u0002042\u0006\u0010(\u001a\u00020)2\b\b\u0002\u0010'\u001a\u00020&2\u0015\b\u0002\u00105\u001a\u000f\u0012\u0004\u0012\u00020$\u0018\u000100¢\u0006\u0002\b12\u0015\b\u0002\u00106\u001a\u000f\u0012\u0004\u0012\u00020$\u0018\u000100¢\u0006\u0002\b12\u0015\b\u0002\u00107\u001a\u000f\u0012\u0004\u0012\u00020$\u0018\u000100¢\u0006\u0002\b12\u0015\b\u0002\u00108\u001a\u000f\u0012\u0004\u0012\u00020$\u0018\u000100¢\u0006\u0002\b12\u0015\b\u0002\u00109\u001a\u000f\u0012\u0004\u0012\u00020$\u0018\u000100¢\u0006\u0002\b12\u0015\b\u0002\u0010:\u001a\u000f\u0012\u0004\u0012\u00020$\u0018\u000100¢\u0006\u0002\b12\u0015\b\u0002\u0010;\u001a\u000f\u0012\u0004\u0012\u00020$\u0018\u000100¢\u0006\u0002\b12\b\b\u0002\u0010*\u001a\u00020\u001f2\b\b\u0002\u0010<\u001a\u00020=2\u0013\b\u0002\u0010>\u001a\r\u0012\u0004\u0012\u00020$00¢\u0006\u0002\b1H\u0007¢\u0006\u0002\u0010GJî\u0001\u0010F\u001a\u00020$2\u0006\u0010-\u001a\u00020.2\u0011\u0010/\u001a\r\u0012\u0004\u0012\u00020$00¢\u0006\u0002\b12\u0006\u0010%\u001a\u00020&2\u0006\u00102\u001a\u00020&2\u0006\u00103\u001a\u0002042\u0006\u0010(\u001a\u00020)2\b\b\u0002\u0010'\u001a\u00020&2\u0015\b\u0002\u00105\u001a\u000f\u0012\u0004\u0012\u00020$\u0018\u000100¢\u0006\u0002\b12\u0015\b\u0002\u00106\u001a\u000f\u0012\u0004\u0012\u00020$\u0018\u000100¢\u0006\u0002\b12\u0015\b\u0002\u00107\u001a\u000f\u0012\u0004\u0012\u00020$\u0018\u000100¢\u0006\u0002\b12\u0015\b\u0002\u00108\u001a\u000f\u0012\u0004\u0012\u00020$\u0018\u000100¢\u0006\u0002\b12\u0015\b\u0002\u0010;\u001a\u000f\u0012\u0004\u0012\u00020$\u0018\u000100¢\u0006\u0002\b12\b\b\u0002\u0010*\u001a\u00020\u001f2\b\b\u0002\u0010<\u001a\u00020=2\u0013\b\u0002\u0010>\u001a\r\u0012\u0004\u0012\u00020$00¢\u0006\u0002\b1H\u0007¢\u0006\u0002\u0010HJ¦\u0002\u0010I\u001a\u00020$2\u0006\u0010-\u001a\u00020.2\u0011\u0010/\u001a\r\u0012\u0004\u0012\u00020$00¢\u0006\u0002\b12\u0006\u0010%\u001a\u00020&2\u0006\u00102\u001a\u00020&2\u0006\u00103\u001a\u0002042\u0006\u0010(\u001a\u00020)2\b\b\u0002\u0010'\u001a\u00020&2\u0015\b\u0002\u00105\u001a\u000f\u0012\u0004\u0012\u00020$\u0018\u000100¢\u0006\u0002\b12\u0015\b\u0002\u00106\u001a\u000f\u0012\u0004\u0012\u00020$\u0018\u000100¢\u0006\u0002\b12\u0015\b\u0002\u00107\u001a\u000f\u0012\u0004\u0012\u00020$\u0018\u000100¢\u0006\u0002\b12\u0015\b\u0002\u00108\u001a\u000f\u0012\u0004\u0012\u00020$\u0018\u000100¢\u0006\u0002\b12\u0015\b\u0002\u00109\u001a\u000f\u0012\u0004\u0012\u00020$\u0018\u000100¢\u0006\u0002\b12\u0015\b\u0002\u0010:\u001a\u000f\u0012\u0004\u0012\u00020$\u0018\u000100¢\u0006\u0002\b12\u0015\b\u0002\u0010;\u001a\u000f\u0012\u0004\u0012\u00020$\u0018\u000100¢\u0006\u0002\b12\b\b\u0002\u0010\u001c\u001a\u00020\u00152\b\b\u0002\u0010*\u001a\u00020\u001f2\b\b\u0002\u0010<\u001a\u00020=2\u0013\b\u0002\u0010>\u001a\r\u0012\u0004\u0012\u00020$00¢\u0006\u0002\b1H\u0007¢\u0006\u0002\u0010?Jø\u0001\u0010I\u001a\u00020$2\u0006\u0010-\u001a\u00020.2\u0011\u0010/\u001a\r\u0012\u0004\u0012\u00020$00¢\u0006\u0002\b12\u0006\u0010%\u001a\u00020&2\u0006\u00102\u001a\u00020&2\u0006\u00103\u001a\u0002042\u0006\u0010(\u001a\u00020)2\b\b\u0002\u0010'\u001a\u00020&2\u0015\b\u0002\u00105\u001a\u000f\u0012\u0004\u0012\u00020$\u0018\u000100¢\u0006\u0002\b12\u0015\b\u0002\u00106\u001a\u000f\u0012\u0004\u0012\u00020$\u0018\u000100¢\u0006\u0002\b12\u0015\b\u0002\u00107\u001a\u000f\u0012\u0004\u0012\u00020$\u0018\u000100¢\u0006\u0002\b12\u0015\b\u0002\u00108\u001a\u000f\u0012\u0004\u0012\u00020$\u0018\u000100¢\u0006\u0002\b12\u0015\b\u0002\u0010;\u001a\u000f\u0012\u0004\u0012\u00020$\u0018\u000100¢\u0006\u0002\b12\b\b\u0002\u0010\u001c\u001a\u00020\u00152\b\b\u0002\u0010*\u001a\u00020\u001f2\b\b\u0002\u0010<\u001a\u00020=2\u0013\b\u0002\u0010>\u001a\r\u0012\u0004\u0012\u00020$00¢\u0006\u0002\b1H\u0007¢\u0006\u0002\u0010JJ\r\u0010*\u001a\u00020\u001fH\u0007¢\u0006\u0002\u0010KJÂ\u0003\u0010*\u001a\u00020\u001f2\b\b\u0002\u0010L\u001a\u00020M2\b\b\u0002\u0010N\u001a\u00020M2\b\b\u0002\u0010O\u001a\u00020M2\b\b\u0002\u0010P\u001a\u00020M2\b\b\u0002\u0010Q\u001a\u00020M2\b\b\u0002\u0010R\u001a\u00020M2\b\b\u0002\u0010S\u001a\u00020M2\b\b\u0002\u0010T\u001a\u00020M2\b\b\u0002\u0010U\u001a\u00020M2\b\b\u0002\u0010V\u001a\u00020M2\n\b\u0002\u0010W\u001a\u0004\u0018\u00010X2\b\b\u0002\u0010Y\u001a\u00020M2\b\b\u0002\u0010Z\u001a\u00020M2\b\b\u0002\u0010[\u001a\u00020M2\b\b\u0002\u0010\\\u001a\u00020M2\b\b\u0002\u0010]\u001a\u00020M2\b\b\u0002\u0010^\u001a\u00020M2\b\b\u0002\u0010_\u001a\u00020M2\b\b\u0002\u0010`\u001a\u00020M2\b\b\u0002\u0010a\u001a\u00020M2\b\b\u0002\u0010b\u001a\u00020M2\b\b\u0002\u0010c\u001a\u00020M2\b\b\u0002\u0010d\u001a\u00020M2\b\b\u0002\u0010e\u001a\u00020M2\b\b\u0002\u0010f\u001a\u00020M2\b\b\u0002\u0010g\u001a\u00020M2\b\b\u0002\u0010h\u001a\u00020M2\b\b\u0002\u0010i\u001a\u00020M2\b\b\u0002\u0010j\u001a\u00020M2\b\b\u0002\u0010k\u001a\u00020M2\b\b\u0002\u0010l\u001a\u00020M2\b\b\u0002\u0010m\u001a\u00020M2\b\b\u0002\u0010n\u001a\u00020M2\b\b\u0002\u0010o\u001a\u00020M2\b\b\u0002\u0010p\u001a\u00020M2\b\b\u0002\u0010q\u001a\u00020M2\b\b\u0002\u0010r\u001a\u00020M2\b\b\u0002\u0010s\u001a\u00020M2\b\b\u0002\u0010t\u001a\u00020M2\b\b\u0002\u0010u\u001a\u00020M2\b\b\u0002\u0010v\u001a\u00020M2\b\b\u0002\u0010w\u001a\u00020M2\b\b\u0002\u0010x\u001a\u00020MH\u0007ø\u0001\u0000¢\u0006\u0004\by\u0010zJ:\u0010{\u001a\u00020=2\b\b\u0002\u0010|\u001a\u00020\u00042\b\b\u0002\u0010}\u001a\u00020\u00042\b\b\u0002\u0010~\u001a\u00020\u00042\b\b\u0002\u0010\u007f\u001a\u00020\u0004ø\u0001\u0000¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J;\u0010\u0082\u0001\u001a\u00020=2\b\b\u0002\u0010|\u001a\u00020\u00042\b\b\u0002\u0010~\u001a\u00020\u00042\b\b\u0002\u0010}\u001a\u00020\u00042\b\b\u0002\u0010\u007f\u001a\u00020\u0004ø\u0001\u0000¢\u0006\u0006\b\u0083\u0001\u0010\u0081\u0001J\u0084\u0003\u0010\u0084\u0001\u001a\u00020\u001f2\t\b\u0002\u0010\u0085\u0001\u001a\u00020M2\b\b\u0002\u0010O\u001a\u00020M2\t\b\u0002\u0010\u0086\u0001\u001a\u00020M2\b\b\u0002\u0010U\u001a\u00020M2\b\b\u0002\u0010V\u001a\u00020M2\b\b\u0002\u0010W\u001a\u00020X2\t\b\u0002\u0010\u0087\u0001\u001a\u00020M2\t\b\u0002\u0010\u0088\u0001\u001a\u00020M2\t\b\u0002\u0010\u0089\u0001\u001a\u00020M2\t\b\u0002\u0010\u008a\u0001\u001a\u00020M2\b\b\u0002\u0010]\u001a\u00020M2\b\b\u0002\u0010^\u001a\u00020M2\b\b\u0002\u0010_\u001a\u00020M2\b\b\u0002\u0010`\u001a\u00020M2\b\b\u0002\u0010a\u001a\u00020M2\b\b\u0002\u0010b\u001a\u00020M2\b\b\u0002\u0010c\u001a\u00020M2\b\b\u0002\u0010d\u001a\u00020M2\b\b\u0002\u0010e\u001a\u00020M2\b\b\u0002\u0010f\u001a\u00020M2\b\b\u0002\u0010g\u001a\u00020M2\b\b\u0002\u0010h\u001a\u00020M2\t\b\u0002\u0010\u008b\u0001\u001a\u00020M2\b\b\u0002\u0010k\u001a\u00020M2\b\b\u0002\u0010m\u001a\u00020M2\b\b\u0002\u0010n\u001a\u00020M2\b\b\u0002\u0010o\u001a\u00020M2\b\b\u0002\u0010p\u001a\u00020M2\b\b\u0002\u0010q\u001a\u00020M2\b\b\u0002\u0010r\u001a\u00020M2\b\b\u0002\u0010s\u001a\u00020M2\b\b\u0002\u0010t\u001a\u00020M2\b\b\u0002\u0010u\u001a\u00020M2\b\b\u0002\u0010v\u001a\u00020M2\b\b\u0002\u0010w\u001a\u00020M2\b\b\u0002\u0010x\u001a\u00020MH\u0007ø\u0001\u0000¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J´\u0003\u0010\u0084\u0001\u001a\u00020\u001f2\b\b\u0002\u0010L\u001a\u00020M2\b\b\u0002\u0010N\u001a\u00020M2\b\b\u0002\u0010O\u001a\u00020M2\b\b\u0002\u0010P\u001a\u00020M2\t\b\u0002\u0010\u0086\u0001\u001a\u00020M2\b\b\u0002\u0010T\u001a\u00020M2\b\b\u0002\u0010U\u001a\u00020M2\b\b\u0002\u0010V\u001a\u00020M2\b\b\u0002\u0010W\u001a\u00020X2\t\b\u0002\u0010\u0087\u0001\u001a\u00020M2\t\b\u0002\u0010\u0088\u0001\u001a\u00020M2\t\b\u0002\u0010\u0089\u0001\u001a\u00020M2\t\b\u0002\u0010\u008a\u0001\u001a\u00020M2\b\b\u0002\u0010]\u001a\u00020M2\b\b\u0002\u0010^\u001a\u00020M2\b\b\u0002\u0010_\u001a\u00020M2\b\b\u0002\u0010`\u001a\u00020M2\b\b\u0002\u0010a\u001a\u00020M2\b\b\u0002\u0010b\u001a\u00020M2\b\b\u0002\u0010c\u001a\u00020M2\b\b\u0002\u0010d\u001a\u00020M2\b\b\u0002\u0010e\u001a\u00020M2\b\b\u0002\u0010f\u001a\u00020M2\b\b\u0002\u0010g\u001a\u00020M2\b\b\u0002\u0010h\u001a\u00020M2\b\b\u0002\u0010i\u001a\u00020M2\b\b\u0002\u0010j\u001a\u00020M2\b\b\u0002\u0010k\u001a\u00020M2\b\b\u0002\u0010l\u001a\u00020M2\b\b\u0002\u0010m\u001a\u00020M2\b\b\u0002\u0010n\u001a\u00020M2\b\b\u0002\u0010o\u001a\u00020M2\b\b\u0002\u0010p\u001a\u00020M2\b\b\u0002\u0010q\u001a\u00020M2\b\b\u0002\u0010r\u001a\u00020M2\b\b\u0002\u0010s\u001a\u00020M2\b\b\u0002\u0010t\u001a\u00020M2\b\b\u0002\u0010u\u001a\u00020M2\b\b\u0002\u0010v\u001a\u00020M2\b\b\u0002\u0010w\u001a\u00020M2\b\b\u0002\u0010x\u001a\u00020MH\u0007ø\u0001\u0000¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J=\u0010\u0090\u0001\u001a\u00020=2\b\b\u0002\u0010|\u001a\u00020\u00042\b\b\u0002\u0010~\u001a\u00020\u00042\b\b\u0002\u0010}\u001a\u00020\u00042\b\b\u0002\u0010\u007f\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0006\b\u0091\u0001\u0010\u0081\u0001J=\u0010\u0092\u0001\u001a\u00020=2\b\b\u0002\u0010|\u001a\u00020\u00042\b\b\u0002\u0010~\u001a\u00020\u00042\b\b\u0002\u0010}\u001a\u00020\u00042\b\b\u0002\u0010\u007f\u001a\u00020\u0004H\u0001ø\u0001\u0000¢\u0006\u0006\b\u0093\u0001\u0010\u0081\u0001J\u0080\u0003\u0010\u0094\u0001\u001a\u00020\u001f2\t\b\u0002\u0010\u0085\u0001\u001a\u00020M2\b\b\u0002\u0010O\u001a\u00020M2\t\b\u0002\u0010\u0086\u0001\u001a\u00020M2\b\b\u0002\u0010U\u001a\u00020M2\b\b\u0002\u0010V\u001a\u00020M2\b\b\u0002\u0010W\u001a\u00020X2\b\b\u0002\u0010Y\u001a\u00020M2\b\b\u0002\u0010Z\u001a\u00020M2\b\b\u0002\u0010[\u001a\u00020M2\b\b\u0002\u0010\\\u001a\u00020M2\b\b\u0002\u0010]\u001a\u00020M2\b\b\u0002\u0010^\u001a\u00020M2\b\b\u0002\u0010_\u001a\u00020M2\b\b\u0002\u0010`\u001a\u00020M2\b\b\u0002\u0010a\u001a\u00020M2\b\b\u0002\u0010b\u001a\u00020M2\b\b\u0002\u0010c\u001a\u00020M2\b\b\u0002\u0010d\u001a\u00020M2\b\b\u0002\u0010e\u001a\u00020M2\b\b\u0002\u0010f\u001a\u00020M2\b\b\u0002\u0010g\u001a\u00020M2\b\b\u0002\u0010h\u001a\u00020M2\t\b\u0002\u0010\u008b\u0001\u001a\u00020M2\b\b\u0002\u0010k\u001a\u00020M2\b\b\u0002\u0010m\u001a\u00020M2\b\b\u0002\u0010n\u001a\u00020M2\b\b\u0002\u0010o\u001a\u00020M2\b\b\u0002\u0010p\u001a\u00020M2\b\b\u0002\u0010q\u001a\u00020M2\b\b\u0002\u0010r\u001a\u00020M2\b\b\u0002\u0010s\u001a\u00020M2\b\b\u0002\u0010t\u001a\u00020M2\b\b\u0002\u0010u\u001a\u00020M2\b\b\u0002\u0010v\u001a\u00020M2\b\b\u0002\u0010w\u001a\u00020M2\b\b\u0002\u0010x\u001a\u00020MH\u0007ø\u0001\u0000¢\u0006\u0006\b\u0095\u0001\u0010\u008d\u0001J°\u0003\u0010\u0094\u0001\u001a\u00020\u001f2\b\b\u0002\u0010L\u001a\u00020M2\b\b\u0002\u0010N\u001a\u00020M2\b\b\u0002\u0010O\u001a\u00020M2\b\b\u0002\u0010P\u001a\u00020M2\t\b\u0002\u0010\u0086\u0001\u001a\u00020M2\b\b\u0002\u0010T\u001a\u00020M2\b\b\u0002\u0010U\u001a\u00020M2\b\b\u0002\u0010V\u001a\u00020M2\b\b\u0002\u0010W\u001a\u00020X2\b\b\u0002\u0010Y\u001a\u00020M2\b\b\u0002\u0010Z\u001a\u00020M2\b\b\u0002\u0010[\u001a\u00020M2\b\b\u0002\u0010\\\u001a\u00020M2\b\b\u0002\u0010]\u001a\u00020M2\b\b\u0002\u0010^\u001a\u00020M2\b\b\u0002\u0010_\u001a\u00020M2\b\b\u0002\u0010`\u001a\u00020M2\b\b\u0002\u0010a\u001a\u00020M2\b\b\u0002\u0010b\u001a\u00020M2\b\b\u0002\u0010c\u001a\u00020M2\b\b\u0002\u0010d\u001a\u00020M2\b\b\u0002\u0010e\u001a\u00020M2\b\b\u0002\u0010f\u001a\u00020M2\b\b\u0002\u0010g\u001a\u00020M2\b\b\u0002\u0010h\u001a\u00020M2\b\b\u0002\u0010i\u001a\u00020M2\b\b\u0002\u0010j\u001a\u00020M2\b\b\u0002\u0010k\u001a\u00020M2\b\b\u0002\u0010l\u001a\u00020M2\b\b\u0002\u0010m\u001a\u00020M2\b\b\u0002\u0010n\u001a\u00020M2\b\b\u0002\u0010o\u001a\u00020M2\b\b\u0002\u0010p\u001a\u00020M2\b\b\u0002\u0010q\u001a\u00020M2\b\b\u0002\u0010r\u001a\u00020M2\b\b\u0002\u0010s\u001a\u00020M2\b\b\u0002\u0010t\u001a\u00020M2\b\b\u0002\u0010u\u001a\u00020M2\b\b\u0002\u0010v\u001a\u00020M2\b\b\u0002\u0010w\u001a\u00020M2\b\b\u0002\u0010x\u001a\u00020MH\u0007ø\u0001\u0000¢\u0006\u0006\b\u0096\u0001\u0010\u008f\u0001J=\u0010\u0097\u0001\u001a\u00020=2\b\b\u0002\u0010|\u001a\u00020\u00042\b\b\u0002\u0010}\u001a\u00020\u00042\b\b\u0002\u0010~\u001a\u00020\u00042\b\b\u0002\u0010\u007f\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0006\b\u0098\u0001\u0010\u0081\u0001J=\u0010\u0099\u0001\u001a\u00020=2\b\b\u0002\u0010|\u001a\u00020\u00042\b\b\u0002\u0010~\u001a\u00020\u00042\b\b\u0002\u0010}\u001a\u00020\u00042\b\b\u0002\u0010\u007f\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0006\b\u009a\u0001\u0010\u0081\u0001JQ\u0010\u009b\u0001\u001a\u00030\u009c\u0001*\u00030\u009c\u00012\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u001f2\t\b\u0002\u0010\u009d\u0001\u001a\u00020\u00042\t\b\u0002\u0010\u009e\u0001\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0006\b\u009f\u0001\u0010 \u0001R$\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\b\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007R\u0019\u0010\t\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\n\u0010\u0007R\u0019\u0010\u000b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\f\u0010\u0007R\u0019\u0010\r\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u000e\u0010\u0007R$\u0010\u000f\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\b\u0012\u0004\b\u0010\u0010\u0002\u001a\u0004\b\u0011\u0010\u0007R\u0019\u0010\u0012\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0014\u001a\u00020\u00158GX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0016\u0010\u0002\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u00158GX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001a\u0010\u0002\u001a\u0004\b\u001b\u0010\u0018R\u0011\u0010\u001c\u001a\u00020\u00158G¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0018R\u0018\u0010\u001e\u001a\u00020\u001f*\u00020 8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006¡\u0001"}, d2 = {"Landroidx/compose/material3/TextFieldDefaults;", "", "()V", "FocusedBorderThickness", "Landroidx/compose/ui/unit/Dp;", "getFocusedBorderThickness-D9Ej5fM$annotations", "getFocusedBorderThickness-D9Ej5fM", "()F", CoreConstants.Wrapper.Type.FLUTTER, "FocusedIndicatorThickness", "getFocusedIndicatorThickness-D9Ej5fM", "MinHeight", "getMinHeight-D9Ej5fM", "MinWidth", "getMinWidth-D9Ej5fM", "UnfocusedBorderThickness", "getUnfocusedBorderThickness-D9Ej5fM$annotations", "getUnfocusedBorderThickness-D9Ej5fM", "UnfocusedIndicatorThickness", "getUnfocusedIndicatorThickness-D9Ej5fM", "filledShape", "Landroidx/compose/ui/graphics/Shape;", "getFilledShape$annotations", "getFilledShape", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "outlinedShape", "getOutlinedShape$annotations", "getOutlinedShape", "shape", "getShape", "defaultTextFieldColors", "Landroidx/compose/material3/TextFieldColors;", "Landroidx/compose/material3/ColorScheme;", "getDefaultTextFieldColors", "(Landroidx/compose/material3/ColorScheme;Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/TextFieldColors;", "ContainerBox", "", "enabled", "", "isError", "interactionSource", "Landroidx/compose/foundation/interaction/InteractionSource;", "colors", "(ZZLandroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/material3/TextFieldColors;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/runtime/Composer;II)V", "DecorationBox", "value", "", "innerTextField", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "singleLine", "visualTransformation", "Landroidx/compose/ui/text/input/VisualTransformation;", "label", "placeholder", "leadingIcon", "trailingIcon", "prefix", DynamicLink.Builder.KEY_SUFFIX, "supportingText", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", TtmlNode.RUBY_CONTAINER, "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;ZZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/interaction/InteractionSource;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/TextFieldColors;Landroidx/compose/foundation/layout/PaddingValues;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "FilledContainerBox", "OutlinedBorderContainerBox", "focusedBorderThickness", "unfocusedBorderThickness", "OutlinedBorderContainerBox-nbWgWpA", "(ZZLandroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/material3/TextFieldColors;Landroidx/compose/ui/graphics/Shape;FFLandroidx/compose/runtime/Composer;II)V", "OutlinedTextFieldDecorationBox", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;ZZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/interaction/InteractionSource;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/TextFieldColors;Landroidx/compose/foundation/layout/PaddingValues;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;ZZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/interaction/InteractionSource;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/TextFieldColors;Landroidx/compose/foundation/layout/PaddingValues;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "TextFieldDecorationBox", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;ZZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/interaction/InteractionSource;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/TextFieldColors;Landroidx/compose/foundation/layout/PaddingValues;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/TextFieldColors;", "focusedTextColor", "Landroidx/compose/ui/graphics/Color;", "unfocusedTextColor", "disabledTextColor", "errorTextColor", "focusedContainerColor", "unfocusedContainerColor", "disabledContainerColor", "errorContainerColor", "cursorColor", "errorCursorColor", "selectionColors", "Landroidx/compose/foundation/text/selection/TextSelectionColors;", "focusedIndicatorColor", "unfocusedIndicatorColor", "disabledIndicatorColor", "errorIndicatorColor", "focusedLeadingIconColor", "unfocusedLeadingIconColor", "disabledLeadingIconColor", "errorLeadingIconColor", "focusedTrailingIconColor", "unfocusedTrailingIconColor", "disabledTrailingIconColor", "errorTrailingIconColor", "focusedLabelColor", "unfocusedLabelColor", "disabledLabelColor", "errorLabelColor", "focusedPlaceholderColor", "unfocusedPlaceholderColor", "disabledPlaceholderColor", "errorPlaceholderColor", "focusedSupportingTextColor", "unfocusedSupportingTextColor", "disabledSupportingTextColor", "errorSupportingTextColor", "focusedPrefixColor", "unfocusedPrefixColor", "disabledPrefixColor", "errorPrefixColor", "focusedSuffixColor", "unfocusedSuffixColor", "disabledSuffixColor", "errorSuffixColor", "colors-0hiis_0", "(JJJJJJJJJJLandroidx/compose/foundation/text/selection/TextSelectionColors;JJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJLandroidx/compose/runtime/Composer;IIIIIII)Landroidx/compose/material3/TextFieldColors;", "contentPaddingWithLabel", "start", TtmlNode.END, "top", "bottom", "contentPaddingWithLabel-a9UjIt4", "(FFFF)Landroidx/compose/foundation/layout/PaddingValues;", "contentPaddingWithoutLabel", "contentPaddingWithoutLabel-a9UjIt4", "outlinedTextFieldColors", "textColor", "containerColor", "focusedBorderColor", "unfocusedBorderColor", "disabledBorderColor", "errorBorderColor", "placeholderColor", "outlinedTextFieldColors-eS1Emto", "(JJJJJLandroidx/compose/foundation/text/selection/TextSelectionColors;JJJJJJJJJJJJJJJJJJJJJJJJJJJJJJLandroidx/compose/runtime/Composer;IIIIII)Landroidx/compose/material3/TextFieldColors;", "outlinedTextFieldColors-M37tBTI", "(JJJJJJJJLandroidx/compose/foundation/text/selection/TextSelectionColors;JJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJLandroidx/compose/runtime/Composer;IIIIIII)Landroidx/compose/material3/TextFieldColors;", "outlinedTextFieldPadding", "outlinedTextFieldPadding-a9UjIt4", "supportingTextPadding", "supportingTextPadding-a9UjIt4$material3_release", "textFieldColors", "textFieldColors-eS1Emto", "textFieldColors-M37tBTI", "textFieldWithLabelPadding", "textFieldWithLabelPadding-a9UjIt4", "textFieldWithoutLabelPadding", "textFieldWithoutLabelPadding-a9UjIt4", "indicatorLine", "Landroidx/compose/ui/Modifier;", "focusedIndicatorLineThickness", "unfocusedIndicatorLineThickness", "indicatorLine-gv0btCI", "(Landroidx/compose/ui/Modifier;ZZLandroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/material3/TextFieldColors;FF)Landroidx/compose/ui/Modifier;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TextFieldDefaults {
    private static final float ColorUtils;
    private static final float FlutterError;
    private static final float ToggleMessageCompanion;
    private static final float WakelockPlusApiCompanion;
    public static final TextFieldDefaults ColorUtilsCompanion = new TextFieldDefaults();
    private static final float IsEnabledMessage = Dp.FlutterError(56.0f);
    private static final float IsEnabledMessageCompanion = Dp.FlutterError(280.0f);

    private TextFieldDefaults() {
    }

    public static Shape ColorUtilsCompanion(Composer composer) {
        composer.IsEnabledMessage(-1941327459);
        FilledTextFieldTokens filledTextFieldTokens = FilledTextFieldTokens.INSTANCE;
        Shape shapeColorUtilsCompanion = ShapesKt.ColorUtilsCompanion(FilledTextFieldTokens.IsEnabledMessage(), composer);
        composer.Messages_gKt();
        return shapeColorUtilsCompanion;
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void FlutterError(final boolean r17, final boolean r18, final androidx.compose.foundation.interaction.InteractionSource r19, final androidx.compose.material3.TextFieldColors r20, androidx.compose.ui.graphics.Shape r21, androidx.compose.runtime.Composer r22, final int r23, final int r24) {
        /*
            Method dump skipped, instruction units count: 395
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.TextFieldDefaults.FlutterError(boolean, boolean, androidx.compose.foundation.interaction.InteractionSource, androidx.compose.material3.TextFieldColors, androidx.compose.ui.graphics.Shape, androidx.compose.runtime.Composer, int, int):void");
    }

    public static /* synthetic */ PaddingValues IsEnabledMessageCompanion() {
        return PaddingKt.IsEnabledMessageCompanion(TextFieldImplKt.WakelockPlusApiCompanion(), TextFieldKt.IsEnabledMessage(), TextFieldImplKt.WakelockPlusApiCompanion(), TextFieldKt.IsEnabledMessage());
    }

    public static /* synthetic */ PaddingValues ColorUtils() {
        return PaddingKt.IsEnabledMessageCompanion(TextFieldImplKt.WakelockPlusApiCompanion(), TextFieldImplKt.WakelockPlusApiCompanion(), TextFieldImplKt.WakelockPlusApiCompanion(), TextFieldImplKt.WakelockPlusApiCompanion());
    }

    public static TextFieldColors IsEnabledMessage(Composer composer, int i) {
        composer.IsEnabledMessage(831731228);
        MaterialTheme materialTheme = MaterialTheme.INSTANCE;
        TextFieldColors textFieldColorsColorUtils = ColorUtils(MaterialTheme.FlutterError(composer), composer);
        composer.Messages_gKt();
        return textFieldColorsColorUtils;
    }

    public static TextFieldColors ColorUtils(long j, long j2, long j3, long j4, TextSelectionColors textSelectionColors, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, Composer composer, int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        composer.IsEnabledMessage(1513344955);
        Color.Companion companion = Color.INSTANCE;
        long jFlutterError = Color.Companion.FlutterError();
        Color.Companion companion2 = Color.INSTANCE;
        long jFlutterError2 = Color.Companion.FlutterError();
        Color.Companion companion3 = Color.INSTANCE;
        long jFlutterError3 = Color.Companion.FlutterError();
        Color.Companion companion4 = Color.INSTANCE;
        long jFlutterError4 = Color.Companion.FlutterError();
        Color.Companion companion5 = Color.INSTANCE;
        long jFlutterError5 = Color.Companion.FlutterError();
        Color.Companion companion6 = Color.INSTANCE;
        long jFlutterError6 = Color.Companion.FlutterError();
        Color.Companion companion7 = Color.INSTANCE;
        long jFlutterError7 = Color.Companion.FlutterError();
        Color.Companion companion8 = Color.INSTANCE;
        long jFlutterError8 = Color.Companion.FlutterError();
        Color.Companion companion9 = Color.INSTANCE;
        long jFlutterError9 = Color.Companion.FlutterError();
        Color.Companion companion10 = Color.INSTANCE;
        long jFlutterError10 = Color.Companion.FlutterError();
        Color.Companion companion11 = Color.INSTANCE;
        long jFlutterError11 = Color.Companion.FlutterError();
        Color.Companion companion12 = Color.INSTANCE;
        long jFlutterError12 = Color.Companion.FlutterError();
        Color.Companion companion13 = Color.INSTANCE;
        long jFlutterError13 = Color.Companion.FlutterError();
        Color.Companion companion14 = Color.INSTANCE;
        long jFlutterError14 = Color.Companion.FlutterError();
        Color.Companion companion15 = Color.INSTANCE;
        long jFlutterError15 = Color.Companion.FlutterError();
        Color.Companion companion16 = Color.INSTANCE;
        long jFlutterError16 = Color.Companion.FlutterError();
        Color.Companion companion17 = Color.INSTANCE;
        long jFlutterError17 = Color.Companion.FlutterError();
        Color.Companion companion18 = Color.INSTANCE;
        long jFlutterError18 = Color.Companion.FlutterError();
        Color.Companion companion19 = Color.INSTANCE;
        long jFlutterError19 = Color.Companion.FlutterError();
        Color.Companion companion20 = Color.INSTANCE;
        long jFlutterError20 = Color.Companion.FlutterError();
        Color.Companion companion21 = Color.INSTANCE;
        long jFlutterError21 = Color.Companion.FlutterError();
        Color.Companion companion22 = Color.INSTANCE;
        long jFlutterError22 = Color.Companion.FlutterError();
        Color.Companion companion23 = Color.INSTANCE;
        long jFlutterError23 = Color.Companion.FlutterError();
        Color.Companion companion24 = Color.INSTANCE;
        long jFlutterError24 = Color.Companion.FlutterError();
        Color.Companion companion25 = Color.INSTANCE;
        long jFlutterError25 = Color.Companion.FlutterError();
        Color.Companion companion26 = Color.INSTANCE;
        long jFlutterError26 = Color.Companion.FlutterError();
        Color.Companion companion27 = Color.INSTANCE;
        long jFlutterError27 = Color.Companion.FlutterError();
        Color.Companion companion28 = Color.INSTANCE;
        long jFlutterError28 = Color.Companion.FlutterError();
        Color.Companion companion29 = Color.INSTANCE;
        long jFlutterError29 = Color.Companion.FlutterError();
        MaterialTheme materialTheme = MaterialTheme.INSTANCE;
        TextFieldColors textFieldColorsColorUtilsCompanion = ColorUtils(MaterialTheme.FlutterError(composer), composer).ColorUtilsCompanion(j, j2, j3, jFlutterError, jFlutterError2, jFlutterError3, jFlutterError4, jFlutterError5, j4, jFlutterError6, textSelectionColors, jFlutterError7, jFlutterError8, jFlutterError9, jFlutterError10, j5, j6, j7, jFlutterError11, j8, j9, j10, jFlutterError12, jFlutterError13, jFlutterError14, jFlutterError15, jFlutterError16, j11, j12, j13, jFlutterError17, jFlutterError18, jFlutterError19, jFlutterError20, jFlutterError21, jFlutterError22, jFlutterError23, jFlutterError24, jFlutterError25, jFlutterError26, jFlutterError27, jFlutterError28, jFlutterError29);
        composer.Messages_gKt();
        return textFieldColorsColorUtilsCompanion;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:269:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0122  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void FlutterError(final java.lang.String r42, final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r43, final boolean r44, final boolean r45, final androidx.compose.ui.text.input.VisualTransformation r46, final androidx.compose.foundation.interaction.InteractionSource r47, boolean r48, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r49, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r50, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r51, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r52, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r53, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r54, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r55, androidx.compose.ui.graphics.Shape r56, androidx.compose.material3.TextFieldColors r57, androidx.compose.foundation.layout.PaddingValues r58, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r59, androidx.compose.runtime.Composer r60, final int r61, final int r62, final int r63) {
        /*
            Method dump skipped, instruction units count: 1069
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.TextFieldDefaults.FlutterError(java.lang.String, kotlin.jvm.functions.Function2, boolean, boolean, androidx.compose.ui.text.input.VisualTransformation, androidx.compose.foundation.interaction.InteractionSource, boolean, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.ui.graphics.Shape, androidx.compose.material3.TextFieldColors, androidx.compose.foundation.layout.PaddingValues, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int, int):void");
    }

    static {
        float fFlutterError = Dp.FlutterError(1.0f);
        WakelockPlusApiCompanion = fFlutterError;
        float fFlutterError2 = Dp.FlutterError(2.0f);
        ColorUtils = fFlutterError2;
        ToggleMessageCompanion = fFlutterError;
        FlutterError = fFlutterError2;
    }

    private static TextFieldColors ColorUtils(ColorScheme colorScheme, Composer composer) {
        composer.IsEnabledMessage(1341970309);
        TextFieldColors textFieldColors = colorScheme.IPostMessageServiceDefault;
        if (textFieldColors == null) {
            FilledTextFieldTokens filledTextFieldTokens = FilledTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilledTextFieldTokens.ICustomTabsCallback());
            FilledTextFieldTokens filledTextFieldTokens2 = FilledTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion2 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilledTextFieldTokens.ICustomTabsCallbackStubProxy());
            FilledTextFieldTokens filledTextFieldTokens3 = FilledTextFieldTokens.INSTANCE;
            long jFlutterError = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilledTextFieldTokens.ToggleMessageCompanion()), 0.38f);
            FilledTextFieldTokens filledTextFieldTokens4 = FilledTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion3 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilledTextFieldTokens.WakelockPlusApiCompanionExternalSyntheticLambda0());
            FilledTextFieldTokens filledTextFieldTokens5 = FilledTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion4 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilledTextFieldTokens.ColorUtilsCompanion());
            FilledTextFieldTokens filledTextFieldTokens6 = FilledTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion5 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilledTextFieldTokens.ColorUtilsCompanion());
            FilledTextFieldTokens filledTextFieldTokens7 = FilledTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion6 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilledTextFieldTokens.ColorUtilsCompanion());
            FilledTextFieldTokens filledTextFieldTokens8 = FilledTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion7 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilledTextFieldTokens.ColorUtilsCompanion());
            FilledTextFieldTokens filledTextFieldTokens9 = FilledTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion8 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilledTextFieldTokens.ColorUtils());
            FilledTextFieldTokens filledTextFieldTokens10 = FilledTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion9 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilledTextFieldTokens.WakelockPlusApiCompanioncodec2());
            TextSelectionColors textSelectionColors = (TextSelectionColors) composer.IsEnabledMessage((CompositionLocal) TextSelectionColorsKt.ColorUtils());
            FilledTextFieldTokens filledTextFieldTokens11 = FilledTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion10 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilledTextFieldTokens.CoroutineDebuggingKt());
            FilledTextFieldTokens filledTextFieldTokens12 = FilledTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion11 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilledTextFieldTokens.IsEnabledMessageCompanion());
            FilledTextFieldTokens filledTextFieldTokens13 = FilledTextFieldTokens.INSTANCE;
            long jFlutterError2 = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilledTextFieldTokens.FlutterError()), 0.38f);
            FilledTextFieldTokens filledTextFieldTokens14 = FilledTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion12 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilledTextFieldTokens.WakelockPlusApiCodec());
            FilledTextFieldTokens filledTextFieldTokens15 = FilledTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion13 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilledTextFieldTokens.ICustomTabsServiceDefault());
            FilledTextFieldTokens filledTextFieldTokens16 = FilledTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion14 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilledTextFieldTokens.ICustomTabsServiceStubProxy());
            FilledTextFieldTokens filledTextFieldTokens17 = FilledTextFieldTokens.INSTANCE;
            long jFlutterError3 = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilledTextFieldTokens.WakelockPlusApiCompanion()), 0.38f);
            FilledTextFieldTokens filledTextFieldTokens18 = FilledTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion15 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilledTextFieldTokens.WakelockPlusApiCompanionExternalSyntheticLambda1());
            FilledTextFieldTokens filledTextFieldTokens19 = FilledTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion16 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilledTextFieldTokens.ICustomTabsCallback_Parcel());
            FilledTextFieldTokens filledTextFieldTokens20 = FilledTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion17 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilledTextFieldTokens.IEngagementSignalsCallback_Parcel());
            FilledTextFieldTokens filledTextFieldTokens21 = FilledTextFieldTokens.INSTANCE;
            long jFlutterError4 = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilledTextFieldTokens.Messages_gKt()), 0.38f);
            FilledTextFieldTokens filledTextFieldTokens22 = FilledTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion18 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilledTextFieldTokens.ICustomTabsCallbackDefault());
            FilledTextFieldTokens filledTextFieldTokens23 = FilledTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion19 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilledTextFieldTokens._BOUNDARY());
            FilledTextFieldTokens filledTextFieldTokens24 = FilledTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion20 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilledTextFieldTokens.IEngagementSignalsCallback());
            FilledTextFieldTokens filledTextFieldTokens25 = FilledTextFieldTokens.INSTANCE;
            long jFlutterError5 = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilledTextFieldTokens.ToggleMessage()), 0.38f);
            FilledTextFieldTokens filledTextFieldTokens26 = FilledTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion21 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilledTextFieldTokens.ArtificialStackFrames());
            FilledTextFieldTokens filledTextFieldTokens27 = FilledTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion22 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilledTextFieldTokens.ICustomTabsService());
            FilledTextFieldTokens filledTextFieldTokens28 = FilledTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion23 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilledTextFieldTokens.ICustomTabsService());
            FilledTextFieldTokens filledTextFieldTokens29 = FilledTextFieldTokens.INSTANCE;
            long jFlutterError6 = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilledTextFieldTokens.ToggleMessageCompanion()), 0.38f);
            FilledTextFieldTokens filledTextFieldTokens30 = FilledTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion24 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilledTextFieldTokens.ICustomTabsService());
            FilledTextFieldTokens filledTextFieldTokens31 = FilledTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion25 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilledTextFieldTokens.ICustomTabsCallbackStub());
            FilledTextFieldTokens filledTextFieldTokens32 = FilledTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion26 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilledTextFieldTokens.IEngagementSignalsCallbackDefault());
            FilledTextFieldTokens filledTextFieldTokens33 = FilledTextFieldTokens.INSTANCE;
            long jFlutterError7 = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilledTextFieldTokens.WakelockPlusApi()), 0.38f);
            FilledTextFieldTokens filledTextFieldTokens34 = FilledTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion27 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilledTextFieldTokens._CREATION());
            FilledTextFieldTokens filledTextFieldTokens35 = FilledTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion28 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilledTextFieldTokens.ICustomTabsService_Parcel());
            FilledTextFieldTokens filledTextFieldTokens36 = FilledTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion29 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilledTextFieldTokens.ICustomTabsService_Parcel());
            FilledTextFieldTokens filledTextFieldTokens37 = FilledTextFieldTokens.INSTANCE;
            long jFlutterError8 = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilledTextFieldTokens.ICustomTabsService_Parcel()), 0.38f);
            FilledTextFieldTokens filledTextFieldTokens38 = FilledTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion30 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilledTextFieldTokens.ICustomTabsService_Parcel());
            FilledTextFieldTokens filledTextFieldTokens39 = FilledTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion31 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilledTextFieldTokens.ICustomTabsServiceStub());
            FilledTextFieldTokens filledTextFieldTokens40 = FilledTextFieldTokens.INSTANCE;
            long jColorUtilsCompanion32 = ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilledTextFieldTokens.ICustomTabsServiceStub());
            FilledTextFieldTokens filledTextFieldTokens41 = FilledTextFieldTokens.INSTANCE;
            long jFlutterError9 = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilledTextFieldTokens.ICustomTabsServiceStub()), 0.38f);
            FilledTextFieldTokens filledTextFieldTokens42 = FilledTextFieldTokens.INSTANCE;
            textFieldColors = new TextFieldColors(jColorUtilsCompanion, jColorUtilsCompanion2, jFlutterError, jColorUtilsCompanion3, jColorUtilsCompanion4, jColorUtilsCompanion5, jColorUtilsCompanion6, jColorUtilsCompanion7, jColorUtilsCompanion8, jColorUtilsCompanion9, textSelectionColors, jColorUtilsCompanion10, jColorUtilsCompanion11, jFlutterError2, jColorUtilsCompanion12, jColorUtilsCompanion13, jColorUtilsCompanion14, jFlutterError3, jColorUtilsCompanion15, jColorUtilsCompanion16, jColorUtilsCompanion17, jFlutterError4, jColorUtilsCompanion18, jColorUtilsCompanion19, jColorUtilsCompanion20, jFlutterError5, jColorUtilsCompanion21, jColorUtilsCompanion22, jColorUtilsCompanion23, jFlutterError6, jColorUtilsCompanion24, jColorUtilsCompanion25, jColorUtilsCompanion26, jFlutterError7, jColorUtilsCompanion27, jColorUtilsCompanion28, jColorUtilsCompanion29, jFlutterError8, jColorUtilsCompanion30, jColorUtilsCompanion31, jColorUtilsCompanion32, jFlutterError9, ColorSchemeKt.ColorUtilsCompanion(colorScheme, FilledTextFieldTokens.ICustomTabsServiceStub()), null);
            colorScheme.IPostMessageServiceDefault = textFieldColors;
        }
        composer.Messages_gKt();
        return textFieldColors;
    }

    public static float IsEnabledMessage() {
        return IsEnabledMessageCompanion;
    }

    public static float ColorUtilsCompanion() {
        return IsEnabledMessage;
    }
}
