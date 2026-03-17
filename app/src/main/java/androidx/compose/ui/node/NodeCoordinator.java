package androidx.compose.ui.node;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.MutableRect;
import androidx.compose.ui.geometry.MutableRectKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.CompositingStrategy;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.GraphicsLayerScopeKt;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.graphics.Paint;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.TransformOrigin;
import androidx.compose.ui.layout.AlignmentLine;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.layout.LookaheadLayoutCoordinates;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import io.ktor.http.ContentDisposition;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0098\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b#\b \u0018\u0000 \u0092\u00022\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0004\u0092\u0002\u0093\u0002B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J$\u0010\u0089\u0001\u001a\u00020\u001d2\u0007\u0010\u008a\u0001\u001a\u00020\u00002\u0007\u0010\u008b\u0001\u001a\u00020\u000b2\u0007\u0010\u008c\u0001\u001a\u00020#H\u0002J)\u0010\u0089\u0001\u001a\u00030\u008d\u00012\u0007\u0010\u008a\u0001\u001a\u00020\u00002\b\u0010\u008e\u0001\u001a\u00030\u008d\u0001H\u0002ø\u0001\u0000¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u001d\u0010\u0091\u0001\u001a\u00020T2\u0006\u0010S\u001a\u00020TH\u0004ø\u0001\u0000¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J'\u0010\u0094\u0001\u001a\u00020\u00172\b\u0010\u0095\u0001\u001a\u00030\u008d\u00012\u0006\u0010S\u001a\u00020TH\u0004ø\u0001\u0000¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J\u0010\u0010\u0098\u0001\u001a\u00020\u001d2\u0007\u0010\u0099\u0001\u001a\u00020\u001cJ\u001c\u0010\u009a\u0001\u001a\u00020\u001d2\u0007\u0010\u0099\u0001\u001a\u00020\u001c2\b\u0010\u009b\u0001\u001a\u00030\u009c\u0001H\u0004J\u0012\u0010\u009d\u0001\u001a\u00020\u001d2\u0007\u0010\u0099\u0001\u001a\u00020\u001cH\u0002J\t\u0010\u009e\u0001\u001a\u00020\u001dH&J\u0018\u0010\u009f\u0001\u001a\u00020\u00002\u0007\u0010 \u0001\u001a\u00020\u0000H\u0000¢\u0006\u0003\b¡\u0001J\u001f\u0010¢\u0001\u001a\u00030\u008d\u00012\u0007\u0010e\u001a\u00030\u008d\u0001H\u0016ø\u0001\u0000¢\u0006\u0006\b£\u0001\u0010\u0093\u0001J\u001b\u0010¤\u0001\u001a\u00020\u001d2\u0007\u0010¥\u0001\u001a\u00020\u000b2\u0007\u0010\u008c\u0001\u001a\u00020#H\u0002J#\u0010¦\u0001\u001a\u00020#2\f\u0010§\u0001\u001a\u0007\u0012\u0002\b\u00030¨\u0001H\u0002ø\u0001\u0000¢\u0006\u0006\b©\u0001\u0010ª\u0001J#\u0010«\u0001\u001a\u0004\u0018\u00010z2\f\u0010§\u0001\u001a\u0007\u0012\u0002\b\u00030¨\u0001ø\u0001\u0000¢\u0006\u0006\b¬\u0001\u0010\u00ad\u0001J\u0014\u0010®\u0001\u001a\u0004\u0018\u00010z2\u0007\u0010¯\u0001\u001a\u00020#H\u0002JC\u0010°\u0001\u001a\u00020\u001d2\b\u0010±\u0001\u001a\u00030²\u00012\b\u0010\u0095\u0001\u001a\u00030\u008d\u00012\b\u0010³\u0001\u001a\u00030´\u00012\u0007\u0010µ\u0001\u001a\u00020#2\u0007\u0010¶\u0001\u001a\u00020#ø\u0001\u0000¢\u0006\u0006\b·\u0001\u0010¸\u0001JE\u0010¹\u0001\u001a\u00020\u001d2\b\u0010±\u0001\u001a\u00030²\u00012\b\u0010\u0095\u0001\u001a\u00030\u008d\u00012\b\u0010³\u0001\u001a\u00030´\u00012\u0007\u0010µ\u0001\u001a\u00020#2\u0007\u0010¶\u0001\u001a\u00020#H\u0016ø\u0001\u0000¢\u0006\u0006\bº\u0001\u0010¸\u0001J\t\u0010»\u0001\u001a\u00020\u001dH\u0016J\u001f\u0010¼\u0001\u001a\u00020#2\b\u0010\u0095\u0001\u001a\u00030\u008d\u0001H\u0004ø\u0001\u0000¢\u0006\u0006\b½\u0001\u0010¾\u0001J\u0007\u0010¿\u0001\u001a\u00020#J\u001c\u0010À\u0001\u001a\u00030Á\u00012\u0007\u0010Â\u0001\u001a\u00020\u00032\u0007\u0010\u008c\u0001\u001a\u00020#H\u0016J)\u0010Ã\u0001\u001a\u00030\u008d\u00012\u0007\u0010Â\u0001\u001a\u00020\u00032\b\u0010Ä\u0001\u001a\u00030\u008d\u0001H\u0016ø\u0001\u0000¢\u0006\u0006\bÅ\u0001\u0010Æ\u0001J \u0010Ç\u0001\u001a\u00030\u008d\u00012\b\u0010È\u0001\u001a\u00030\u008d\u0001H\u0016ø\u0001\u0000¢\u0006\u0006\bÉ\u0001\u0010\u0093\u0001J \u0010Ê\u0001\u001a\u00030\u008d\u00012\b\u0010È\u0001\u001a\u00030\u008d\u0001H\u0016ø\u0001\u0000¢\u0006\u0006\bË\u0001\u0010\u0093\u0001J \u0010Ì\u0001\u001a\u00030\u008d\u00012\b\u0010\u0095\u0001\u001a\u00030\u008d\u0001H\u0002ø\u0001\u0000¢\u0006\u0006\bÍ\u0001\u0010\u0093\u0001J\u000f\u0010Î\u0001\u001a\u00020\u001dH\u0000¢\u0006\u0003\bÏ\u0001J\t\u0010Ð\u0001\u001a\u00020\u001dH\u0016J\u0007\u0010Ñ\u0001\u001a\u00020\u001dJ\u001b\u0010Ò\u0001\u001a\u00020\u001d2\u0007\u0010Ó\u0001\u001a\u00020Y2\u0007\u0010Ô\u0001\u001a\u00020YH\u0014J\u0007\u0010Õ\u0001\u001a\u00020\u001dJ\u0007\u0010Ö\u0001\u001a\u00020\u001dJ\u0007\u0010×\u0001\u001a\u00020\u001dJ\u0012\u0010Ø\u0001\u001a\u00020\u001d2\u0007\u0010\u0099\u0001\u001a\u00020\u001cH\u0016J2\u0010Ù\u0001\u001a\u00030Ú\u00012\u0007\u0010Û\u0001\u001a\u0002002\u0010\b\u0004\u0010Ü\u0001\u001a\t\u0012\u0005\u0012\u00030Ú\u00010'H\u0084\bø\u0001\u0000¢\u0006\u0006\bÝ\u0001\u0010Þ\u0001JA\u0010ß\u0001\u001a\u00020\u001d2\u0006\u0010e\u001a\u00020d2\u0007\u0010\u0085\u0001\u001a\u00020\u00172\u0019\u00109\u001a\u0015\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001b¢\u0006\u0002\b8H\u0014ø\u0001\u0000¢\u0006\u0006\bà\u0001\u0010á\u0001JA\u0010â\u0001\u001a\u00020\u001d2\u0006\u0010e\u001a\u00020d2\u0007\u0010\u0085\u0001\u001a\u00020\u00172\u0019\u00109\u001a\u0015\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001b¢\u0006\u0002\b8H\u0002ø\u0001\u0000¢\u0006\u0006\bã\u0001\u0010á\u0001J?\u0010ä\u0001\u001a\u00020\u001d2\u0006\u0010e\u001a\u00020d2\u0007\u0010\u0085\u0001\u001a\u00020\u00172\u0019\u00109\u001a\u0015\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001b¢\u0006\u0002\b8ø\u0001\u0000¢\u0006\u0006\bå\u0001\u0010á\u0001J,\u0010æ\u0001\u001a\u00020\u001d2\u0007\u0010¥\u0001\u001a\u00020\u000b2\u0007\u0010\u008c\u0001\u001a\u00020#2\t\b\u0002\u0010ç\u0001\u001a\u00020#H\u0000¢\u0006\u0003\bè\u0001J\u000f\u0010é\u0001\u001a\u00020\u001dH\u0010¢\u0006\u0003\bê\u0001J\u0007\u0010ë\u0001\u001a\u00020#J\u001f\u0010ì\u0001\u001a\u00030\u008d\u00012\u0007\u0010e\u001a\u00030\u008d\u0001H\u0016ø\u0001\u0000¢\u0006\u0006\bí\u0001\u0010\u0093\u0001J\b\u0010î\u0001\u001a\u00030Á\u0001J(\u0010ï\u0001\u001a\u00020\u001d2\u0007\u0010Â\u0001\u001a\u00020\u00032\b\u0010ð\u0001\u001a\u00030ñ\u0001H\u0016ø\u0001\u0000¢\u0006\u0006\bò\u0001\u0010ó\u0001J(\u0010ô\u0001\u001a\u00020\u001d2\u0007\u0010\u008a\u0001\u001a\u00020\u00002\b\u0010ð\u0001\u001a\u00030ñ\u0001H\u0002ø\u0001\u0000¢\u0006\u0006\bõ\u0001\u0010ö\u0001J(\u0010÷\u0001\u001a\u00020\u001d2\u0007\u0010\u008a\u0001\u001a\u00020\u00002\b\u0010ð\u0001\u001a\u00030ñ\u0001H\u0002ø\u0001\u0000¢\u0006\u0006\bø\u0001\u0010ö\u0001J-\u0010ù\u0001\u001a\u00020\u001d2\u0019\u00109\u001a\u0015\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001b¢\u0006\u0002\b82\t\b\u0002\u0010ú\u0001\u001a\u00020#J\u0014\u0010û\u0001\u001a\u00020\u001d2\t\b\u0002\u0010ü\u0001\u001a\u00020#H\u0002JF\u0010ý\u0001\u001a\u00020\u001d\"\u0007\b\u0000\u0010þ\u0001\u0018\u00012\u000f\u0010§\u0001\u001a\n\u0012\u0005\u0012\u0003Hþ\u00010¨\u00012\u0014\u0010Ü\u0001\u001a\u000f\u0012\u0005\u0012\u0003Hþ\u0001\u0012\u0004\u0012\u00020\u001d0\u001bH\u0086\bø\u0001\u0000¢\u0006\u0006\bÿ\u0001\u0010\u0080\u0002J1\u0010ý\u0001\u001a\u00020\u001d2\u0007\u0010\u0081\u0002\u001a\u00020Y2\u0007\u0010¯\u0001\u001a\u00020#2\u0013\u0010Ü\u0001\u001a\u000e\u0012\u0004\u0012\u00020z\u0012\u0004\u0012\u00020\u001d0\u001bH\u0086\bJ \u0010\u0082\u0002\u001a\u00030\u008d\u00012\b\u0010\u0083\u0002\u001a\u00030\u008d\u0001H\u0016ø\u0001\u0000¢\u0006\u0006\b\u0084\u0002\u0010\u0093\u0001J(\u0010\u0085\u0002\u001a\u00020\u001d2\u0007\u0010\u0099\u0001\u001a\u00020\u001c2\u0013\u0010Ü\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001bH\u0084\bJ\u001f\u0010\u0086\u0002\u001a\u00020#2\b\u0010\u0095\u0001\u001a\u00030\u008d\u0001H\u0004ø\u0001\u0000¢\u0006\u0006\b\u0087\u0002\u0010¾\u0001JK\u0010\u0088\u0002\u001a\u00020\u001d*\u0004\u0018\u00010z2\b\u0010±\u0001\u001a\u00030²\u00012\b\u0010\u0095\u0001\u001a\u00030\u008d\u00012\b\u0010³\u0001\u001a\u00030´\u00012\u0007\u0010µ\u0001\u001a\u00020#2\u0007\u0010¶\u0001\u001a\u00020#H\u0002ø\u0001\u0000¢\u0006\u0006\b\u0089\u0002\u0010\u008a\u0002JT\u0010\u008b\u0002\u001a\u00020\u001d*\u0004\u0018\u00010z2\b\u0010±\u0001\u001a\u00030²\u00012\b\u0010\u0095\u0001\u001a\u00030\u008d\u00012\b\u0010³\u0001\u001a\u00030´\u00012\u0007\u0010µ\u0001\u001a\u00020#2\u0007\u0010¶\u0001\u001a\u00020#2\u0007\u0010\u008c\u0002\u001a\u00020\u0017H\u0002ø\u0001\u0000¢\u0006\u0006\b\u008d\u0002\u0010\u008e\u0002JT\u0010\u008f\u0002\u001a\u00020\u001d*\u0004\u0018\u00010z2\b\u0010±\u0001\u001a\u00030²\u00012\b\u0010\u0095\u0001\u001a\u00030\u008d\u00012\b\u0010³\u0001\u001a\u00030´\u00012\u0007\u0010µ\u0001\u001a\u00020#2\u0007\u0010¶\u0001\u001a\u00020#2\u0007\u0010\u008c\u0002\u001a\u00020\u0017H\u0002ø\u0001\u0000¢\u0006\u0006\b\u0090\u0002\u0010\u008e\u0002J\r\u0010\u0091\u0002\u001a\u00020\u0000*\u00020\u0003H\u0002R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u00018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R \u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001bX\u0082\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u0019R\u0014\u0010\"\u001a\u00020#8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0014\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001d0'X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010(\u001a\u00020#8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010%R\u000e\u0010)\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010*\u001a\u00020#8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u0010%R\u000e\u0010+\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010-\u001a\u00020#2\u0006\u0010,\u001a\u00020#@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b.\u0010%R\u001a\u0010/\u001a\u0002008@X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b1\u00102R\"\u00104\u001a\u0004\u0018\u0001032\b\u0010,\u001a\u0004\u0018\u000103@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b5\u00106RD\u00109\u001a\u0015\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001b¢\u0006\u0002\b82\u0019\u0010,\u001a\u0015\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001b¢\u0006\u0002\b8@BX\u0084\u000e¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u000e\u0010<\u001a\u00020=X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020?X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010@\u001a\u0004\u0018\u00010AX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010B\u001a\u00020?8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bC\u0010DR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bE\u0010FR&\u0010H\u001a\u0004\u0018\u00010G2\b\u0010,\u001a\u0004\u0018\u00010G@dX¦\u000e¢\u0006\f\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR$\u0010N\u001a\u00020\t2\u0006\u0010M\u001a\u00020\t8P@PX\u0090\u000e¢\u0006\f\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\u0017\u0010S\u001a\u00020T8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bU\u00102R\u001c\u0010V\u001a\u0010\u0012\u0004\u0012\u00020X\u0012\u0004\u0012\u00020Y\u0018\u00010WX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010Z\u001a\u0004\u0018\u00010\u00018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b[\u0010\u0012R\u0013\u0010\\\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b]\u0010\u0015R\u0016\u0010^\u001a\u0004\u0018\u00010_8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b`\u0010aR\u0013\u0010b\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\bc\u0010\u0015R,\u0010e\u001a\u00020d2\u0006\u0010,\u001a\u00020d@TX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010i\u001a\u0004\bf\u00102\"\u0004\bg\u0010hR\u001a\u0010j\u001a\b\u0012\u0004\u0012\u00020X0k8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bl\u0010mR\u0014\u0010n\u001a\u00020\u000b8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\bo\u0010pR\u000e\u0010q\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010r\u001a\u00020s8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bt\u00102R\u0014\u0010u\u001a\u00020v8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bw\u0010xR\u0012\u0010y\u001a\u00020zX¦\u0004¢\u0006\u0006\u001a\u0004\b{\u0010|R\u001e\u0010}\u001a\u0004\u0018\u00010\u0000X\u0080\u000e¢\u0006\u0010\n\u0000\u001a\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R \u0010\u0082\u0001\u001a\u0004\u0018\u00010\u0000X\u0080\u000e¢\u0006\u0011\n\u0000\u001a\u0005\b\u0083\u0001\u0010\u007f\"\u0006\b\u0084\u0001\u0010\u0081\u0001R(\u0010\u0085\u0001\u001a\u00020\u00172\u0006\u0010,\u001a\u00020\u0017@DX\u0086\u000e¢\u0006\u0011\n\u0000\u001a\u0005\b\u0086\u0001\u0010\u0019\"\u0006\b\u0087\u0001\u0010\u0088\u0001\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0094\u0002"}, d2 = {"Landroidx/compose/ui/node/NodeCoordinator;", "Landroidx/compose/ui/node/LookaheadCapablePlaceable;", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/layout/LayoutCoordinates;", "Landroidx/compose/ui/node/OwnerScope;", "layoutNode", "Landroidx/compose/ui/node/LayoutNode;", "(Landroidx/compose/ui/node/LayoutNode;)V", "_measureResult", "Landroidx/compose/ui/layout/MeasureResult;", "_rectCache", "Landroidx/compose/ui/geometry/MutableRect;", "alignmentLinesOwner", "Landroidx/compose/ui/node/AlignmentLinesOwner;", "getAlignmentLinesOwner", "()Landroidx/compose/ui/node/AlignmentLinesOwner;", "child", "getChild", "()Landroidx/compose/ui/node/LookaheadCapablePlaceable;", "coordinates", "getCoordinates", "()Landroidx/compose/ui/layout/LayoutCoordinates;", "density", "", "getDensity", "()F", "drawBlock", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/Canvas;", "", "getDrawBlock$annotations", "()V", "fontScale", "getFontScale", "hasMeasureResult", "", "getHasMeasureResult", "()Z", "invalidateParentLayer", "Lkotlin/Function0;", "isAttached", "isClipping", "isValidOwnerScope", "lastLayerAlpha", "<set-?>", "lastLayerDrawingWasSkipped", "getLastLayerDrawingWasSkipped$ui_release", "lastMeasurementConstraints", "Landroidx/compose/ui/unit/Constraints;", "getLastMeasurementConstraints-msEJaDk$ui_release", "()J", "Landroidx/compose/ui/node/OwnedLayer;", "layer", "getLayer", "()Landroidx/compose/ui/node/OwnedLayer;", "Landroidx/compose/ui/graphics/GraphicsLayerScope;", "Lkotlin/ExtensionFunctionType;", "layerBlock", "getLayerBlock", "()Lkotlin/jvm/functions/Function1;", "layerDensity", "Landroidx/compose/ui/unit/Density;", "layerLayoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "layerPositionalProperties", "Landroidx/compose/ui/node/LayerPositionalProperties;", "layoutDirection", "getLayoutDirection", "()Landroidx/compose/ui/unit/LayoutDirection;", "getLayoutNode", "()Landroidx/compose/ui/node/LayoutNode;", "Landroidx/compose/ui/node/LookaheadDelegate;", "lookaheadDelegate", "getLookaheadDelegate", "()Landroidx/compose/ui/node/LookaheadDelegate;", "setLookaheadDelegate", "(Landroidx/compose/ui/node/LookaheadDelegate;)V", "value", "measureResult", "getMeasureResult$ui_release", "()Landroidx/compose/ui/layout/MeasureResult;", "setMeasureResult$ui_release", "(Landroidx/compose/ui/layout/MeasureResult;)V", "minimumTouchTargetSize", "Landroidx/compose/ui/geometry/Size;", "getMinimumTouchTargetSize-NH-jbRc", "oldAlignmentLines", "", "Landroidx/compose/ui/layout/AlignmentLine;", "", "parent", "getParent", "parentCoordinates", "getParentCoordinates", "parentData", "", "getParentData", "()Ljava/lang/Object;", "parentLayoutCoordinates", "getParentLayoutCoordinates", "Landroidx/compose/ui/unit/IntOffset;", "position", "getPosition-nOcc-ac", "setPosition--gyyYBs", "(J)V", "J", "providedAlignmentLines", "", "getProvidedAlignmentLines", "()Ljava/util/Set;", "rectCache", "getRectCache", "()Landroidx/compose/ui/geometry/MutableRect;", "released", ContentDisposition.Parameters.Size, "Landroidx/compose/ui/unit/IntSize;", "getSize-YbymL2g", "snapshotObserver", "Landroidx/compose/ui/node/OwnerSnapshotObserver;", "getSnapshotObserver", "()Landroidx/compose/ui/node/OwnerSnapshotObserver;", "tail", "Landroidx/compose/ui/Modifier$Node;", "getTail", "()Landroidx/compose/ui/Modifier$Node;", "wrapped", "getWrapped$ui_release", "()Landroidx/compose/ui/node/NodeCoordinator;", "setWrapped$ui_release", "(Landroidx/compose/ui/node/NodeCoordinator;)V", "wrappedBy", "getWrappedBy$ui_release", "setWrappedBy$ui_release", "zIndex", "getZIndex", "setZIndex", "(F)V", "ancestorToLocal", "ancestor", "rect", "clipBounds", "Landroidx/compose/ui/geometry/Offset;", "offset", "ancestorToLocal-R5De75A", "(Landroidx/compose/ui/node/NodeCoordinator;J)J", "calculateMinimumTouchTargetPadding", "calculateMinimumTouchTargetPadding-E7KxVPU", "(J)J", "distanceInMinimumTouchTarget", "pointerPosition", "distanceInMinimumTouchTarget-tz77jQw", "(JJ)F", "draw", "canvas", "drawBorder", "paint", "Landroidx/compose/ui/graphics/Paint;", "drawContainedDrawModifiers", "ensureLookaheadDelegateCreated", "findCommonAncestor", "other", "findCommonAncestor$ui_release", "fromParentPosition", "fromParentPosition-MK-Hz9U", "fromParentRect", "bounds", "hasNode", "type", "Landroidx/compose/ui/node/NodeKind;", "hasNode-H91voCI", "(I)Z", TtmlNode.TAG_HEAD, "head-H91voCI", "(I)Landroidx/compose/ui/Modifier$Node;", "headNode", "includeTail", "hitTest", "hitTestSource", "Landroidx/compose/ui/node/NodeCoordinator$HitTestSource;", "hitTestResult", "Landroidx/compose/ui/node/HitTestResult;", "isTouchEvent", "isInLayer", "hitTest-YqVAtuI", "(Landroidx/compose/ui/node/NodeCoordinator$HitTestSource;JLandroidx/compose/ui/node/HitTestResult;ZZ)V", "hitTestChild", "hitTestChild-YqVAtuI", "invalidateLayer", "isPointerInBounds", "isPointerInBounds-k-4lQ0M", "(J)Z", "isTransparent", "localBoundingBoxOf", "Landroidx/compose/ui/geometry/Rect;", "sourceCoordinates", "localPositionOf", "relativeToSource", "localPositionOf-R5De75A", "(Landroidx/compose/ui/layout/LayoutCoordinates;J)J", "localToRoot", "relativeToLocal", "localToRoot-MK-Hz9U", "localToWindow", "localToWindow-MK-Hz9U", "offsetFromEdge", "offsetFromEdge-MK-Hz9U", "onCoordinatesUsed", "onCoordinatesUsed$ui_release", "onLayoutModifierNodeChanged", "onLayoutNodeAttach", "onMeasureResultChanged", "width", "height", "onMeasured", "onPlaced", "onRelease", "performDraw", "performingMeasure", "Landroidx/compose/ui/layout/Placeable;", "constraints", "block", "performingMeasure-K40F9xA", "(JLkotlin/jvm/functions/Function0;)Landroidx/compose/ui/layout/Placeable;", "placeAt", "placeAt-f8xVGno", "(JFLkotlin/jvm/functions/Function1;)V", "placeSelf", "placeSelf-f8xVGno", "placeSelfApparentToRealOffset", "placeSelfApparentToRealOffset-f8xVGno", "rectInParent", "clipToMinimumTouchTargetSize", "rectInParent$ui_release", "replace", "replace$ui_release", "shouldSharePointerInputWithSiblings", "toParentPosition", "toParentPosition-MK-Hz9U", "touchBoundsInRoot", "transformFrom", "matrix", "Landroidx/compose/ui/graphics/Matrix;", "transformFrom-EL8BTi8", "(Landroidx/compose/ui/layout/LayoutCoordinates;[F)V", "transformFromAncestor", "transformFromAncestor-EL8BTi8", "(Landroidx/compose/ui/node/NodeCoordinator;[F)V", "transformToAncestor", "transformToAncestor-EL8BTi8", "updateLayerBlock", "forceUpdateLayerParameters", "updateLayerParameters", "invokeOnLayoutChange", "visitNodes", "T", "visitNodes-aLcG6gQ", "(ILkotlin/jvm/functions/Function1;)V", "mask", "windowToLocal", "relativeToWindow", "windowToLocal-MK-Hz9U", "withPositionTranslation", "withinLayerBounds", "withinLayerBounds-k-4lQ0M", "hit", "hit-1hIXUjU", "(Landroidx/compose/ui/Modifier$Node;Landroidx/compose/ui/node/NodeCoordinator$HitTestSource;JLandroidx/compose/ui/node/HitTestResult;ZZ)V", "hitNear", "distanceFromEdge", "hitNear-JHbHoSQ", "(Landroidx/compose/ui/Modifier$Node;Landroidx/compose/ui/node/NodeCoordinator$HitTestSource;JLandroidx/compose/ui/node/HitTestResult;ZZF)V", "speculativeHit", "speculativeHit-JHbHoSQ", "toCoordinator", "Companion", "HitTestSource", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class NodeCoordinator extends LookaheadCapablePlaceable implements Measurable, LayoutCoordinates, OwnerScope {
    protected Function1<? super GraphicsLayerScope, Unit> ArtificialStackFrames;
    private final Function1<Canvas, Unit> ICustomTabsCallbackStub;
    private MutableRect ICustomTabsCallbackStubProxy;
    private final Function0<Unit> ICustomTabsCallback_Parcel;
    private boolean ICustomTabsService;
    private Map<AlignmentLine, Integer> ICustomTabsServiceStub;
    private LayerPositionalProperties ICustomTabsServiceStubProxy;
    private final LayoutNode IEngagementSignalsCallback;
    private boolean IEngagementSignalsCallback_Parcel;
    public OwnedLayer Messages_gKt;
    MeasureResult ToggleMessage;
    boolean WakelockPlusApi;
    public NodeCoordinator WakelockPlusApiCodec;
    float WakelockPlusApiCompanionExternalSyntheticLambda0;
    public NodeCoordinator WakelockPlusApiCompanionExternalSyntheticLambda1;
    long WakelockPlusApiCompanioncodec2;
    public static final Companion ColorUtilsCompanion = new Companion(null);
    private static final Function1<NodeCoordinator, Unit> CoroutineDebuggingKt = new Function1<NodeCoordinator, Unit>() { // from class: androidx.compose.ui.node.NodeCoordinator$Companion$onCommitAffectingLayerParams$1
        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Unit invoke(NodeCoordinator nodeCoordinator) {
            ColorUtilsCompanion(nodeCoordinator);
            return Unit.INSTANCE;
        }

        public final void ColorUtilsCompanion(NodeCoordinator nodeCoordinator) {
            if (nodeCoordinator.WakelockPlusApiCompanionExternalSyntheticLambda0()) {
                LayerPositionalProperties layerPositionalProperties = nodeCoordinator.ICustomTabsServiceStubProxy;
                if (layerPositionalProperties == null) {
                    nodeCoordinator.ColorUtils(true);
                    return;
                }
                LayerPositionalProperties layerPositionalProperties2 = NodeCoordinator.ICustomTabsCallback;
                layerPositionalProperties2.IsEnabledMessageCompanion = layerPositionalProperties.IsEnabledMessageCompanion;
                layerPositionalProperties2.WakelockPlusApi = layerPositionalProperties.WakelockPlusApi;
                layerPositionalProperties2.WakelockPlusApiCompanion = layerPositionalProperties.WakelockPlusApiCompanion;
                layerPositionalProperties2.ToggleMessage = layerPositionalProperties.ToggleMessage;
                layerPositionalProperties2.ColorUtilsCompanion = layerPositionalProperties.ColorUtilsCompanion;
                layerPositionalProperties2.IsEnabledMessage = layerPositionalProperties.IsEnabledMessage;
                layerPositionalProperties2.FlutterError = layerPositionalProperties.FlutterError;
                layerPositionalProperties2.ColorUtils = layerPositionalProperties.ColorUtils;
                layerPositionalProperties2.ToggleMessageCompanion = layerPositionalProperties.ToggleMessageCompanion;
                nodeCoordinator.ColorUtils(true);
                LayerPositionalProperties layerPositionalProperties3 = NodeCoordinator.ICustomTabsCallback;
                if (layerPositionalProperties3.IsEnabledMessageCompanion == layerPositionalProperties.IsEnabledMessageCompanion && layerPositionalProperties3.WakelockPlusApi == layerPositionalProperties.WakelockPlusApi && layerPositionalProperties3.WakelockPlusApiCompanion == layerPositionalProperties.WakelockPlusApiCompanion && layerPositionalProperties3.ToggleMessage == layerPositionalProperties.ToggleMessage && layerPositionalProperties3.ColorUtilsCompanion == layerPositionalProperties.ColorUtilsCompanion && layerPositionalProperties3.IsEnabledMessage == layerPositionalProperties.IsEnabledMessage && layerPositionalProperties3.FlutterError == layerPositionalProperties.FlutterError && layerPositionalProperties3.ColorUtils == layerPositionalProperties.ColorUtils && TransformOrigin.IsEnabledMessageCompanion(layerPositionalProperties3.ToggleMessageCompanion, layerPositionalProperties.ToggleMessageCompanion)) {
                    return;
                }
                LayoutNode iEngagementSignalsCallback = nodeCoordinator.getIEngagementSignalsCallback();
                LayoutNodeLayoutDelegate iCustomTabsCallback = iEngagementSignalsCallback.getICustomTabsCallback();
                if (iCustomTabsCallback.ColorUtilsCompanion > 0) {
                    if (iCustomTabsCallback.IsEnabledMessageCompanion || iCustomTabsCallback.ColorUtils) {
                        LayoutNode.ColorUtils(iEngagementSignalsCallback);
                    }
                    iCustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().CoroutineDebuggingKt();
                }
                Owner owner = iEngagementSignalsCallback.IEngagementSignalsCallback;
                if (owner != null) {
                    owner.IsEnabledMessageCompanion(iEngagementSignalsCallback);
                }
            }
        }
    };
    private static final Function1<NodeCoordinator, Unit> ICustomTabsCallbackDefault = new Function1<NodeCoordinator, Unit>() { // from class: androidx.compose.ui.node.NodeCoordinator$Companion$onCommitAffectingLayer$1
        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Unit invoke(NodeCoordinator nodeCoordinator) {
            IsEnabledMessageCompanion(nodeCoordinator);
            return Unit.INSTANCE;
        }

        public final void IsEnabledMessageCompanion(NodeCoordinator nodeCoordinator) {
            OwnedLayer ownedLayer = nodeCoordinator.Messages_gKt;
            if (ownedLayer != null) {
                ownedLayer.invalidate();
            }
        }
    };
    private static final ReusableGraphicsLayerScope _CREATION = new ReusableGraphicsLayerScope();
    private static final LayerPositionalProperties ICustomTabsCallback = new LayerPositionalProperties();
    private static final float[] ICustomTabsServiceDefault = Matrix.IsEnabledMessage();
    private static final HitTestSource FlutterError = new HitTestSource() { // from class: androidx.compose.ui.node.NodeCoordinator$Companion$PointerInputSource$1
        @Override // androidx.compose.ui.node.NodeCoordinator.HitTestSource
        public final boolean IsEnabledMessage(LayoutNode p0) {
            return true;
        }

        @Override // androidx.compose.ui.node.NodeCoordinator.HitTestSource
        public final void IsEnabledMessage(LayoutNode p0, long p1, HitTestResult p2, boolean p3, boolean p4) {
            p0.FlutterError(p1, p2, p3, p4);
        }

        @Override // androidx.compose.ui.node.NodeCoordinator.HitTestSource
        public final int IsEnabledMessageCompanion() {
            return NodeKind.IsEnabledMessageCompanion(16);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r9v7 */
        @Override // androidx.compose.ui.node.NodeCoordinator.HitTestSource
        public final boolean FlutterError(Modifier.Node p0) {
            int iIsEnabledMessageCompanion = NodeKind.IsEnabledMessageCompanion(16);
            MutableVector mutableVector = null;
            while (true) {
                int i = 0;
                if (p0 == 0) {
                    return false;
                }
                if (p0 instanceof PointerInputModifierNode) {
                    if (((PointerInputModifierNode) p0).k_()) {
                        return true;
                    }
                } else if ((p0.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0 && (p0 instanceof DelegatingNode)) {
                    Modifier.Node isEnabledMessageCompanion = ((DelegatingNode) p0).IsEnabledMessage;
                    p0 = p0;
                    while (isEnabledMessageCompanion != null) {
                        if ((isEnabledMessageCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                            i++;
                            if (i == 1) {
                                p0 = isEnabledMessageCompanion;
                            } else {
                                if (mutableVector == null) {
                                    mutableVector = new MutableVector(new Modifier.Node[16]);
                                }
                                if (p0 != 0) {
                                    if (mutableVector != null) {
                                        mutableVector.FlutterError(p0);
                                    }
                                    p0 = 0;
                                }
                                if (mutableVector != null) {
                                    mutableVector.FlutterError(isEnabledMessageCompanion);
                                }
                            }
                        }
                        isEnabledMessageCompanion = isEnabledMessageCompanion.getIsEnabledMessageCompanion();
                        p0 = p0;
                    }
                    if (i != 1) {
                    }
                }
                p0 = DelegatableNodeKt.ColorUtilsCompanion(mutableVector);
            }
        }
    };
    private static final HitTestSource _BOUNDARY = new HitTestSource() { // from class: androidx.compose.ui.node.NodeCoordinator$Companion$SemanticsSource$1
        @Override // androidx.compose.ui.node.NodeCoordinator.HitTestSource
        public final boolean FlutterError(Modifier.Node p0) {
            return false;
        }

        @Override // androidx.compose.ui.node.NodeCoordinator.HitTestSource
        public final boolean IsEnabledMessage(LayoutNode p0) {
            SemanticsConfiguration semanticsConfigurationWakelockPlusApiCompanioncodec2 = p0.WakelockPlusApiCompanioncodec2();
            boolean z = false;
            if (semanticsConfigurationWakelockPlusApiCompanioncodec2 != null && semanticsConfigurationWakelockPlusApiCompanioncodec2.ColorUtilsCompanion) {
                z = true;
            }
            return !z;
        }

        @Override // androidx.compose.ui.node.NodeCoordinator.HitTestSource
        public final void IsEnabledMessage(LayoutNode p0, long p1, HitTestResult p2, boolean p3, boolean p4) {
            p0.FlutterError(p1, p2, p4);
        }

        @Override // androidx.compose.ui.node.NodeCoordinator.HitTestSource
        public final int IsEnabledMessageCompanion() {
            return NodeKind.IsEnabledMessageCompanion(8);
        }
    };
    private Density IEngagementSignalsCallbackDefault = getIEngagementSignalsCallback().WakelockPlusApi;
    private LayoutDirection ICustomTabsService_Parcel = getIEngagementSignalsCallback()._BOUNDARY;
    public float WakelockPlusApiCompanion = 0.8f;

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J:\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH&ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000eH&ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0011H&¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\f\u0010\u0014ø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/node/NodeCoordinator$HitTestSource;", "", "Landroidx/compose/ui/node/LayoutNode;", "p0", "Landroidx/compose/ui/geometry/Offset;", "p1", "Landroidx/compose/ui/node/HitTestResult;", "p2", "", "p3", "p4", "", "IsEnabledMessage", "(Landroidx/compose/ui/node/LayoutNode;JLandroidx/compose/ui/node/HitTestResult;ZZ)V", "Landroidx/compose/ui/node/NodeKind;", "IsEnabledMessageCompanion", "()I", "Landroidx/compose/ui/Modifier$Node;", "FlutterError", "(Landroidx/compose/ui/Modifier$Node;)Z", "(Landroidx/compose/ui/node/LayoutNode;)Z"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface HitTestSource {
        boolean FlutterError(Modifier.Node p0);

        void IsEnabledMessage(LayoutNode p0, long p1, HitTestResult p2, boolean p3, boolean p4);

        boolean IsEnabledMessage(LayoutNode p0);

        int IsEnabledMessageCompanion();
    }

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault */
    public abstract Modifier.Node getColorUtils();

    /* JADX INFO: renamed from: WakelockPlusApiCodec */
    public abstract LookaheadDelegate getFlutterError();

    public abstract void WakelockPlusApiCompanionExternalSyntheticLambda1();

    public NodeCoordinator(LayoutNode layoutNode) {
        this.IEngagementSignalsCallback = layoutNode;
        IntOffset.Companion companion = IntOffset.INSTANCE;
        this.WakelockPlusApiCompanioncodec2 = IntOffset.Companion.FlutterError();
        this.ICustomTabsCallbackStub = new Function1<Canvas, Unit>() { // from class: androidx.compose.ui.node.NodeCoordinator$drawBlock$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Canvas canvas) {
                FlutterError(canvas);
                return Unit.INSTANCE;
            }

            public final void FlutterError(final Canvas canvas) {
                if (!this.IsEnabledMessage.getIEngagementSignalsCallback().ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().ToggleMessage) {
                    this.IsEnabledMessage.WakelockPlusApi = true;
                    return;
                }
                OwnerSnapshotObserver write = LayoutNodeKt.IsEnabledMessage(this.IsEnabledMessage.getIEngagementSignalsCallback()).getWrite();
                NodeCoordinator nodeCoordinator = this.IsEnabledMessage;
                Function1 function1 = NodeCoordinator.ICustomTabsCallbackDefault;
                final NodeCoordinator nodeCoordinator2 = this.IsEnabledMessage;
                write.ColorUtilsCompanion.ColorUtilsCompanion(nodeCoordinator, function1, new Function0<Unit>() { // from class: androidx.compose.ui.node.NodeCoordinator$drawBlock$1.1
                    @Override // kotlin.jvm.functions.Function0
                    public final /* synthetic */ Unit invoke() {
                        ColorUtilsCompanion();
                        return Unit.INSTANCE;
                    }

                    public final void ColorUtilsCompanion() {
                        nodeCoordinator2.ColorUtils(canvas);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }
                });
                this.IsEnabledMessage.WakelockPlusApi = false;
            }

            {
                super(1);
            }
        };
        this.ICustomTabsCallback_Parcel = new Function0<Unit>() { // from class: androidx.compose.ui.node.NodeCoordinator$invalidateParentLayer$1
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Unit invoke() {
                IsEnabledMessageCompanion();
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessageCompanion() {
                NodeCoordinator nodeCoordinator = this.FlutterError.WakelockPlusApiCodec;
                if (nodeCoordinator != null) {
                    OwnedLayer ownedLayer = nodeCoordinator.Messages_gKt;
                    if (ownedLayer != null) {
                        ownedLayer.invalidate();
                        return;
                    }
                    NodeCoordinator nodeCoordinator2 = nodeCoordinator.WakelockPlusApiCodec;
                    if (nodeCoordinator2 != null) {
                        do {
                            OwnedLayer ownedLayer2 = nodeCoordinator2.Messages_gKt;
                            if (ownedLayer2 != null) {
                                ownedLayer2.invalidate();
                                return;
                            }
                            nodeCoordinator2 = nodeCoordinator2.WakelockPlusApiCodec;
                        } while (nodeCoordinator2 != null);
                    }
                }
            }

            {
                super(0);
            }
        };
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasureScope
    /* JADX INFO: renamed from: IsEnabledMessageCompanion */
    public LayoutDirection getColorUtilsCompanion() {
        return getIEngagementSignalsCallback()._BOUNDARY;
    }

    @Override // androidx.compose.ui.unit.Density
    /* JADX INFO: renamed from: ColorUtils */
    public float getColorUtilsCompanion() {
        return getIEngagementSignalsCallback().WakelockPlusApi.getColorUtilsCompanion();
    }

    @Override // androidx.compose.ui.unit.FontScaling
    /* JADX INFO: renamed from: ColorUtilsCompanion */
    public float getIsEnabledMessage() {
        return getIEngagementSignalsCallback().WakelockPlusApi.getIsEnabledMessage();
    }

    public final Modifier.Node ColorUtilsCompanion(boolean z) {
        Modifier.Node nodeICustomTabsCallbackDefault;
        if (getIEngagementSignalsCallback().ICustomTabsCallback_Parcel.WakelockPlusApiCompanion == this) {
            return getIEngagementSignalsCallback().getICustomTabsCallback_Parcel().ColorUtils;
        }
        if (z) {
            NodeCoordinator nodeCoordinator = this.WakelockPlusApiCodec;
            if (nodeCoordinator != null && (nodeICustomTabsCallbackDefault = nodeCoordinator.getColorUtils()) != null) {
                return nodeICustomTabsCallbackDefault.getIsEnabledMessageCompanion();
            }
        } else {
            NodeCoordinator nodeCoordinator2 = this.WakelockPlusApiCodec;
            if (nodeCoordinator2 != null) {
                return nodeCoordinator2.getColorUtils();
            }
        }
        return null;
    }

    private Modifier.Node FlutterError(int i) {
        boolean zColorUtils = NodeKindKt.ColorUtils(i);
        Modifier.Node nodeICustomTabsCallbackDefault = getColorUtils();
        if (!zColorUtils && (nodeICustomTabsCallbackDefault = nodeICustomTabsCallbackDefault.getWakelockPlusApiCodec()) == null) {
            return null;
        }
        for (Modifier.Node nodeColorUtilsCompanion = ColorUtilsCompanion(zColorUtils); nodeColorUtilsCompanion != null && (nodeColorUtilsCompanion.getColorUtils() & i) != 0; nodeColorUtilsCompanion = nodeColorUtilsCompanion.getIsEnabledMessageCompanion()) {
            if ((nodeColorUtilsCompanion.getToggleMessageCompanion() & i) != 0) {
                return nodeColorUtilsCompanion;
            }
            if (nodeColorUtilsCompanion == nodeICustomTabsCallbackDefault) {
                return null;
            }
        }
        return null;
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public final long ToggleMessageCompanion() {
        return getColorUtilsCompanion();
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public final LookaheadCapablePlaceable _BOUNDARY() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public final boolean Messages_gKt() {
        return getColorUtils().getToggleMessage();
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public final MeasureResult CoroutineDebuggingKt() {
        MeasureResult measureResult = this.ToggleMessage;
        if (measureResult != null) {
            return measureResult;
        }
        throw new IllegalStateException("Asking for measurement result of unmeasured layout modifier".toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v6 */
    public final void IsEnabledMessageCompanion(MeasureResult measureResult) {
        MeasureResult measureResult2 = this.ToggleMessage;
        if (measureResult != measureResult2) {
            this.ToggleMessage = measureResult;
            if (measureResult2 == null || measureResult.getIsEnabledMessageCompanion() != measureResult2.getIsEnabledMessageCompanion() || measureResult.getIsEnabledMessage() != measureResult2.getIsEnabledMessage()) {
                int iWakelockPlusApiCompanioncodec2 = measureResult.getIsEnabledMessageCompanion();
                int iArtificialStackFrames = measureResult.getIsEnabledMessage();
                OwnedLayer ownedLayer = this.Messages_gKt;
                if (ownedLayer != null) {
                    ownedLayer.ColorUtilsCompanion(IntSizeKt.FlutterError(iWakelockPlusApiCompanioncodec2, iArtificialStackFrames));
                } else {
                    NodeCoordinator nodeCoordinator = this.WakelockPlusApiCodec;
                    if (nodeCoordinator != null) {
                        OwnedLayer ownedLayer2 = nodeCoordinator.Messages_gKt;
                        if (ownedLayer2 != null) {
                            ownedLayer2.invalidate();
                        } else {
                            NodeCoordinator nodeCoordinator2 = nodeCoordinator.WakelockPlusApiCodec;
                            if (nodeCoordinator2 != null) {
                                while (true) {
                                    OwnedLayer ownedLayer3 = nodeCoordinator2.Messages_gKt;
                                    if (ownedLayer3 != null) {
                                        ownedLayer3.invalidate();
                                        break;
                                    } else {
                                        nodeCoordinator2 = nodeCoordinator2.WakelockPlusApiCodec;
                                        if (nodeCoordinator2 == null) {
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                WakelockPlusApiCompanion(IntSizeKt.FlutterError(iWakelockPlusApiCompanioncodec2, iArtificialStackFrames));
                ColorUtils(false);
                int iIsEnabledMessageCompanion = NodeKind.IsEnabledMessageCompanion(4);
                boolean zColorUtils = NodeKindKt.ColorUtils(iIsEnabledMessageCompanion);
                Modifier.Node nodeICustomTabsCallbackDefault = getColorUtils();
                if (zColorUtils || (nodeICustomTabsCallbackDefault = nodeICustomTabsCallbackDefault.getWakelockPlusApiCodec()) != null) {
                    for (Modifier.Node nodeColorUtilsCompanion = ColorUtilsCompanion(zColorUtils); nodeColorUtilsCompanion != null && (nodeColorUtilsCompanion.getColorUtils() & iIsEnabledMessageCompanion) != 0; nodeColorUtilsCompanion = nodeColorUtilsCompanion.getIsEnabledMessageCompanion()) {
                        if ((nodeColorUtilsCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                            Modifier.Node nodeColorUtilsCompanion2 = nodeColorUtilsCompanion;
                            MutableVector mutableVector = null;
                            while (nodeColorUtilsCompanion2 != 0) {
                                if (nodeColorUtilsCompanion2 instanceof DrawModifierNode) {
                                    ((DrawModifierNode) nodeColorUtilsCompanion2).ColorUtilsCompanion();
                                } else if ((nodeColorUtilsCompanion2.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0 && (nodeColorUtilsCompanion2 instanceof DelegatingNode)) {
                                    Modifier.Node isEnabledMessageCompanion = ((DelegatingNode) nodeColorUtilsCompanion2).IsEnabledMessage;
                                    int i = 0;
                                    nodeColorUtilsCompanion2 = nodeColorUtilsCompanion2;
                                    while (isEnabledMessageCompanion != null) {
                                        if ((isEnabledMessageCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                                            i++;
                                            if (i == 1) {
                                                nodeColorUtilsCompanion2 = isEnabledMessageCompanion;
                                            } else {
                                                if (mutableVector == null) {
                                                    mutableVector = new MutableVector(new Modifier.Node[16]);
                                                }
                                                if (nodeColorUtilsCompanion2 != 0) {
                                                    if (mutableVector != null) {
                                                        mutableVector.FlutterError(nodeColorUtilsCompanion2);
                                                    }
                                                    nodeColorUtilsCompanion2 = 0;
                                                }
                                                if (mutableVector != null) {
                                                    mutableVector.FlutterError(isEnabledMessageCompanion);
                                                }
                                            }
                                        }
                                        isEnabledMessageCompanion = isEnabledMessageCompanion.getIsEnabledMessageCompanion();
                                        nodeColorUtilsCompanion2 = nodeColorUtilsCompanion2;
                                    }
                                    if (i != 1) {
                                    }
                                }
                                nodeColorUtilsCompanion2 = DelegatableNodeKt.ColorUtilsCompanion(mutableVector);
                            }
                        }
                        if (nodeColorUtilsCompanion == nodeICustomTabsCallbackDefault) {
                            break;
                        }
                    }
                }
                Owner owner = getIEngagementSignalsCallback().IEngagementSignalsCallback;
                if (owner != null) {
                    owner.FlutterError(getIEngagementSignalsCallback());
                }
            }
            Map<AlignmentLine, Integer> map = this.ICustomTabsServiceStub;
            if (((map == null || map.isEmpty()) && !(!measureResult.Messages_gKt().isEmpty())) || Intrinsics.areEqual(measureResult.Messages_gKt(), this.ICustomTabsServiceStub)) {
                return;
            }
            getIEngagementSignalsCallback().getICustomTabsCallback().WakelockPlusApiCompanionExternalSyntheticLambda1.getColorUtilsCompanion().IsEnabledMessage();
            LinkedHashMap linkedHashMap = this.ICustomTabsServiceStub;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap();
                this.ICustomTabsServiceStub = linkedHashMap;
            }
            linkedHashMap.clear();
            linkedHashMap.putAll(measureResult.Messages_gKt());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // androidx.compose.ui.layout.Placeable, androidx.compose.ui.layout.IntrinsicMeasurable
    /* JADX INFO: renamed from: FlutterError */
    public final Object getICustomTabsServiceDefault() {
        if ((getIEngagementSignalsCallback().getICustomTabsCallback_Parcel().ColorUtils.getColorUtils() & NodeKind.IsEnabledMessageCompanion(64)) == 0) {
            return null;
        }
        getColorUtils();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        for (Modifier.Node toggleMessage = getIEngagementSignalsCallback().getICustomTabsCallback_Parcel().getToggleMessage(); toggleMessage != null; toggleMessage = toggleMessage.getWakelockPlusApiCodec()) {
            if ((NodeKind.IsEnabledMessageCompanion(64) & toggleMessage.getToggleMessageCompanion()) != 0) {
                int iIsEnabledMessageCompanion = NodeKind.IsEnabledMessageCompanion(64);
                MutableVector mutableVector = null;
                Modifier.Node nodeColorUtilsCompanion = toggleMessage;
                while (nodeColorUtilsCompanion != 0) {
                    if (nodeColorUtilsCompanion instanceof ParentDataModifierNode) {
                        objectRef.element = ((ParentDataModifierNode) nodeColorUtilsCompanion).ColorUtils(getIEngagementSignalsCallback().WakelockPlusApi, objectRef.element);
                    } else if ((nodeColorUtilsCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0 && (nodeColorUtilsCompanion instanceof DelegatingNode)) {
                        Modifier.Node isEnabledMessageCompanion = ((DelegatingNode) nodeColorUtilsCompanion).IsEnabledMessage;
                        int i = 0;
                        nodeColorUtilsCompanion = nodeColorUtilsCompanion;
                        while (isEnabledMessageCompanion != null) {
                            if ((isEnabledMessageCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                                i++;
                                if (i == 1) {
                                    nodeColorUtilsCompanion = isEnabledMessageCompanion;
                                } else {
                                    if (mutableVector == null) {
                                        mutableVector = new MutableVector(new Modifier.Node[16]);
                                    }
                                    if (nodeColorUtilsCompanion != 0) {
                                        if (mutableVector != null) {
                                            mutableVector.FlutterError(nodeColorUtilsCompanion);
                                        }
                                        nodeColorUtilsCompanion = 0;
                                    }
                                    if (mutableVector != null) {
                                        mutableVector.FlutterError(isEnabledMessageCompanion);
                                    }
                                }
                            }
                            isEnabledMessageCompanion = isEnabledMessageCompanion.getIsEnabledMessageCompanion();
                            nodeColorUtilsCompanion = nodeColorUtilsCompanion;
                        }
                        if (i != 1) {
                        }
                    }
                    nodeColorUtilsCompanion = DelegatableNodeKt.ColorUtilsCompanion(mutableVector);
                }
            }
        }
        return objectRef.element;
    }

    public final long ICustomTabsServiceStubProxy() {
        return getToggleMessage();
    }

    @Override // androidx.compose.ui.layout.Placeable
    public void FlutterError(long j, float f, Function1<? super GraphicsLayerScope, Unit> function1) {
        ColorUtilsCompanion(j, f, function1);
    }

    public final void IsEnabledMessage(long j, float f, Function1<? super GraphicsLayerScope, Unit> function1) {
        long jT_ = getColorUtils();
        ColorUtilsCompanion(IntOffsetKt.ColorUtilsCompanion(IntOffset.ColorUtilsCompanion(j) + IntOffset.ColorUtilsCompanion(jT_), IntOffset.ToggleMessageCompanion(j) + IntOffset.ToggleMessageCompanion(jT_)), f, function1);
    }

    public final void IsEnabledMessageCompanion(Canvas canvas) {
        OwnedLayer ownedLayer = this.Messages_gKt;
        if (ownedLayer != null) {
            ownedLayer.IsEnabledMessageCompanion(canvas);
            return;
        }
        float fColorUtilsCompanion = IntOffset.ColorUtilsCompanion(this.WakelockPlusApiCompanioncodec2);
        float fToggleMessageCompanion = IntOffset.ToggleMessageCompanion(this.WakelockPlusApiCompanioncodec2);
        canvas.FlutterError(fColorUtilsCompanion, fToggleMessageCompanion);
        ColorUtils(canvas);
        canvas.FlutterError(-fColorUtilsCompanion, -fToggleMessageCompanion);
    }

    public void FlutterError(Canvas canvas) {
        NodeCoordinator nodeCoordinator = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (nodeCoordinator != null) {
            nodeCoordinator.IsEnabledMessageCompanion(canvas);
        }
    }

    public final void IsEnabledMessageCompanion(Function1<? super GraphicsLayerScope, Unit> function1, boolean z) {
        Owner owner;
        LayoutNode iEngagementSignalsCallback = getIEngagementSignalsCallback();
        boolean z2 = (!z && this.ArtificialStackFrames == function1 && Intrinsics.areEqual(this.IEngagementSignalsCallbackDefault, iEngagementSignalsCallback.WakelockPlusApi) && this.ICustomTabsService_Parcel == iEngagementSignalsCallback._BOUNDARY) ? false : true;
        this.ArtificialStackFrames = function1;
        this.IEngagementSignalsCallbackDefault = iEngagementSignalsCallback.WakelockPlusApi;
        this.ICustomTabsService_Parcel = iEngagementSignalsCallback._BOUNDARY;
        if (iEngagementSignalsCallback.IEngagementSignalsCallback != null && function1 != null) {
            if (this.Messages_gKt != null) {
                if (z2) {
                    ColorUtils(true);
                    return;
                }
                return;
            }
            OwnedLayer ownedLayerIsEnabledMessage = LayoutNodeKt.IsEnabledMessage(iEngagementSignalsCallback).IsEnabledMessage(this.ICustomTabsCallbackStub, this.ICustomTabsCallback_Parcel);
            ownedLayerIsEnabledMessage.ColorUtilsCompanion(getColorUtilsCompanion());
            ownedLayerIsEnabledMessage.IsEnabledMessageCompanion(this.WakelockPlusApiCompanioncodec2);
            this.Messages_gKt = ownedLayerIsEnabledMessage;
            ColorUtils(true);
            iEngagementSignalsCallback.WakelockPlusApiCompanioncodec2 = true;
            this.ICustomTabsCallback_Parcel.invoke();
            return;
        }
        OwnedLayer ownedLayer = this.Messages_gKt;
        if (ownedLayer != null) {
            ownedLayer.ColorUtils();
            iEngagementSignalsCallback.WakelockPlusApiCompanioncodec2 = true;
            this.ICustomTabsCallback_Parcel.invoke();
            if (getColorUtils().getToggleMessage() && (owner = iEngagementSignalsCallback.IEngagementSignalsCallback) != null) {
                owner.FlutterError(iEngagementSignalsCallback);
            }
        }
        this.Messages_gKt = null;
        this.WakelockPlusApi = false;
    }

    @Override // androidx.compose.ui.node.OwnerScope
    public boolean WakelockPlusApiCompanionExternalSyntheticLambda0() {
        return (this.Messages_gKt == null || this.IEngagementSignalsCallback_Parcel || getIEngagementSignalsCallback().IEngagementSignalsCallback == null) ? false : true;
    }

    public final long ICustomTabsServiceStub() {
        return this.IEngagementSignalsCallbackDefault.d_(getIEngagementSignalsCallback().IEngagementSignalsCallbackDefault.FlutterError());
    }

    public final void FlutterError(HitTestSource hitTestSource, long j, HitTestResult hitTestResult, boolean z, boolean z2) {
        Modifier.Node nodeFlutterError = FlutterError(hitTestSource.IsEnabledMessageCompanion());
        if (!ToggleMessageCompanion(j)) {
            if (z) {
                float fColorUtils = ColorUtils(j, this.IEngagementSignalsCallbackDefault.d_(getIEngagementSignalsCallback().IEngagementSignalsCallbackDefault.FlutterError()));
                if (Float.isInfinite(fColorUtils) || Float.isNaN(fColorUtils) || !hitTestResult.ColorUtils(fColorUtils, false)) {
                    return;
                }
                FlutterError(nodeFlutterError, hitTestSource, j, hitTestResult, z, false, fColorUtils);
                return;
            }
            return;
        }
        if (nodeFlutterError == null) {
            IsEnabledMessageCompanion(hitTestSource, j, hitTestResult, z, z2);
            return;
        }
        float fToggleMessage = Offset.ToggleMessage(j);
        float fMessages_gKt = Offset.Messages_gKt(j);
        if (fToggleMessage >= 0.0f && fMessages_gKt >= 0.0f && fToggleMessage < WakelockPlusApiCompanioncodec2() && fMessages_gKt < ToggleMessage()) {
            ColorUtils(nodeFlutterError, hitTestSource, j, hitTestResult, z, z2);
            return;
        }
        float fColorUtils2 = !z ? Float.POSITIVE_INFINITY : ColorUtils(j, this.IEngagementSignalsCallbackDefault.d_(getIEngagementSignalsCallback().IEngagementSignalsCallbackDefault.FlutterError()));
        if (!Float.isInfinite(fColorUtils2) && !Float.isNaN(fColorUtils2)) {
            if (hitTestResult.ColorUtils(fColorUtils2, z2)) {
                FlutterError(nodeFlutterError, hitTestSource, j, hitTestResult, z, z2, fColorUtils2);
                return;
            }
        }
        ColorUtils(nodeFlutterError, hitTestSource, j, hitTestResult, z, z2, fColorUtils2);
    }

    public final void ColorUtils(final Modifier.Node node, final HitTestSource hitTestSource, final long j, final HitTestResult hitTestResult, final boolean z, final boolean z2) {
        if (node == null) {
            IsEnabledMessageCompanion(hitTestSource, j, hitTestResult, z, z2);
        } else {
            hitTestResult.ColorUtils(node, -1.0f, z2, new Function0<Unit>() { // from class: androidx.compose.ui.node.NodeCoordinator$hit$1
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Unit invoke() {
                    FlutterError();
                    return Unit.INSTANCE;
                }

                public final void FlutterError() {
                    this.Messages_gKt.ColorUtils(NodeCoordinatorKt.ColorUtilsCompanion(node, hitTestSource.IsEnabledMessageCompanion(), NodeKind.IsEnabledMessageCompanion(2)), hitTestSource, j, hitTestResult, z, z2);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }
            });
        }
    }

    public final void FlutterError(final Modifier.Node node, final HitTestSource hitTestSource, final long j, final HitTestResult hitTestResult, final boolean z, final boolean z2, final float f) {
        if (node == null) {
            IsEnabledMessageCompanion(hitTestSource, j, hitTestResult, z, z2);
        } else {
            hitTestResult.ColorUtils(node, f, z2, new Function0<Unit>() { // from class: androidx.compose.ui.node.NodeCoordinator$hitNear$1
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Unit invoke() {
                    ColorUtils();
                    return Unit.INSTANCE;
                }

                public final void ColorUtils() {
                    this.WakelockPlusApi.FlutterError(NodeCoordinatorKt.ColorUtilsCompanion(node, hitTestSource.IsEnabledMessageCompanion(), NodeKind.IsEnabledMessageCompanion(2)), hitTestSource, j, hitTestResult, z, z2, f);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }
            });
        }
    }

    public final void ColorUtils(Modifier.Node node, final HitTestSource hitTestSource, final long j, final HitTestResult hitTestResult, final boolean z, final boolean z2, final float f) {
        Modifier.Node nodeColorUtilsCompanion = node;
        while (nodeColorUtilsCompanion != null) {
            if (hitTestSource.FlutterError(nodeColorUtilsCompanion)) {
                final Modifier.Node node2 = nodeColorUtilsCompanion;
                hitTestResult.ColorUtilsCompanion(nodeColorUtilsCompanion, f, z2, new Function0<Unit>() { // from class: androidx.compose.ui.node.NodeCoordinator$speculativeHit$1
                    @Override // kotlin.jvm.functions.Function0
                    public final /* synthetic */ Unit invoke() {
                        FlutterError();
                        return Unit.INSTANCE;
                    }

                    public final void FlutterError() {
                        this.ToggleMessageCompanion.ColorUtils(NodeCoordinatorKt.ColorUtilsCompanion(node2, hitTestSource.IsEnabledMessageCompanion(), NodeKind.IsEnabledMessageCompanion(2)), hitTestSource, j, hitTestResult, z, z2, f);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }
                });
                return;
            }
            nodeColorUtilsCompanion = NodeCoordinatorKt.ColorUtilsCompanion(nodeColorUtilsCompanion, hitTestSource.IsEnabledMessageCompanion(), NodeKind.IsEnabledMessageCompanion(2));
        }
        IsEnabledMessageCompanion(hitTestSource, j, hitTestResult, z, z2);
    }

    public void IsEnabledMessageCompanion(HitTestSource hitTestSource, long j, HitTestResult hitTestResult, boolean z, boolean z2) {
        NodeCoordinator nodeCoordinator = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (nodeCoordinator != null) {
            nodeCoordinator.FlutterError(hitTestSource, nodeCoordinator.ToggleMessage(j), hitTestResult, z, z2);
        }
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public final long FlutterError(long j) {
        return LayoutNodeKt.IsEnabledMessage(getIEngagementSignalsCallback()).IsEnabledMessageCompanion(IsEnabledMessage(j));
    }

    public static NodeCoordinator IsEnabledMessageCompanion(LayoutCoordinates layoutCoordinates) {
        NodeCoordinator colorUtils;
        LookaheadLayoutCoordinates lookaheadLayoutCoordinates = layoutCoordinates instanceof LookaheadLayoutCoordinates ? (LookaheadLayoutCoordinates) layoutCoordinates : null;
        if (lookaheadLayoutCoordinates != null && (colorUtils = lookaheadLayoutCoordinates.ColorUtils.getColorUtils()) != null) {
            return colorUtils;
        }
        Intrinsics.checkNotNull(layoutCoordinates, "");
        return (NodeCoordinator) layoutCoordinates;
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public final long IsEnabledMessage(LayoutCoordinates layoutCoordinates, long j) {
        if (layoutCoordinates instanceof LookaheadLayoutCoordinates) {
            return Offset.WakelockPlusApiCompanioncodec2(layoutCoordinates.IsEnabledMessage(this, Offset.WakelockPlusApiCompanioncodec2(j)));
        }
        NodeCoordinator nodeCoordinatorIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutCoordinates);
        nodeCoordinatorIsEnabledMessageCompanion.getIEngagementSignalsCallback().getICustomTabsCallback().ColorUtils();
        NodeCoordinator nodeCoordinatorColorUtils = ColorUtils(nodeCoordinatorIsEnabledMessageCompanion);
        while (nodeCoordinatorIsEnabledMessageCompanion != nodeCoordinatorColorUtils) {
            OwnedLayer ownedLayer = nodeCoordinatorIsEnabledMessageCompanion.Messages_gKt;
            if (ownedLayer != null) {
                j = ownedLayer.IsEnabledMessageCompanion(j, false);
            }
            j = IntOffsetKt.IsEnabledMessage(j, nodeCoordinatorIsEnabledMessageCompanion.WakelockPlusApiCompanioncodec2);
            nodeCoordinatorIsEnabledMessageCompanion = nodeCoordinatorIsEnabledMessageCompanion.WakelockPlusApiCodec;
            Intrinsics.checkNotNull(nodeCoordinatorIsEnabledMessageCompanion);
        }
        return IsEnabledMessage(nodeCoordinatorColorUtils, j);
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public final void IsEnabledMessage(LayoutCoordinates layoutCoordinates, float[] fArr) {
        NodeCoordinator nodeCoordinatorIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutCoordinates);
        nodeCoordinatorIsEnabledMessageCompanion.getIEngagementSignalsCallback().getICustomTabsCallback().ColorUtils();
        NodeCoordinator nodeCoordinatorColorUtils = ColorUtils(nodeCoordinatorIsEnabledMessageCompanion);
        Matrix.FlutterError(fArr);
        nodeCoordinatorIsEnabledMessageCompanion.IsEnabledMessageCompanion(nodeCoordinatorColorUtils, fArr);
        IsEnabledMessage(nodeCoordinatorColorUtils, fArr);
    }

    public final void IsEnabledMessageCompanion(NodeCoordinator nodeCoordinator, float[] fArr) {
        NodeCoordinator nodeCoordinator2 = this;
        while (!Intrinsics.areEqual(nodeCoordinator2, nodeCoordinator)) {
            OwnedLayer ownedLayer = nodeCoordinator2.Messages_gKt;
            if (ownedLayer != null) {
                ownedLayer.ColorUtils(fArr);
            }
            long j = nodeCoordinator2.WakelockPlusApiCompanioncodec2;
            IntOffset.Companion companion = IntOffset.INSTANCE;
            if (!IntOffset.IsEnabledMessageCompanion(j, IntOffset.Companion.FlutterError())) {
                float[] fArr2 = ICustomTabsServiceDefault;
                Matrix.FlutterError(fArr2);
                Matrix.IsEnabledMessageCompanion(fArr2, IntOffset.ColorUtilsCompanion(j), IntOffset.ToggleMessageCompanion(j));
                Matrix.FlutterError(fArr, fArr2);
            }
            nodeCoordinator2 = nodeCoordinator2.WakelockPlusApiCodec;
            Intrinsics.checkNotNull(nodeCoordinator2);
        }
    }

    public final void IsEnabledMessage(NodeCoordinator nodeCoordinator, float[] fArr) {
        if (Intrinsics.areEqual(nodeCoordinator, this)) {
            return;
        }
        NodeCoordinator nodeCoordinator2 = this.WakelockPlusApiCodec;
        Intrinsics.checkNotNull(nodeCoordinator2);
        nodeCoordinator2.IsEnabledMessage(nodeCoordinator, fArr);
        long j = this.WakelockPlusApiCompanioncodec2;
        IntOffset.Companion companion = IntOffset.INSTANCE;
        if (!IntOffset.IsEnabledMessageCompanion(j, IntOffset.Companion.FlutterError())) {
            float[] fArr2 = ICustomTabsServiceDefault;
            Matrix.FlutterError(fArr2);
            Matrix.IsEnabledMessageCompanion(fArr2, -IntOffset.ColorUtilsCompanion(this.WakelockPlusApiCompanioncodec2), -IntOffset.ToggleMessageCompanion(this.WakelockPlusApiCompanioncodec2));
            Matrix.FlutterError(fArr, fArr2);
        }
        OwnedLayer ownedLayer = this.Messages_gKt;
        if (ownedLayer != null) {
            ownedLayer.IsEnabledMessageCompanion(fArr);
        }
    }

    private final long IsEnabledMessage(NodeCoordinator nodeCoordinator, long j) {
        if (nodeCoordinator == this) {
            return j;
        }
        NodeCoordinator nodeCoordinator2 = this.WakelockPlusApiCodec;
        if (nodeCoordinator2 == null || Intrinsics.areEqual(nodeCoordinator, nodeCoordinator2)) {
            return ToggleMessage(j);
        }
        return ToggleMessage(nodeCoordinator2.IsEnabledMessage(nodeCoordinator, j));
    }

    private final void ColorUtils(NodeCoordinator nodeCoordinator, MutableRect mutableRect, boolean z) {
        if (nodeCoordinator == this) {
            return;
        }
        NodeCoordinator nodeCoordinator2 = this.WakelockPlusApiCodec;
        if (nodeCoordinator2 != null) {
            nodeCoordinator2.ColorUtils(nodeCoordinator, mutableRect, z);
        }
        float fColorUtilsCompanion = IntOffset.ColorUtilsCompanion(this.WakelockPlusApiCompanioncodec2);
        mutableRect.FlutterError -= fColorUtilsCompanion;
        mutableRect.IsEnabledMessageCompanion -= fColorUtilsCompanion;
        float fToggleMessageCompanion = IntOffset.ToggleMessageCompanion(this.WakelockPlusApiCompanioncodec2);
        mutableRect.IsEnabledMessage -= fToggleMessageCompanion;
        mutableRect.ColorUtilsCompanion -= fToggleMessageCompanion;
        OwnedLayer ownedLayer = this.Messages_gKt;
        if (ownedLayer != null) {
            ownedLayer.ColorUtils(mutableRect, true);
            if (this.ICustomTabsService && z) {
                mutableRect.IsEnabledMessage(0.0f, 0.0f, IntSize.ColorUtilsCompanion(getColorUtilsCompanion()), IntSize.IsEnabledMessageCompanion(getColorUtilsCompanion()));
                mutableRect.FlutterError();
            }
        }
    }

    protected final void IsEnabledMessage(Canvas canvas, Paint paint) {
        canvas.FlutterError(new Rect(0.5f, 0.5f, IntSize.ColorUtilsCompanion(getColorUtilsCompanion()) - 0.5f, IntSize.IsEnabledMessageCompanion(getColorUtilsCompanion()) - 0.5f), paint);
    }

    public final void IEngagementSignalsCallbackStub() {
        IsEnabledMessageCompanion(this.ArtificialStackFrames, true);
        OwnedLayer ownedLayer = this.Messages_gKt;
        if (ownedLayer != null) {
            ownedLayer.invalidate();
        }
    }

    public final void IPostMessageService() {
        this.IEngagementSignalsCallback_Parcel = true;
        this.ICustomTabsCallback_Parcel.invoke();
        if (this.Messages_gKt != null) {
            IsEnabledMessageCompanion((Function1<? super GraphicsLayerScope, Unit>) null, false);
        }
    }

    private void FlutterError(MutableRect mutableRect, boolean z, boolean z2) {
        OwnedLayer ownedLayer = this.Messages_gKt;
        if (ownedLayer != null) {
            if (this.ICustomTabsService) {
                if (z2) {
                    long jD_ = this.IEngagementSignalsCallbackDefault.d_(getIEngagementSignalsCallback().IEngagementSignalsCallbackDefault.FlutterError());
                    float fIsEnabledMessage = Size.IsEnabledMessage(jD_) / 2.0f;
                    float fFlutterError = Size.FlutterError(jD_) / 2.0f;
                    mutableRect.IsEnabledMessage(-fIsEnabledMessage, -fFlutterError, IntSize.ColorUtilsCompanion(getColorUtilsCompanion()) + fIsEnabledMessage, IntSize.IsEnabledMessageCompanion(getColorUtilsCompanion()) + fFlutterError);
                } else if (z) {
                    mutableRect.IsEnabledMessage(0.0f, 0.0f, IntSize.ColorUtilsCompanion(getColorUtilsCompanion()), IntSize.IsEnabledMessageCompanion(getColorUtilsCompanion()));
                }
                if (mutableRect.FlutterError()) {
                    return;
                }
            }
            ownedLayer.ColorUtils(mutableRect, false);
        }
        float fColorUtilsCompanion = IntOffset.ColorUtilsCompanion(this.WakelockPlusApiCompanioncodec2);
        mutableRect.FlutterError += fColorUtilsCompanion;
        mutableRect.IsEnabledMessageCompanion += fColorUtilsCompanion;
        float fToggleMessageCompanion = IntOffset.ToggleMessageCompanion(this.WakelockPlusApiCompanioncodec2);
        mutableRect.IsEnabledMessage += fToggleMessageCompanion;
        mutableRect.ColorUtilsCompanion += fToggleMessageCompanion;
    }

    protected final boolean ToggleMessageCompanion(long j) {
        if (!OffsetKt.ColorUtils(j)) {
            return false;
        }
        OwnedLayer ownedLayer = this.Messages_gKt;
        return ownedLayer == null || !this.ICustomTabsService || ownedLayer.IsEnabledMessage(j);
    }

    public final NodeCoordinator ColorUtils(NodeCoordinator nodeCoordinator) {
        LayoutNode iEngagementSignalsCallback = nodeCoordinator.getIEngagementSignalsCallback();
        LayoutNode iEngagementSignalsCallback2 = getIEngagementSignalsCallback();
        if (iEngagementSignalsCallback == iEngagementSignalsCallback2) {
            Modifier.Node nodeICustomTabsCallbackDefault = nodeCoordinator.getColorUtils();
            Modifier.Node nodeICustomTabsCallbackDefault2 = getColorUtils();
            int iIsEnabledMessageCompanion = NodeKind.IsEnabledMessageCompanion(2);
            if (!nodeICustomTabsCallbackDefault2.getWakelockPlusApiCompanion().getToggleMessage()) {
                throw new IllegalStateException("visitLocalAncestors called on an unattached node".toString());
            }
            for (Modifier.Node wakelockPlusApiCodec = nodeICustomTabsCallbackDefault2.getWakelockPlusApiCompanion().getWakelockPlusApiCodec(); wakelockPlusApiCodec != null; wakelockPlusApiCodec = wakelockPlusApiCodec.getWakelockPlusApiCodec()) {
                if ((wakelockPlusApiCodec.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0 && wakelockPlusApiCodec == nodeICustomTabsCallbackDefault) {
                    return nodeCoordinator;
                }
            }
            return this;
        }
        while (iEngagementSignalsCallback.ArtificialStackFrames > iEngagementSignalsCallback2.ArtificialStackFrames) {
            iEngagementSignalsCallback = iEngagementSignalsCallback.ToggleMessageCompanion;
            while (iEngagementSignalsCallback != null && iEngagementSignalsCallback.CoroutineDebuggingKt) {
                iEngagementSignalsCallback = iEngagementSignalsCallback.ToggleMessageCompanion;
            }
            Intrinsics.checkNotNull(iEngagementSignalsCallback);
        }
        while (iEngagementSignalsCallback2.ArtificialStackFrames > iEngagementSignalsCallback.ArtificialStackFrames) {
            iEngagementSignalsCallback2 = iEngagementSignalsCallback2.ToggleMessageCompanion;
            while (iEngagementSignalsCallback2 != null && iEngagementSignalsCallback2.CoroutineDebuggingKt) {
                iEngagementSignalsCallback2 = iEngagementSignalsCallback2.ToggleMessageCompanion;
            }
            Intrinsics.checkNotNull(iEngagementSignalsCallback2);
        }
        while (iEngagementSignalsCallback != iEngagementSignalsCallback2) {
            iEngagementSignalsCallback = iEngagementSignalsCallback.ToggleMessageCompanion;
            while (iEngagementSignalsCallback != null && iEngagementSignalsCallback.CoroutineDebuggingKt) {
                iEngagementSignalsCallback = iEngagementSignalsCallback.ToggleMessageCompanion;
            }
            iEngagementSignalsCallback2 = iEngagementSignalsCallback2.ToggleMessageCompanion;
            while (iEngagementSignalsCallback2 != null && iEngagementSignalsCallback2.CoroutineDebuggingKt) {
                iEngagementSignalsCallback2 = iEngagementSignalsCallback2.ToggleMessageCompanion;
            }
            if (iEngagementSignalsCallback == null || iEngagementSignalsCallback2 == null) {
                throw new IllegalArgumentException("layouts are not part of the same hierarchy");
            }
        }
        return iEngagementSignalsCallback2 == getIEngagementSignalsCallback() ? this : iEngagementSignalsCallback != nodeCoordinator.getIEngagementSignalsCallback() ? iEngagementSignalsCallback.ICustomTabsCallback_Parcel.getIsEnabledMessage() : nodeCoordinator;
    }

    private long WakelockPlusApi(long j) {
        return SizeKt.ColorUtils(Math.max(0.0f, (Size.IsEnabledMessage(j) - WakelockPlusApiCompanioncodec2()) / 2.0f), Math.max(0.0f, (Size.FlutterError(j) - ToggleMessage()) / 2.0f));
    }

    protected final float ColorUtils(long j, long j2) {
        if (WakelockPlusApiCompanioncodec2() >= Size.IsEnabledMessage(j2) && ToggleMessage() >= Size.FlutterError(j2)) {
            return Float.POSITIVE_INFINITY;
        }
        long jWakelockPlusApi = WakelockPlusApi(j2);
        float fIsEnabledMessage = Size.IsEnabledMessage(jWakelockPlusApi);
        float fFlutterError = Size.FlutterError(jWakelockPlusApi);
        float fToggleMessage = Offset.ToggleMessage(j);
        float fMax = Math.max(0.0f, fToggleMessage < 0.0f ? -fToggleMessage : fToggleMessage - WakelockPlusApiCompanioncodec2());
        float fMessages_gKt = Offset.Messages_gKt(j);
        long jColorUtils = OffsetKt.ColorUtils(fMax, Math.max(0.0f, fMessages_gKt < 0.0f ? -fMessages_gKt : fMessages_gKt - ToggleMessage()));
        if ((fIsEnabledMessage > 0.0f || fFlutterError > 0.0f) && Offset.ToggleMessage(jColorUtils) <= fIsEnabledMessage && Offset.Messages_gKt(jColorUtils) <= fFlutterError) {
            return Offset.ToggleMessageCompanion(jColorUtils);
        }
        return Float.POSITIVE_INFINITY;
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u0014\u0010\u0007\u001a\u00020\f8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR \u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001d\u001a\u00020\u001a8\u0002X\u0083\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/node/NodeCoordinator$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/node/NodeCoordinator$HitTestSource;", "FlutterError", "Landroidx/compose/ui/node/NodeCoordinator$HitTestSource;", "IsEnabledMessageCompanion", "()Landroidx/compose/ui/node/NodeCoordinator$HitTestSource;", "IsEnabledMessage", "_BOUNDARY", "ColorUtils", "Landroidx/compose/ui/graphics/ReusableGraphicsLayerScope;", "_CREATION", "Landroidx/compose/ui/graphics/ReusableGraphicsLayerScope;", "Lkotlin/Function1;", "Landroidx/compose/ui/node/NodeCoordinator;", "", "ICustomTabsCallbackDefault", "Lkotlin/jvm/functions/Function1;", "ColorUtilsCompanion", "CoroutineDebuggingKt", "Landroidx/compose/ui/node/LayerPositionalProperties;", "ICustomTabsCallback", "Landroidx/compose/ui/node/LayerPositionalProperties;", "ToggleMessage", "Landroidx/compose/ui/graphics/Matrix;", "ICustomTabsServiceDefault", "[F", "WakelockPlusApiCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static HitTestSource IsEnabledMessageCompanion() {
            return NodeCoordinator.FlutterError;
        }

        public static HitTestSource ColorUtils() {
            return NodeCoordinator._BOUNDARY;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v6 */
    public final void IEngagementSignalsCallback_Parcel() {
        Modifier.Node wakelockPlusApiCodec;
        int iIsEnabledMessageCompanion = NodeKind.IsEnabledMessageCompanion(128);
        Modifier.Node nodeColorUtilsCompanion = ColorUtilsCompanion(NodeKindKt.ColorUtils(iIsEnabledMessageCompanion));
        if (nodeColorUtilsCompanion == null || !DelegatableNodeKt.IsEnabledMessage(nodeColorUtilsCompanion, iIsEnabledMessageCompanion)) {
            return;
        }
        Snapshot.Companion companion = Snapshot.INSTANCE;
        Snapshot snapshotFlutterError = Snapshot.Companion.FlutterError();
        try {
            Snapshot snapshot_CREATION = snapshotFlutterError._CREATION();
            try {
                int iIsEnabledMessageCompanion2 = NodeKind.IsEnabledMessageCompanion(128);
                boolean zColorUtils = NodeKindKt.ColorUtils(iIsEnabledMessageCompanion2);
                if (!zColorUtils) {
                    wakelockPlusApiCodec = getColorUtils().getWakelockPlusApiCodec();
                    if (wakelockPlusApiCodec != null) {
                    }
                    Unit unit = Unit.INSTANCE;
                }
                wakelockPlusApiCodec = getColorUtils();
                for (Modifier.Node nodeColorUtilsCompanion2 = ColorUtilsCompanion(zColorUtils); nodeColorUtilsCompanion2 != null && (nodeColorUtilsCompanion2.getColorUtils() & iIsEnabledMessageCompanion2) != 0; nodeColorUtilsCompanion2 = nodeColorUtilsCompanion2.getIsEnabledMessageCompanion()) {
                    if ((nodeColorUtilsCompanion2.getToggleMessageCompanion() & iIsEnabledMessageCompanion2) != 0) {
                        Modifier.Node nodeColorUtilsCompanion3 = nodeColorUtilsCompanion2;
                        MutableVector mutableVector = null;
                        while (nodeColorUtilsCompanion3 != 0) {
                            if (nodeColorUtilsCompanion3 instanceof LayoutAwareModifierNode) {
                                ((LayoutAwareModifierNode) nodeColorUtilsCompanion3).ColorUtilsCompanion(getColorUtilsCompanion());
                            } else if ((nodeColorUtilsCompanion3.getToggleMessageCompanion() & iIsEnabledMessageCompanion2) != 0 && (nodeColorUtilsCompanion3 instanceof DelegatingNode)) {
                                Modifier.Node isEnabledMessageCompanion = ((DelegatingNode) nodeColorUtilsCompanion3).IsEnabledMessage;
                                int i = 0;
                                nodeColorUtilsCompanion3 = nodeColorUtilsCompanion3;
                                while (isEnabledMessageCompanion != null) {
                                    if ((isEnabledMessageCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion2) != 0) {
                                        i++;
                                        if (i == 1) {
                                            nodeColorUtilsCompanion3 = isEnabledMessageCompanion;
                                        } else {
                                            if (mutableVector == null) {
                                                mutableVector = new MutableVector(new Modifier.Node[16]);
                                            }
                                            if (nodeColorUtilsCompanion3 != 0) {
                                                if (mutableVector != null) {
                                                    mutableVector.FlutterError(nodeColorUtilsCompanion3);
                                                }
                                                nodeColorUtilsCompanion3 = 0;
                                            }
                                            if (mutableVector != null) {
                                                mutableVector.FlutterError(isEnabledMessageCompanion);
                                            }
                                        }
                                    }
                                    isEnabledMessageCompanion = isEnabledMessageCompanion.getIsEnabledMessageCompanion();
                                    nodeColorUtilsCompanion3 = nodeColorUtilsCompanion3;
                                }
                                if (i != 1) {
                                }
                            }
                            nodeColorUtilsCompanion3 = DelegatableNodeKt.ColorUtilsCompanion(mutableVector);
                        }
                    }
                    if (nodeColorUtilsCompanion2 == wakelockPlusApiCodec) {
                        break;
                    }
                }
                Unit unit2 = Unit.INSTANCE;
            } finally {
                Snapshot.ColorUtilsCompanion(snapshot_CREATION);
            }
        } finally {
            snapshotFlutterError.ColorUtilsCompanion();
        }
    }

    public final void ColorUtils(Canvas canvas) {
        Modifier.Node nodeFlutterError = FlutterError(NodeKind.IsEnabledMessageCompanion(4));
        if (nodeFlutterError == null) {
            FlutterError(canvas);
        } else {
            LayoutNodeKt.IsEnabledMessage(getIEngagementSignalsCallback()).getAudioAttributesImplApi26Parcelizer().IsEnabledMessage(canvas, IntSizeKt.IsEnabledMessageCompanion(getColorUtilsCompanion()), this, nodeFlutterError);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v6 */
    public final void IPostMessageServiceDefault() {
        int iIsEnabledMessageCompanion = NodeKind.IsEnabledMessageCompanion(128);
        boolean zColorUtils = NodeKindKt.ColorUtils(iIsEnabledMessageCompanion);
        Modifier.Node nodeICustomTabsCallbackDefault = getColorUtils();
        if (zColorUtils || (nodeICustomTabsCallbackDefault = nodeICustomTabsCallbackDefault.getWakelockPlusApiCodec()) != null) {
            for (Modifier.Node nodeColorUtilsCompanion = ColorUtilsCompanion(zColorUtils); nodeColorUtilsCompanion != null && (nodeColorUtilsCompanion.getColorUtils() & iIsEnabledMessageCompanion) != 0; nodeColorUtilsCompanion = nodeColorUtilsCompanion.getIsEnabledMessageCompanion()) {
                if ((nodeColorUtilsCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                    Modifier.Node nodeColorUtilsCompanion2 = nodeColorUtilsCompanion;
                    MutableVector mutableVector = null;
                    while (nodeColorUtilsCompanion2 != 0) {
                        if (nodeColorUtilsCompanion2 instanceof LayoutAwareModifierNode) {
                            ((LayoutAwareModifierNode) nodeColorUtilsCompanion2).ColorUtilsCompanion(this);
                        } else if ((nodeColorUtilsCompanion2.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0 && (nodeColorUtilsCompanion2 instanceof DelegatingNode)) {
                            Modifier.Node isEnabledMessageCompanion = ((DelegatingNode) nodeColorUtilsCompanion2).IsEnabledMessage;
                            int i = 0;
                            nodeColorUtilsCompanion2 = nodeColorUtilsCompanion2;
                            while (isEnabledMessageCompanion != null) {
                                if ((isEnabledMessageCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                                    i++;
                                    if (i == 1) {
                                        nodeColorUtilsCompanion2 = isEnabledMessageCompanion;
                                    } else {
                                        if (mutableVector == null) {
                                            mutableVector = new MutableVector(new Modifier.Node[16]);
                                        }
                                        if (nodeColorUtilsCompanion2 != 0) {
                                            if (mutableVector != null) {
                                                mutableVector.FlutterError(nodeColorUtilsCompanion2);
                                            }
                                            nodeColorUtilsCompanion2 = 0;
                                        }
                                        if (mutableVector != null) {
                                            mutableVector.FlutterError(isEnabledMessageCompanion);
                                        }
                                    }
                                }
                                isEnabledMessageCompanion = isEnabledMessageCompanion.getIsEnabledMessageCompanion();
                                nodeColorUtilsCompanion2 = nodeColorUtilsCompanion2;
                            }
                            if (i != 1) {
                            }
                        }
                        nodeColorUtilsCompanion2 = DelegatableNodeKt.ColorUtilsCompanion(mutableVector);
                    }
                }
                if (nodeColorUtilsCompanion == nodeICustomTabsCallbackDefault) {
                    return;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v7 */
    public final boolean IEngagementSignalsCallbackStubProxy() {
        Modifier.Node nodeColorUtilsCompanion = ColorUtilsCompanion(NodeKindKt.ColorUtils(NodeKind.IsEnabledMessageCompanion(16)));
        if (nodeColorUtilsCompanion != null && nodeColorUtilsCompanion.getToggleMessage()) {
            Modifier.Node node = nodeColorUtilsCompanion;
            int iIsEnabledMessageCompanion = NodeKind.IsEnabledMessageCompanion(16);
            if (!node.getWakelockPlusApiCompanion().getToggleMessage()) {
                throw new IllegalStateException("visitLocalDescendants called on an unattached node".toString());
            }
            Modifier.Node wakelockPlusApiCompanion = node.getWakelockPlusApiCompanion();
            if ((wakelockPlusApiCompanion.getColorUtils() & iIsEnabledMessageCompanion) != 0) {
                for (Modifier.Node isEnabledMessageCompanion = wakelockPlusApiCompanion.getIsEnabledMessageCompanion(); isEnabledMessageCompanion != null; isEnabledMessageCompanion = isEnabledMessageCompanion.getIsEnabledMessageCompanion()) {
                    if ((isEnabledMessageCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                        Modifier.Node nodeColorUtilsCompanion2 = isEnabledMessageCompanion;
                        MutableVector mutableVector = null;
                        while (nodeColorUtilsCompanion2 != 0) {
                            if (nodeColorUtilsCompanion2 instanceof PointerInputModifierNode) {
                                if (((PointerInputModifierNode) nodeColorUtilsCompanion2).WakelockPlusApi()) {
                                    return true;
                                }
                            } else if ((nodeColorUtilsCompanion2.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0 && (nodeColorUtilsCompanion2 instanceof DelegatingNode)) {
                                Modifier.Node isEnabledMessageCompanion2 = ((DelegatingNode) nodeColorUtilsCompanion2).IsEnabledMessage;
                                int i = 0;
                                nodeColorUtilsCompanion2 = nodeColorUtilsCompanion2;
                                while (isEnabledMessageCompanion2 != null) {
                                    if ((isEnabledMessageCompanion2.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                                        i++;
                                        if (i == 1) {
                                            nodeColorUtilsCompanion2 = isEnabledMessageCompanion2;
                                        } else {
                                            if (mutableVector == null) {
                                                mutableVector = new MutableVector(new Modifier.Node[16]);
                                            }
                                            if (nodeColorUtilsCompanion2 != 0) {
                                                if (mutableVector != null) {
                                                    mutableVector.FlutterError(nodeColorUtilsCompanion2);
                                                }
                                                nodeColorUtilsCompanion2 = 0;
                                            }
                                            if (mutableVector != null) {
                                                mutableVector.FlutterError(isEnabledMessageCompanion2);
                                            }
                                        }
                                    }
                                    isEnabledMessageCompanion2 = isEnabledMessageCompanion2.getIsEnabledMessageCompanion();
                                    nodeColorUtilsCompanion2 = nodeColorUtilsCompanion2;
                                }
                                if (i != 1) {
                                }
                            }
                            nodeColorUtilsCompanion2 = DelegatableNodeKt.ColorUtilsCompanion(mutableVector);
                        }
                    }
                }
            }
        }
        return false;
    }

    private final void ColorUtilsCompanion(long j, float f, Function1<? super GraphicsLayerScope, Unit> function1) {
        IsEnabledMessageCompanion(function1, false);
        if (!IntOffset.IsEnabledMessageCompanion(this.WakelockPlusApiCompanioncodec2, j)) {
            this.WakelockPlusApiCompanioncodec2 = j;
            getIEngagementSignalsCallback().getICustomTabsCallback().getWakelockPlusApiCompanionExternalSyntheticLambda1().CoroutineDebuggingKt();
            OwnedLayer ownedLayer = this.Messages_gKt;
            if (ownedLayer != null) {
                ownedLayer.IsEnabledMessageCompanion(j);
            } else {
                NodeCoordinator nodeCoordinator = this.WakelockPlusApiCodec;
                if (nodeCoordinator != null) {
                    OwnedLayer ownedLayer2 = nodeCoordinator.Messages_gKt;
                    if (ownedLayer2 != null) {
                        ownedLayer2.invalidate();
                    } else {
                        NodeCoordinator nodeCoordinator2 = nodeCoordinator.WakelockPlusApiCodec;
                        if (nodeCoordinator2 != null) {
                            while (true) {
                                OwnedLayer ownedLayer3 = nodeCoordinator2.Messages_gKt;
                                if (ownedLayer3 == null) {
                                    nodeCoordinator2 = nodeCoordinator2.WakelockPlusApiCodec;
                                    if (nodeCoordinator2 == null) {
                                        break;
                                    }
                                } else {
                                    ownedLayer3.invalidate();
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            IsEnabledMessageCompanion(this);
            Owner owner = getIEngagementSignalsCallback().IEngagementSignalsCallback;
            if (owner != null) {
                owner.FlutterError(getIEngagementSignalsCallback());
            }
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = f;
    }

    public final void ColorUtils(boolean z) {
        Owner owner;
        OwnedLayer ownedLayer = this.Messages_gKt;
        if (ownedLayer == null) {
            if (this.ArtificialStackFrames != null) {
                throw new IllegalStateException("null layer with a non-null layerBlock".toString());
            }
            return;
        }
        final Function1<? super GraphicsLayerScope, Unit> function1 = this.ArtificialStackFrames;
        if (function1 == null) {
            throw new IllegalStateException("updateLayerParameters requires a non-null layerBlock".toString());
        }
        ReusableGraphicsLayerScope reusableGraphicsLayerScope = _CREATION;
        if (reusableGraphicsLayerScope.WakelockPlusApiCompanioncodec2 != 1.0f) {
            reusableGraphicsLayerScope.ToggleMessageCompanion |= 1;
            reusableGraphicsLayerScope.WakelockPlusApiCompanioncodec2 = 1.0f;
        }
        if (reusableGraphicsLayerScope.WakelockPlusApiCompanionExternalSyntheticLambda1 != 1.0f) {
            reusableGraphicsLayerScope.ToggleMessageCompanion |= 2;
            reusableGraphicsLayerScope.WakelockPlusApiCompanionExternalSyntheticLambda1 = 1.0f;
        }
        if (reusableGraphicsLayerScope.ColorUtils != 1.0f) {
            reusableGraphicsLayerScope.ToggleMessageCompanion |= 4;
            reusableGraphicsLayerScope.ColorUtils = 1.0f;
        }
        if (reusableGraphicsLayerScope.ICustomTabsCallbackStub != 0.0f) {
            reusableGraphicsLayerScope.ToggleMessageCompanion |= 8;
            reusableGraphicsLayerScope.ICustomTabsCallbackStub = 0.0f;
        }
        if (reusableGraphicsLayerScope.ICustomTabsServiceDefault != 0.0f) {
            reusableGraphicsLayerScope.ToggleMessageCompanion |= 16;
            reusableGraphicsLayerScope.ICustomTabsServiceDefault = 0.0f;
        }
        if (reusableGraphicsLayerScope.ICustomTabsCallback != 0.0f) {
            reusableGraphicsLayerScope.ToggleMessageCompanion |= 32;
            reusableGraphicsLayerScope.ICustomTabsCallback = 0.0f;
        }
        long jFlutterError = GraphicsLayerScopeKt.FlutterError();
        if (!Color.ColorUtils(reusableGraphicsLayerScope.ColorUtilsCompanion, jFlutterError)) {
            reusableGraphicsLayerScope.ToggleMessageCompanion |= 64;
            reusableGraphicsLayerScope.ColorUtilsCompanion = jFlutterError;
        }
        long jFlutterError2 = GraphicsLayerScopeKt.FlutterError();
        if (!Color.ColorUtils(reusableGraphicsLayerScope._CREATION, jFlutterError2)) {
            reusableGraphicsLayerScope.ToggleMessageCompanion |= 128;
            reusableGraphicsLayerScope._CREATION = jFlutterError2;
        }
        if (reusableGraphicsLayerScope.WakelockPlusApiCodec != 0.0f) {
            reusableGraphicsLayerScope.ToggleMessageCompanion |= 256;
            reusableGraphicsLayerScope.WakelockPlusApiCodec = 0.0f;
        }
        if (reusableGraphicsLayerScope.ArtificialStackFrames != 0.0f) {
            reusableGraphicsLayerScope.ToggleMessageCompanion |= 512;
            reusableGraphicsLayerScope.ArtificialStackFrames = 0.0f;
        }
        if (reusableGraphicsLayerScope.WakelockPlusApiCompanionExternalSyntheticLambda0 != 0.0f) {
            reusableGraphicsLayerScope.ToggleMessageCompanion |= 1024;
            reusableGraphicsLayerScope.WakelockPlusApiCompanionExternalSyntheticLambda0 = 0.0f;
        }
        if (reusableGraphicsLayerScope.IsEnabledMessageCompanion != 8.0f) {
            reusableGraphicsLayerScope.ToggleMessageCompanion |= 2048;
            reusableGraphicsLayerScope.IsEnabledMessageCompanion = 8.0f;
        }
        TransformOrigin.Companion companion = TransformOrigin.INSTANCE;
        long jColorUtils = TransformOrigin.Companion.ColorUtils();
        if (!TransformOrigin.IsEnabledMessageCompanion(reusableGraphicsLayerScope._BOUNDARY, jColorUtils)) {
            reusableGraphicsLayerScope.ToggleMessageCompanion |= 4096;
            reusableGraphicsLayerScope._BOUNDARY = jColorUtils;
        }
        Shape shapeColorUtilsCompanion = RectangleShapeKt.ColorUtilsCompanion();
        if (!Intrinsics.areEqual(reusableGraphicsLayerScope.ICustomTabsCallbackDefault, shapeColorUtilsCompanion)) {
            reusableGraphicsLayerScope.ToggleMessageCompanion |= 8192;
            reusableGraphicsLayerScope.ICustomTabsCallbackDefault = shapeColorUtilsCompanion;
        }
        if (reusableGraphicsLayerScope.FlutterError) {
            reusableGraphicsLayerScope.ToggleMessageCompanion |= 16384;
            reusableGraphicsLayerScope.FlutterError = false;
        }
        if (!Intrinsics.areEqual(reusableGraphicsLayerScope.WakelockPlusApiCompanion, (Object) null)) {
            reusableGraphicsLayerScope.ToggleMessageCompanion |= 131072;
            reusableGraphicsLayerScope.WakelockPlusApiCompanion = null;
        }
        CompositingStrategy.Companion companion2 = CompositingStrategy.INSTANCE;
        int iColorUtilsCompanion = CompositingStrategy.Companion.ColorUtilsCompanion();
        if (!CompositingStrategy.FlutterError(reusableGraphicsLayerScope.IsEnabledMessage, iColorUtilsCompanion)) {
            reusableGraphicsLayerScope.ToggleMessageCompanion |= 32768;
            reusableGraphicsLayerScope.IsEnabledMessage = iColorUtilsCompanion;
        }
        Size.Companion companion3 = Size.INSTANCE;
        reusableGraphicsLayerScope.CoroutineDebuggingKt = Size.Companion.IsEnabledMessage();
        reusableGraphicsLayerScope.ToggleMessageCompanion = 0;
        reusableGraphicsLayerScope.Messages_gKt = getIEngagementSignalsCallback().WakelockPlusApi;
        reusableGraphicsLayerScope.CoroutineDebuggingKt = IntSizeKt.IsEnabledMessageCompanion(getColorUtilsCompanion());
        LayoutNodeKt.IsEnabledMessage(getIEngagementSignalsCallback()).getWrite().ColorUtilsCompanion.ColorUtilsCompanion(this, CoroutineDebuggingKt, new Function0<Unit>() { // from class: androidx.compose.ui.node.NodeCoordinator$updateLayerParameters$1
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Unit invoke() {
                FlutterError();
                return Unit.INSTANCE;
            }

            public final void FlutterError() {
                function1.invoke(NodeCoordinator._CREATION);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }
        });
        LayerPositionalProperties layerPositionalProperties = this.ICustomTabsServiceStubProxy;
        if (layerPositionalProperties == null) {
            layerPositionalProperties = new LayerPositionalProperties();
            this.ICustomTabsServiceStubProxy = layerPositionalProperties;
        }
        ReusableGraphicsLayerScope reusableGraphicsLayerScope2 = reusableGraphicsLayerScope;
        layerPositionalProperties.IsEnabledMessageCompanion = reusableGraphicsLayerScope2.getWakelockPlusApiCompanioncodec2();
        layerPositionalProperties.WakelockPlusApi = reusableGraphicsLayerScope2.getWakelockPlusApiCompanionExternalSyntheticLambda1();
        layerPositionalProperties.WakelockPlusApiCompanion = reusableGraphicsLayerScope2.getICustomTabsCallbackStub();
        layerPositionalProperties.ToggleMessage = reusableGraphicsLayerScope2.getICustomTabsServiceDefault();
        layerPositionalProperties.ColorUtilsCompanion = reusableGraphicsLayerScope2.getWakelockPlusApiCodec();
        layerPositionalProperties.IsEnabledMessage = reusableGraphicsLayerScope2.getArtificialStackFrames();
        layerPositionalProperties.FlutterError = reusableGraphicsLayerScope2.getWakelockPlusApiCompanionExternalSyntheticLambda0();
        layerPositionalProperties.ColorUtils = reusableGraphicsLayerScope2.getIsEnabledMessageCompanion();
        layerPositionalProperties.ToggleMessageCompanion = reusableGraphicsLayerScope2.get_BOUNDARY();
        ownedLayer.IsEnabledMessage(reusableGraphicsLayerScope, getIEngagementSignalsCallback()._BOUNDARY, getIEngagementSignalsCallback().WakelockPlusApi);
        this.ICustomTabsService = reusableGraphicsLayerScope.FlutterError;
        this.WakelockPlusApiCompanion = reusableGraphicsLayerScope.ColorUtils;
        if (!z || (owner = getIEngagementSignalsCallback().IEngagementSignalsCallback) == null) {
            return;
        }
        owner.FlutterError(getIEngagementSignalsCallback());
    }

    public final long ToggleMessage(long j) {
        long jFlutterError = IntOffsetKt.FlutterError(j, this.WakelockPlusApiCompanioncodec2);
        OwnedLayer ownedLayer = this.Messages_gKt;
        return ownedLayer != null ? ownedLayer.IsEnabledMessageCompanion(jFlutterError, true) : jFlutterError;
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public final void ICustomTabsService() {
        FlutterError(this.WakelockPlusApiCompanioncodec2, this.WakelockPlusApiCompanionExternalSyntheticLambda0, this.ArtificialStackFrames);
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public final LayoutCoordinates IsEnabledMessage() {
        if (!getColorUtils().getToggleMessage()) {
            throw new IllegalStateException("LayoutCoordinate operations are only valid when isAttached is true".toString());
        }
        getIEngagementSignalsCallback().getICustomTabsCallback().ColorUtils();
        return this.WakelockPlusApiCodec;
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public final LayoutCoordinates p_() {
        if (!getColorUtils().getToggleMessage()) {
            throw new IllegalStateException("LayoutCoordinate operations are only valid when isAttached is true".toString());
        }
        getIEngagementSignalsCallback().getICustomTabsCallback().ColorUtils();
        return getIEngagementSignalsCallback().ICustomTabsCallback_Parcel.WakelockPlusApiCompanion.WakelockPlusApiCodec;
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public final Rect ColorUtilsCompanion(LayoutCoordinates layoutCoordinates, boolean z) {
        if (!getColorUtils().getToggleMessage()) {
            throw new IllegalStateException("LayoutCoordinate operations are only valid when isAttached is true".toString());
        }
        if (!layoutCoordinates.Messages_gKt()) {
            StringBuilder sb = new StringBuilder("LayoutCoordinates ");
            sb.append(layoutCoordinates);
            sb.append(" is not attached!");
            throw new IllegalStateException(sb.toString().toString());
        }
        NodeCoordinator nodeCoordinatorIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutCoordinates);
        nodeCoordinatorIsEnabledMessageCompanion.getIEngagementSignalsCallback().getICustomTabsCallback().ColorUtils();
        NodeCoordinator nodeCoordinatorColorUtils = ColorUtils(nodeCoordinatorIsEnabledMessageCompanion);
        MutableRect mutableRect = this.ICustomTabsCallbackStubProxy;
        if (mutableRect == null) {
            mutableRect = new MutableRect();
            this.ICustomTabsCallbackStubProxy = mutableRect;
        }
        mutableRect.FlutterError = 0.0f;
        mutableRect.IsEnabledMessage = 0.0f;
        mutableRect.IsEnabledMessageCompanion = IntSize.ColorUtilsCompanion(layoutCoordinates.ToggleMessageCompanion());
        mutableRect.ColorUtilsCompanion = IntSize.IsEnabledMessageCompanion(layoutCoordinates.ToggleMessageCompanion());
        while (nodeCoordinatorIsEnabledMessageCompanion != nodeCoordinatorColorUtils) {
            nodeCoordinatorIsEnabledMessageCompanion.FlutterError(mutableRect, z, false);
            if (mutableRect.FlutterError()) {
                Rect.Companion companion = Rect.INSTANCE;
                return Rect.Companion.ColorUtilsCompanion();
            }
            nodeCoordinatorIsEnabledMessageCompanion = nodeCoordinatorIsEnabledMessageCompanion.WakelockPlusApiCodec;
            Intrinsics.checkNotNull(nodeCoordinatorIsEnabledMessageCompanion);
        }
        ColorUtils(nodeCoordinatorColorUtils, mutableRect, z);
        return MutableRectKt.IsEnabledMessageCompanion(mutableRect);
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public final long IsEnabledMessage(long j) {
        if (!getColorUtils().getToggleMessage()) {
            throw new IllegalStateException("LayoutCoordinate operations are only valid when isAttached is true".toString());
        }
        getIEngagementSignalsCallback().getICustomTabsCallback().ColorUtils();
        for (NodeCoordinator nodeCoordinator = this; nodeCoordinator != null; nodeCoordinator = nodeCoordinator.WakelockPlusApiCodec) {
            OwnedLayer ownedLayer = nodeCoordinator.Messages_gKt;
            if (ownedLayer != null) {
                j = ownedLayer.IsEnabledMessageCompanion(j, false);
            }
            j = IntOffsetKt.IsEnabledMessage(j, nodeCoordinator.WakelockPlusApiCompanioncodec2);
        }
        return j;
    }

    public final Rect IPostMessageService_Parcel() {
        if (!getColorUtils().getToggleMessage()) {
            Rect.Companion companion = Rect.INSTANCE;
            return Rect.Companion.ColorUtilsCompanion();
        }
        LayoutCoordinates layoutCoordinatesIsEnabledMessage = LayoutCoordinatesKt.IsEnabledMessage(this);
        MutableRect mutableRect = this.ICustomTabsCallbackStubProxy;
        if (mutableRect == null) {
            mutableRect = new MutableRect();
            this.ICustomTabsCallbackStubProxy = mutableRect;
        }
        long jWakelockPlusApi = WakelockPlusApi(this.IEngagementSignalsCallbackDefault.d_(getIEngagementSignalsCallback().IEngagementSignalsCallbackDefault.FlutterError()));
        mutableRect.FlutterError = -Size.IsEnabledMessage(jWakelockPlusApi);
        mutableRect.IsEnabledMessage = -Size.FlutterError(jWakelockPlusApi);
        mutableRect.IsEnabledMessageCompanion = WakelockPlusApiCompanioncodec2() + Size.IsEnabledMessage(jWakelockPlusApi);
        mutableRect.ColorUtilsCompanion = ToggleMessage() + Size.FlutterError(jWakelockPlusApi);
        NodeCoordinator nodeCoordinator = this;
        while (nodeCoordinator != layoutCoordinatesIsEnabledMessage) {
            nodeCoordinator.FlutterError(mutableRect, false, true);
            if (mutableRect.FlutterError()) {
                Rect.Companion companion2 = Rect.INSTANCE;
                return Rect.Companion.ColorUtilsCompanion();
            }
            nodeCoordinator = nodeCoordinator.WakelockPlusApiCodec;
            Intrinsics.checkNotNull(nodeCoordinator);
        }
        return MutableRectKt.IsEnabledMessageCompanion(mutableRect);
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public final long IsEnabledMessageCompanion(long j) {
        if (!getColorUtils().getToggleMessage()) {
            throw new IllegalStateException("LayoutCoordinate operations are only valid when isAttached is true".toString());
        }
        LayoutCoordinates layoutCoordinatesIsEnabledMessage = LayoutCoordinatesKt.IsEnabledMessage(this);
        return IsEnabledMessage(layoutCoordinatesIsEnabledMessage, Offset.ColorUtilsCompanion(LayoutNodeKt.IsEnabledMessage(getIEngagementSignalsCallback()).ColorUtilsCompanion(j), LayoutCoordinatesKt.ColorUtilsCompanion(layoutCoordinatesIsEnabledMessage)));
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    /* JADX INFO: renamed from: ICustomTabsCallbackStubProxy, reason: from getter */
    public final long getWakelockPlusApiCodec() {
        return this.WakelockPlusApiCompanioncodec2;
    }

    @Override // androidx.compose.ui.node.MeasureScopeWithLayoutNode
    /* JADX INFO: renamed from: WakelockPlusApi, reason: from getter */
    public LayoutNode getIEngagementSignalsCallback() {
        return this.IEngagementSignalsCallback;
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public final boolean ICustomTabsCallback() {
        return this.ToggleMessage != null;
    }
}
