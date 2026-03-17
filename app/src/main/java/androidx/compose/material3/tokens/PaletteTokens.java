package androidx.compose.material3.tokens;

import androidx.compose.ui.graphics.Color;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import com.google.apphosting.datastore.testing.DatastoreTestTrace;
import kotlin.Metadata;
import kotlin.ULong;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b_\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0006ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006ø\u0001\u0000¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00048\u0007ø\u0001\u0000¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\t\u0010\nR\u001d\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\u0007\u0010\nR\u001d\u0010\u000b\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\b\b\u0010\nR\u001d\u0010\u000e\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000b\u0010\nR\u001d\u0010\u000f\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\u0005\u0010\nR\u0017\u0010\r\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0010\u0010\u0006R\u0017\u0010\u0010\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u000f\u0010\u0006R\u0017\u0010\f\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0011\u0010\u0006R\u001d\u0010\u0012\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0012\u0010\u0006\u001a\u0004\b\r\u0010\nR\u001d\u0010\u0014\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0010\u0010\nR\u0017\u0010\u0011\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0015\u0010\u0006R\u0017\u0010\u0013\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0014\u0010\u0006R\u001d\u0010\u0015\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0016\u0010\u0006\u001a\u0004\b\u000e\u0010\nR\u001d\u0010\u0018\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u000f\u0010\nR\u001d\u0010\u0019\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\f\u0010\nR\u001d\u0010\u0017\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0018\u0010\u0006\u001a\u0004\b\u0014\u0010\nR\u001d\u0010\u0016\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u001a\u0010\u0006\u001a\u0004\b\u0013\u0010\nR\u001d\u0010\u001a\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u001b\u0010\u0006\u001a\u0004\b\u0011\u0010\nR\u001d\u0010\u001c\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u001c\u0010\u0006\u001a\u0004\b\u0015\u0010\nR\u001d\u0010\u001b\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u001d\u0010\u0006\u001a\u0004\b\u0012\u0010\nR\u001d\u0010\u001e\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u001e\u0010\u0006\u001a\u0004\b\u0019\u0010\nR\u001d\u0010\u001d\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u001f\u0010\u0006\u001a\u0004\b\u0018\u0010\nR\u001d\u0010\u001f\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b \u0010\u0006\u001a\u0004\b\u0016\u0010\nR\u001d\u0010\"\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b!\u0010\u0006\u001a\u0004\b\u0017\u0010\nR\u001d\u0010!\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b#\u0010\u0006\u001a\u0004\b\u001a\u0010\nR\u001d\u0010$\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\"\u0010\u0006\u001a\u0004\b\u001e\u0010\nR\u001d\u0010#\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b$\u0010\u0006\u001a\u0004\b\u001f\u0010\nR\u001d\u0010 \u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b%\u0010\u0006\u001a\u0004\b\u001d\u0010\nR\u001d\u0010&\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b&\u0010\u0006\u001a\u0004\b\u001b\u0010\nR\u001d\u0010%\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b'\u0010\u0006\u001a\u0004\b\u001c\u0010\nR\u001d\u0010)\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b(\u0010\u0006\u001a\u0004\b\"\u0010\nR\u001d\u0010'\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b)\u0010\u0006\u001a\u0004\b \u0010\nR\u001d\u0010(\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b*\u0010\u0006\u001a\u0004\b$\u0010\nR\u001d\u0010,\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b+\u0010\u0006\u001a\u0004\b!\u0010\nR\u001d\u0010+\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b,\u0010\u0006\u001a\u0004\b#\u0010\nR\u001d\u0010.\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b-\u0010\u0006\u001a\u0004\b%\u0010\nR\u001d\u0010-\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b.\u0010\u0006\u001a\u0004\b'\u0010\nR\u001d\u0010*\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b/\u0010\u0006\u001a\u0004\b)\u0010\nR\u001d\u00101\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b0\u0010\u0006\u001a\u0004\b&\u0010\nR\u001d\u00102\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b2\u0010\u0006\u001a\u0004\b(\u0010\nR\u001d\u00103\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b1\u0010\u0006\u001a\u0004\b-\u0010\nR\u001d\u00100\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b3\u0010\u0006\u001a\u0004\b,\u0010\nR\u001d\u0010/\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b4\u0010\u0006\u001a\u0004\b*\u0010\nR\u001d\u00106\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b5\u0010\u0006\u001a\u0004\b+\u0010\nR\u001d\u00105\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b6\u0010\u0006\u001a\u0004\b.\u0010\nR\u001d\u00107\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b7\u0010\u0006\u001a\u0004\b3\u0010\nR\u001d\u00108\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b8\u0010\u0006\u001a\u0004\b2\u0010\nR\u001d\u00104\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b9\u0010\u0006\u001a\u0004\b/\u0010\nR\u001d\u0010;\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b:\u0010\u0006\u001a\u0004\b0\u0010\nR\u001d\u0010=\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b<\u0010\u0006\u001a\u0004\b1\u0010\nR\u001d\u00109\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b;\u0010\u0006\u001a\u0004\b4\u0010\nR\u001d\u0010<\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b=\u0010\u0006\u001a\u0004\b5\u0010\nR\u001d\u0010:\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b>\u0010\u0006\u001a\u0004\b8\u0010\nR\u001d\u0010@\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b?\u0010\u0006\u001a\u0004\b7\u0010\nR\u001d\u0010A\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\bA\u0010\u0006\u001a\u0004\b6\u0010\nR\u001d\u0010>\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b@\u0010\u0006\u001a\u0004\b;\u0010\nR\u001d\u0010B\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\bB\u0010\u0006\u001a\u0004\b:\u0010\nR\u001d\u0010?\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\bC\u0010\u0006\u001a\u0004\b=\u0010\nR\u001d\u0010E\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\bD\u0010\u0006\u001a\u0004\b<\u0010\nR\u001d\u0010G\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\bF\u0010\u0006\u001a\u0004\b9\u0010\nR\u001d\u0010D\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\bG\u0010\u0006\u001a\u0004\bA\u0010\nR\u001d\u0010C\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\bE\u0010\u0006\u001a\u0004\b>\u0010\nR\u001d\u0010F\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\bH\u0010\u0006\u001a\u0004\b?\u0010\nR\u001d\u0010J\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\bI\u0010\u0006\u001a\u0004\b@\u0010\nR\u001d\u0010I\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\bK\u0010\u0006\u001a\u0004\bB\u0010\nR\u001d\u0010L\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\bL\u0010\u0006\u001a\u0004\bG\u0010\nR\u001d\u0010H\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\bJ\u0010\u0006\u001a\u0004\bF\u0010\nR\u001d\u0010K\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\bM\u0010\u0006\u001a\u0004\bD\u0010\nR\u001d\u0010O\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\bN\u0010\u0006\u001a\u0004\bC\u0010\nR\u001d\u0010N\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\bO\u0010\u0006\u001a\u0004\bE\u0010\nR\u001d\u0010P\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\bP\u0010\u0006\u001a\u0004\bL\u0010\nR\u001d\u0010Q\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\bQ\u0010\u0006\u001a\u0004\bJ\u0010\nR\u001d\u0010M\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\bR\u0010\u0006\u001a\u0004\bH\u0010\nR\u001d\u0010T\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\bS\u0010\u0006\u001a\u0004\bK\u0010\nR\u001d\u0010V\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\bU\u0010\u0006\u001a\u0004\bI\u0010\nR\u001d\u0010S\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\bV\u0010\u0006\u001a\u0004\bQ\u0010\nR\u001d\u0010U\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\bT\u0010\u0006\u001a\u0004\bM\u0010\nR\u001d\u0010R\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\bW\u0010\u0006\u001a\u0004\bN\u0010\nR\u001d\u0010Y\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\bX\u0010\u0006\u001a\u0004\bP\u0010\nR\u001d\u0010Z\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\bZ\u0010\u0006\u001a\u0004\bO\u0010\nR\u001d\u0010[\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\bY\u0010\u0006\u001a\u0004\bT\u0010\nR\u001d\u0010W\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b[\u0010\u0006\u001a\u0004\bV\u0010\nR\u001d\u0010X\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\\\u0010\u0006\u001a\u0004\bS\u0010\nR\u001d\u0010^\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b]\u0010\u0006\u001a\u0004\bR\u0010\nR\u001d\u0010\\\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b_\u0010\u0006\u001a\u0004\bU\u0010\nR\u001d\u0010`\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b^\u0010\u0006\u001a\u0004\bX\u0010\nR\u001d\u0010_\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b`\u0010\u0006\u001a\u0004\bY\u0010\nR\u001d\u0010]\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\ba\u0010\u0006\u001a\u0004\bW\u0010\nR\u0017\u0010c\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\bb\u0010\u0006\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/material3/tokens/PaletteTokens;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/Color;", "ColorUtils", "J", "IsEnabledMessage", "FlutterError", "IsEnabledMessageCompanion", "()J", "ColorUtilsCompanion", "ToggleMessageCompanion", "WakelockPlusApi", "WakelockPlusApiCompanion", "ToggleMessage", "Messages_gKt", "WakelockPlusApiCodec", "WakelockPlusApiCompanionExternalSyntheticLambda1", "WakelockPlusApiCompanioncodec2", "ArtificialStackFrames", "WakelockPlusApiCompanionExternalSyntheticLambda0", "ICustomTabsCallback", "CoroutineDebuggingKt", "ICustomTabsCallbackDefault", "_BOUNDARY", "_CREATION", "ICustomTabsCallbackStubProxy", "ICustomTabsCallback_Parcel", "ICustomTabsService", "ICustomTabsServiceDefault", "ICustomTabsCallbackStub", "IEngagementSignalsCallback", "IEngagementSignalsCallbackDefault", "ICustomTabsServiceStub", "ICustomTabsService_Parcel", "ICustomTabsServiceStubProxy", "IEngagementSignalsCallback_Parcel", "IPostMessageServiceDefault", "IEngagementSignalsCallbackStubProxy", "IEngagementSignalsCallbackStub", "IPostMessageService", "IPostMessageServiceStub", "ITrustedWebActivityCallbackDefault", "ITrustedWebActivityCallback", "IPostMessageService_Parcel", "IPostMessageServiceStubProxy", "ITrustedWebActivityCallback_Parcel", "ITrustedWebActivityService", "ITrustedWebActivityServiceDefault", "ITrustedWebActivityCallbackStub", "ITrustedWebActivityCallbackStubProxy", "INotificationSideChannelDefault", "ITrustedWebActivityServiceStub", "ITrustedWebActivityServiceStubProxy", "INotificationSideChannel", "ITrustedWebActivityService_Parcel", "RemoteActionCompatParcelizer", "read", "INotificationSideChannelStubProxy", "INotificationSideChannelStub", "INotificationSideChannel_Parcel", "AudioAttributesImplApi21Parcelizer", "write", "AudioAttributesImplApi26Parcelizer", "IconCompatParcelizer", "AudioAttributesCompatParcelizer", "AudioAttributesImplBaseParcelizer", "MediaBrowserCompat", "MediaBrowserCompatApi21Impl", "MediaBrowserCompatConnectionCallback", "MediaBrowserCompatCallbackHandler", "MediaBrowserCompatConnectionCallbackConnectionCallbackInternal", "MediaBrowserCompatConnectionCallbackConnectionCallbackApi21", "MediaBrowserCompatCustomActionResultReceiver", "MediaBrowserCompatItemCallback", "MediaBrowserCompatCustomActionCallback", "MediaBrowserCompatMediaBrowserImpl", "MediaBrowserCompatMediaBrowserImplApi21", "MediaBrowserCompatMediaBrowserImplApi211", "MediaBrowserCompatItemCallbackItemCallbackApi23", "MediaBrowserCompatItemReceiver", "MediaBrowserCompatMediaBrowserImplApi215", "MediaBrowserCompatMediaBrowserImplApi214", "MediaBrowserCompatMediaBrowserImplApi216", "MediaBrowserCompatMediaBrowserImplApi213", "MediaBrowserCompatMediaBrowserImplApi212", "MediaBrowserCompatMediaBrowserImplApi26", "MediaBrowserCompatMediaBrowserImplApi23", "MediaBrowserCompatMediaBrowserImplBase1", "MediaBrowserCompatMediaBrowserImplApi217", "MediaBrowserCompatMediaBrowserImplBase", "MediaBrowserCompatMediaBrowserImplBase6", "MediaBrowserCompatMediaBrowserImplBase5", "MediaBrowserCompatMediaBrowserImplBase3", "MediaBrowserCompatMediaBrowserImplBase2", "MediaBrowserCompatMediaBrowserImplBase4", "MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection2", "MediaBrowserCompatMediaBrowserServiceCallbackImpl", "MediaBrowserCompatMediaItem"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PaletteTokens {
    public static final PaletteTokens INSTANCE = new PaletteTokens();

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private static final long IsEnabledMessage = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((0 & 255) << 16) | (-16777216)) | ((0 & 255) << 8)) | (0 & 255)) << 32));
    private static final long FlutterError = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((0 & 255) << 16) | (-16777216)) | ((0 & 255) << 8)) | (0 & 255)) << 32));

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private static final long IsEnabledMessageCompanion = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((65 & 255) << 16) | (-16777216)) | ((14 & 255) << 8)) | (11 & 255)) << 32));

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private static final long ColorUtils = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((255 & 255) << 16) | (-16777216)) | ((255 & 255) << 8)) | (255 & 255)) << 32));

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private static final long ColorUtilsCompanion = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((96 & 255) << 16) | (-16777216)) | ((20 & 255) << 8)) | (16 & 255)) << 32));

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private static final long WakelockPlusApiCompanion = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((140 & 255) << 16) | (-16777216)) | ((29 & 255) << 8)) | (24 & 255)) << 32));

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private static final long ToggleMessage = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((179 & 255) << 16) | (-16777216)) | ((38 & 255) << 8)) | (30 & 255)) << 32));

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private static final long WakelockPlusApi = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((220 & 255) << 16) | (-16777216)) | ((54 & 255) << 8)) | (46 & 255)) << 32));

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private static final long Messages_gKt = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((228 & 255) << 16) | (-16777216)) | ((105 & 255) << 8)) | (98 & 255)) << 32));

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private static final long ToggleMessageCompanion = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((236 & 255) << 16) | (-16777216)) | ((146 & 255) << 8)) | (142 & 255)) << 32));
    private static final long WakelockPlusApiCompanionExternalSyntheticLambda1 = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((242 & 255) << 16) | (-16777216)) | ((184 & 255) << 8)) | (181 & 255)) << 32));

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private static final long ArtificialStackFrames = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((249 & 255) << 16) | (-16777216)) | ((222 & 255) << 8)) | (220 & 255)) << 32));

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private static final long WakelockPlusApiCodec = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((252 & 255) << 16) | (-16777216)) | ((238 & 255) << 8)) | (238 & 255)) << 32));

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private static final long WakelockPlusApiCompanioncodec2 = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((255 & 255) << 16) | (-16777216)) | ((251 & 255) << 8)) | (249 & 255)) << 32));

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private static final long WakelockPlusApiCompanionExternalSyntheticLambda0 = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((0 & 255) << 16) | (-16777216)) | ((0 & 255) << 8)) | (0 & 255)) << 32));

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    private static final long ICustomTabsCallbackDefault = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((28 & 255) << 16) | (-16777216)) | ((27 & 255) << 8)) | (31 & 255)) << 32));
    private static final long _BOUNDARY = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((255 & 255) << 16) | (-16777216)) | ((255 & 255) << 8)) | (255 & 255)) << 32));

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private static final long CoroutineDebuggingKt = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((32 & 255) << 16) | (-16777216)) | ((31 & 255) << 8)) | (35 & 255)) << 32));

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    private static final long ICustomTabsCallback = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((43 & 255) << 16) | (-16777216)) | ((41 & 255) << 8)) | (45 & 255)) << 32));

    /* JADX INFO: renamed from: ICustomTabsCallbackStubProxy, reason: from kotlin metadata */
    private static final long _CREATION = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((49 & 255) << 16) | (-16777216)) | ((48 & 255) << 8)) | (51 & 255)) << 32));
    private static final long ICustomTabsCallback_Parcel = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((49 & 255) << 16) | (-16777216)) | ((48 & 255) << 8)) | (51 & 255)) << 32));

    /* JADX INFO: renamed from: ICustomTabsService, reason: from kotlin metadata */
    private static final long ICustomTabsCallbackStubProxy = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((49 & 255) << 16) | (-16777216)) | ((48 & 255) << 8)) | (51 & 255)) << 32));
    private static final long ICustomTabsServiceDefault = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((72 & 255) << 16) | (-16777216)) | ((70 & 255) << 8)) | (73 & 255)) << 32));

    /* JADX INFO: renamed from: ICustomTabsCallbackStub, reason: from kotlin metadata */
    private static final long ICustomTabsService = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((14 & 255) << 16) | (-16777216)) | ((14 & 255) << 8)) | (17 & 255)) << 32));

    /* JADX INFO: renamed from: IEngagementSignalsCallback, reason: from kotlin metadata */
    private static final long ICustomTabsCallbackStub = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((96 & 255) << 16) | (-16777216)) | ((93 & 255) << 8)) | (98 & 255)) << 32));

    /* JADX INFO: renamed from: IEngagementSignalsCallbackDefault, reason: from kotlin metadata */
    private static final long ICustomTabsServiceStub = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((120 & 255) << 16) | (-16777216)) | ((117 & 255) << 8)) | (121 & 255)) << 32));

    /* JADX INFO: renamed from: ICustomTabsService_Parcel, reason: from kotlin metadata */
    private static final long IEngagementSignalsCallbackDefault = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((20 & 255) << 16) | (-16777216)) | ((19 & 255) << 8)) | (23 & 255)) << 32));

    /* JADX INFO: renamed from: ICustomTabsServiceStub, reason: from kotlin metadata */
    private static final long ICustomTabsServiceStubProxy = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((147 & 255) << 16) | (-16777216)) | ((144 & 255) << 8)) | (148 & 255)) << 32));

    /* JADX INFO: renamed from: ICustomTabsServiceStubProxy, reason: from kotlin metadata */
    private static final long ICustomTabsService_Parcel = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((174 & 255) << 16) | (-16777216)) | ((170 & 255) << 8)) | (174 & 255)) << 32));

    /* JADX INFO: renamed from: IEngagementSignalsCallback_Parcel, reason: from kotlin metadata */
    private static final long IEngagementSignalsCallback = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((201 & 255) << 16) | (-16777216)) | ((197 & 255) << 8)) | (DatastoreTestTrace.FirestoreV1Action.DATABASE_CONTENTS_BEFORE_ACTION_FIELD_NUMBER & 255)) << 32));
    private static final long IPostMessageServiceDefault = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((221 & 255) << 16) | (-16777216)) | ((216 & 255) << 8)) | (221 & 255)) << 32));

    /* JADX INFO: renamed from: IEngagementSignalsCallbackStubProxy, reason: from kotlin metadata */
    private static final long IEngagementSignalsCallback_Parcel = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((230 & 255) << 16) | (-16777216)) | ((225 & 255) << 8)) | (229 & 255)) << 32));

    /* JADX INFO: renamed from: IEngagementSignalsCallbackStub, reason: from kotlin metadata */
    private static final long IPostMessageService = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((236 & 255) << 16) | (-16777216)) | ((231 & 255) << 8)) | (236 & 255)) << 32));

    /* JADX INFO: renamed from: IPostMessageService, reason: from kotlin metadata */
    private static final long IEngagementSignalsCallbackStubProxy = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((241 & 255) << 16) | (-16777216)) | ((236 & 255) << 8)) | (241 & 255)) << 32));

    /* JADX INFO: renamed from: IPostMessageServiceStub, reason: from kotlin metadata */
    private static final long IEngagementSignalsCallbackStub = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((244 & 255) << 16) | (-16777216)) | ((239 & 255) << 8)) | (244 & 255)) << 32));

    /* JADX INFO: renamed from: ITrustedWebActivityCallbackDefault, reason: from kotlin metadata */
    private static final long ITrustedWebActivityCallback = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((247 & 255) << 16) | (-16777216)) | ((242 & 255) << 8)) | (247 & 255)) << 32));

    /* JADX INFO: renamed from: ITrustedWebActivityCallback, reason: from kotlin metadata */
    private static final long ITrustedWebActivityCallbackDefault = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((253 & 255) << 16) | (-16777216)) | ((248 & 255) << 8)) | (253 & 255)) << 32));

    /* JADX INFO: renamed from: IPostMessageService_Parcel, reason: from kotlin metadata */
    private static final long IPostMessageServiceStubProxy = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((255 & 255) << 16) | (-16777216)) | ((251 & 255) << 8)) | (254 & 255)) << 32));

    /* JADX INFO: renamed from: IPostMessageServiceStubProxy, reason: from kotlin metadata */
    private static final long IPostMessageService_Parcel = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((0 & 255) << 16) | (-16777216)) | ((0 & 255) << 8)) | (0 & 255)) << 32));

    /* JADX INFO: renamed from: ITrustedWebActivityCallback_Parcel, reason: from kotlin metadata */
    private static final long IPostMessageServiceStub = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((29 & 255) << 16) | (-16777216)) | ((26 & 255) << 8)) | (34 & 255)) << 32));

    /* JADX INFO: renamed from: ITrustedWebActivityService, reason: from kotlin metadata */
    private static final long ITrustedWebActivityServiceDefault = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((255 & 255) << 16) | (-16777216)) | ((255 & 255) << 8)) | (255 & 255)) << 32));
    private static final long ITrustedWebActivityCallbackStub = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((50 & 255) << 16) | (-16777216)) | ((47 & 255) << 8)) | (55 & 255)) << 32));

    /* JADX INFO: renamed from: ITrustedWebActivityServiceDefault, reason: from kotlin metadata */
    private static final long ITrustedWebActivityCallbackStubProxy = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((73 & 255) << 16) | (-16777216)) | ((69 & 255) << 8)) | (79 & 255)) << 32));

    /* JADX INFO: renamed from: ITrustedWebActivityCallbackStubProxy, reason: from kotlin metadata */
    private static final long ITrustedWebActivityService = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((96 & 255) << 16) | (-16777216)) | ((93 & 255) << 8)) | (102 & 255)) << 32));

    /* JADX INFO: renamed from: INotificationSideChannelDefault, reason: from kotlin metadata */
    private static final long ITrustedWebActivityCallback_Parcel = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((121 & 255) << 16) | (-16777216)) | ((116 & 255) << 8)) | (126 & 255)) << 32));

    /* JADX INFO: renamed from: ITrustedWebActivityServiceStub, reason: from kotlin metadata */
    private static final long ITrustedWebActivityServiceStubProxy = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((147 & 255) << 16) | (-16777216)) | ((143 & 255) << 8)) | (153 & 255)) << 32));

    /* JADX INFO: renamed from: ITrustedWebActivityServiceStubProxy, reason: from kotlin metadata */
    private static final long ITrustedWebActivityServiceStub = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((174 & 255) << 16) | (-16777216)) | ((169 & 255) << 8)) | (180 & 255)) << 32));
    private static final long INotificationSideChannel = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((DatastoreTestTrace.FirestoreV1Action.DATABASE_CONTENTS_BEFORE_ACTION_FIELD_NUMBER & 255) << 16) | (-16777216)) | ((196 & 255) << 8)) | (208 & 255)) << 32));
    private static final long ITrustedWebActivityService_Parcel = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((231 & 255) << 16) | (-16777216)) | ((224 & 255) << 8)) | (236 & 255)) << 32));

    /* JADX INFO: renamed from: RemoteActionCompatParcelizer, reason: from kotlin metadata */
    private static final long INotificationSideChannelDefault = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((245 & 255) << 16) | (-16777216)) | ((238 & 255) << 8)) | (250 & 255)) << 32));

    /* JADX INFO: renamed from: read, reason: from kotlin metadata */
    private static final long INotificationSideChannelStubProxy = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((255 & 255) << 16) | (-16777216)) | ((251 & 255) << 8)) | (254 & 255)) << 32));

    /* JADX INFO: renamed from: INotificationSideChannelStub, reason: from kotlin metadata */
    private static final long INotificationSideChannel_Parcel = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((0 & 255) << 16) | (-16777216)) | ((0 & 255) << 8)) | (0 & 255)) << 32));

    /* JADX INFO: renamed from: INotificationSideChannelStubProxy, reason: from kotlin metadata */
    private static final long RemoteActionCompatParcelizer = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((33 & 255) << 16) | (-16777216)) | ((0 & 255) << 8)) | (93 & 255)) << 32));

    /* JADX INFO: renamed from: INotificationSideChannel_Parcel, reason: from kotlin metadata */
    private static final long INotificationSideChannelStub = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((255 & 255) << 16) | (-16777216)) | ((255 & 255) << 8)) | (255 & 255)) << 32));

    /* JADX INFO: renamed from: AudioAttributesImplApi21Parcelizer, reason: from kotlin metadata */
    private static final long read = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((56 & 255) << 16) | (-16777216)) | ((30 & 255) << 8)) | (114 & 255)) << 32));

    /* JADX INFO: renamed from: write, reason: from kotlin metadata */
    private static final long AudioAttributesImplApi26Parcelizer = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((79 & 255) << 16) | (-16777216)) | ((55 & 255) << 8)) | (139 & 255)) << 32));
    private static final long IconCompatParcelizer = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((103 & 255) << 16) | (-16777216)) | ((80 & 255) << 8)) | (164 & 255)) << 32));

    /* JADX INFO: renamed from: AudioAttributesImplApi26Parcelizer, reason: from kotlin metadata */
    private static final long AudioAttributesImplApi21Parcelizer = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((127 & 255) << 16) | (-16777216)) | ((103 & 255) << 8)) | (190 & 255)) << 32));
    private static final long AudioAttributesCompatParcelizer = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((154 & 255) << 16) | (-16777216)) | ((TsExtractor.TS_STREAM_TYPE_HDMV_DTS & 255) << 8)) | (219 & 255)) << 32));

    /* JADX INFO: renamed from: AudioAttributesImplBaseParcelizer, reason: from kotlin metadata */
    private static final long write = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((182 & 255) << 16) | (-16777216)) | ((157 & 255) << 8)) | (248 & 255)) << 32));

    /* JADX INFO: renamed from: MediaBrowserCompat, reason: from kotlin metadata */
    private static final long MediaBrowserCompatApi21Impl = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((208 & 255) << 16) | (-16777216)) | ((188 & 255) << 8)) | (255 & 255)) << 32));

    /* JADX INFO: renamed from: MediaBrowserCompatConnectionCallback, reason: from kotlin metadata */
    private static final long MediaBrowserCompatCallbackHandler = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((234 & 255) << 16) | (-16777216)) | ((221 & 255) << 8)) | (255 & 255)) << 32));

    /* JADX INFO: renamed from: MediaBrowserCompatCallbackHandler, reason: from kotlin metadata */
    private static final long MediaBrowserCompat = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((246 & 255) << 16) | (-16777216)) | ((237 & 255) << 8)) | (255 & 255)) << 32));

    /* JADX INFO: renamed from: MediaBrowserCompatApi21Impl, reason: from kotlin metadata */
    private static final long AudioAttributesImplBaseParcelizer = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((255 & 255) << 16) | (-16777216)) | ((251 & 255) << 8)) | (254 & 255)) << 32));

    /* JADX INFO: renamed from: MediaBrowserCompatConnectionCallbackConnectionCallbackInternal, reason: from kotlin metadata */
    private static final long MediaBrowserCompatConnectionCallback = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((0 & 255) << 16) | (-16777216)) | ((0 & 255) << 8)) | (0 & 255)) << 32));

    /* JADX INFO: renamed from: MediaBrowserCompatConnectionCallbackConnectionCallbackApi21, reason: from kotlin metadata */
    private static final long MediaBrowserCompatCustomActionResultReceiver = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((29 & 255) << 16) | (-16777216)) | ((25 & 255) << 8)) | (43 & 255)) << 32));

    /* JADX INFO: renamed from: MediaBrowserCompatItemCallback, reason: from kotlin metadata */
    private static final long MediaBrowserCompatConnectionCallbackConnectionCallbackApi21 = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((255 & 255) << 16) | (-16777216)) | ((255 & 255) << 8)) | (255 & 255)) << 32));
    private static final long MediaBrowserCompatCustomActionCallback = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((51 & 255) << 16) | (-16777216)) | ((45 & 255) << 8)) | (65 & 255)) << 32));

    /* JADX INFO: renamed from: MediaBrowserCompatCustomActionResultReceiver, reason: from kotlin metadata */
    private static final long MediaBrowserCompatConnectionCallbackConnectionCallbackInternal = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((74 & 255) << 16) | (-16777216)) | ((68 & 255) << 8)) | (88 & 255)) << 32));

    /* JADX INFO: renamed from: MediaBrowserCompatMediaBrowserImpl, reason: from kotlin metadata */
    private static final long MediaBrowserCompatItemCallback = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((98 & 255) << 16) | (-16777216)) | ((91 & 255) << 8)) | (113 & 255)) << 32));

    /* JADX INFO: renamed from: MediaBrowserCompatMediaBrowserImplApi21, reason: from kotlin metadata */
    private static final long MediaBrowserCompatMediaBrowserImplApi211 = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((122 & 255) << 16) | (-16777216)) | ((114 & 255) << 8)) | (137 & 255)) << 32));

    /* JADX INFO: renamed from: MediaBrowserCompatMediaBrowserImplApi211, reason: from kotlin metadata */
    private static final long MediaBrowserCompatMediaBrowserImplApi21 = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((149 & 255) << 16) | (-16777216)) | ((141 & 255) << 8)) | (165 & 255)) << 32));
    private static final long MediaBrowserCompatItemCallbackItemCallbackApi23 = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((176 & 255) << 16) | (-16777216)) | ((167 & 255) << 8)) | (192 & 255)) << 32));
    private static final long MediaBrowserCompatItemReceiver = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((204 & 255) << 16) | (-16777216)) | ((194 & 255) << 8)) | (220 & 255)) << 32));

    /* JADX INFO: renamed from: MediaBrowserCompatMediaBrowserImplApi215, reason: from kotlin metadata */
    private static final long MediaBrowserCompatMediaBrowserImpl = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((232 & 255) << 16) | (-16777216)) | ((222 & 255) << 8)) | (248 & 255)) << 32));

    /* JADX INFO: renamed from: MediaBrowserCompatMediaBrowserImplApi214, reason: from kotlin metadata */
    private static final long MediaBrowserCompatMediaBrowserImplApi216 = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((246 & 255) << 16) | (-16777216)) | ((237 & 255) << 8)) | (255 & 255)) << 32));

    /* JADX INFO: renamed from: MediaBrowserCompatMediaBrowserImplApi213, reason: from kotlin metadata */
    private static final long MediaBrowserCompatMediaBrowserImplApi212 = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((255 & 255) << 16) | (-16777216)) | ((251 & 255) << 8)) | (254 & 255)) << 32));

    /* JADX INFO: renamed from: MediaBrowserCompatMediaBrowserImplApi212, reason: from kotlin metadata */
    private static final long MediaBrowserCompatMediaBrowserImplApi214 = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((0 & 255) << 16) | (-16777216)) | ((0 & 255) << 8)) | (0 & 255)) << 32));

    /* JADX INFO: renamed from: MediaBrowserCompatMediaBrowserImplApi216, reason: from kotlin metadata */
    private static final long MediaBrowserCompatMediaBrowserImplApi213 = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((49 & 255) << 16) | (-16777216)) | ((17 & 255) << 8)) | (29 & 255)) << 32));

    /* JADX INFO: renamed from: MediaBrowserCompatMediaBrowserImplApi26, reason: from kotlin metadata */
    private static final long MediaBrowserCompatMediaBrowserImplApi215 = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((255 & 255) << 16) | (-16777216)) | ((255 & 255) << 8)) | (255 & 255)) << 32));

    /* JADX INFO: renamed from: MediaBrowserCompatMediaBrowserImplApi23, reason: from kotlin metadata */
    private static final long MediaBrowserCompatMediaBrowserImplBase1 = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((73 & 255) << 16) | (-16777216)) | ((37 & 255) << 8)) | (50 & 255)) << 32));
    private static final long MediaBrowserCompatMediaBrowserImplApi217 = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((99 & 255) << 16) | (-16777216)) | ((59 & 255) << 8)) | (72 & 255)) << 32));

    /* JADX INFO: renamed from: MediaBrowserCompatMediaBrowserImplBase1, reason: from kotlin metadata */
    private static final long MediaBrowserCompatMediaBrowserImplBase = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((125 & 255) << 16) | (-16777216)) | ((82 & 255) << 8)) | (96 & 255)) << 32));

    /* JADX INFO: renamed from: MediaBrowserCompatMediaBrowserImplBase, reason: from kotlin metadata */
    private static final long MediaBrowserCompatMediaBrowserImplApi26 = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((152 & 255) << 16) | (-16777216)) | ((105 & 255) << 8)) | (119 & 255)) << 32));

    /* JADX INFO: renamed from: MediaBrowserCompatMediaBrowserImplBase6, reason: from kotlin metadata */
    private static final long MediaBrowserCompatMediaBrowserImplApi23 = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((181 & 255) << 16) | (-16777216)) | ((131 & 255) << 8)) | (146 & 255)) << 32));

    /* JADX INFO: renamed from: MediaBrowserCompatMediaBrowserImplBase5, reason: from kotlin metadata */
    private static final long MediaBrowserCompatMediaBrowserImplBase3 = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((210 & 255) << 16) | (-16777216)) | ((157 & 255) << 8)) | (TsExtractor.TS_STREAM_TYPE_AC4 & 255)) << 32));

    /* JADX INFO: renamed from: MediaBrowserCompatMediaBrowserImplBase2, reason: from kotlin metadata */
    private static final long MediaBrowserCompatMediaBrowserImplBase6 = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((239 & 255) << 16) | (-16777216)) | ((184 & 255) << 8)) | (200 & 255)) << 32));

    /* JADX INFO: renamed from: MediaBrowserCompatMediaBrowserImplBase3, reason: from kotlin metadata */
    private static final long MediaBrowserCompatMediaBrowserImplBase4 = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((255 & 255) << 16) | (-16777216)) | ((216 & 255) << 8)) | (228 & 255)) << 32));

    /* JADX INFO: renamed from: MediaBrowserCompatMediaBrowserImplBase4, reason: from kotlin metadata */
    private static final long MediaBrowserCompatMediaBrowserImplBase2 = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((255 & 255) << 16) | (-16777216)) | ((236 & 255) << 8)) | (241 & 255)) << 32));

    /* JADX INFO: renamed from: MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection2, reason: from kotlin metadata */
    private static final long MediaBrowserCompatMediaBrowserImplBase5 = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((255 & 255) << 16) | (-16777216)) | ((251 & 255) << 8)) | (250 & 255)) << 32));

    /* JADX INFO: renamed from: MediaBrowserCompatMediaBrowserServiceCallbackImpl, reason: from kotlin metadata */
    private static final long MediaBrowserCompatMediaItem = Color.ToggleMessageCompanion(ULong.m2050constructorimpl(ULong.m2050constructorimpl(((((255 & 255) << 16) | (-16777216)) | ((255 & 255) << 8)) | (255 & 255)) << 32));

    private PaletteTokens() {
    }

    public static long MediaBrowserCompatMediaBrowserImplApi26() {
        return MediaBrowserCompatMediaBrowserImplBase5;
    }

    public static long MediaBrowserCompatMediaBrowserImplBase1() {
        return MediaBrowserCompatMediaBrowserImplBase2;
    }

    public static long MediaBrowserCompatMediaBrowserImplApi23() {
        return MediaBrowserCompatMediaBrowserImplBase4;
    }

    public static long MediaBrowserCompatMediaBrowserImplApi213() {
        return MediaBrowserCompatMediaBrowserImplBase6;
    }

    public static long MediaBrowserCompatMediaBrowserImplApi215() {
        return MediaBrowserCompatMediaBrowserImplBase3;
    }

    public static long MediaBrowserCompatMediaBrowserImplApi214() {
        return MediaBrowserCompatMediaBrowserImplApi23;
    }

    public static long MediaBrowserCompatMediaBrowserImplApi212() {
        return MediaBrowserCompatMediaBrowserImplApi26;
    }

    public static long MediaBrowserCompatMediaBrowserImplApi216() {
        return MediaBrowserCompatMediaBrowserImplBase;
    }

    public static long MediaBrowserCompatMediaBrowserImplApi211() {
        return MediaBrowserCompatMediaBrowserImplApi217;
    }

    public static long MediaBrowserCompatItemCallbackItemCallbackApi23() {
        return MediaBrowserCompatMediaBrowserImplBase1;
    }

    public static long MediaBrowserCompatMediaBrowserImplApi21() {
        return MediaBrowserCompatMediaBrowserImplApi215;
    }

    public static long MediaBrowserCompatMediaBrowserImpl() {
        return MediaBrowserCompatMediaBrowserImplApi213;
    }

    public static long MediaBrowserCompatItemReceiver() {
        return MediaBrowserCompatMediaBrowserImplApi214;
    }

    public static long MediaBrowserCompatConnectionCallbackConnectionCallbackApi21() {
        return MediaBrowserCompatMediaBrowserImplApi212;
    }

    public static long MediaBrowserCompatItemCallback() {
        return MediaBrowserCompatMediaBrowserImplApi216;
    }

    public static long MediaBrowserCompatConnectionCallbackConnectionCallbackInternal() {
        return MediaBrowserCompatMediaBrowserImpl;
    }

    public static long MediaBrowserCompatCustomActionResultReceiver() {
        return MediaBrowserCompatItemReceiver;
    }

    public static long MediaBrowserCompatCustomActionCallback() {
        return MediaBrowserCompatItemCallbackItemCallbackApi23;
    }

    public static long MediaBrowserCompatApi21Impl() {
        return MediaBrowserCompatMediaBrowserImplApi21;
    }

    public static long AudioAttributesImplBaseParcelizer() {
        return MediaBrowserCompatMediaBrowserImplApi211;
    }

    public static long MediaBrowserCompat() {
        return MediaBrowserCompatItemCallback;
    }

    public static long MediaBrowserCompatConnectionCallback() {
        return MediaBrowserCompatConnectionCallbackConnectionCallbackInternal;
    }

    public static long MediaBrowserCompatCallbackHandler() {
        return MediaBrowserCompatCustomActionCallback;
    }

    public static long AudioAttributesCompatParcelizer() {
        return MediaBrowserCompatConnectionCallbackConnectionCallbackApi21;
    }

    public static long AudioAttributesImplApi26Parcelizer() {
        return MediaBrowserCompatCustomActionResultReceiver;
    }

    public static long write() {
        return MediaBrowserCompatConnectionCallback;
    }

    public static long AudioAttributesImplApi21Parcelizer() {
        return AudioAttributesImplBaseParcelizer;
    }

    public static long IconCompatParcelizer() {
        return MediaBrowserCompat;
    }

    public static long RemoteActionCompatParcelizer() {
        return MediaBrowserCompatCallbackHandler;
    }

    public static long INotificationSideChannelStub() {
        return MediaBrowserCompatApi21Impl;
    }

    public static long INotificationSideChannel_Parcel() {
        return write;
    }

    public static long read() {
        return AudioAttributesCompatParcelizer;
    }

    public static long INotificationSideChannelStubProxy() {
        return AudioAttributesImplApi21Parcelizer;
    }

    public static long ITrustedWebActivityServiceStubProxy() {
        return IconCompatParcelizer;
    }

    public static long INotificationSideChannel() {
        return AudioAttributesImplApi26Parcelizer;
    }

    public static long ITrustedWebActivityService_Parcel() {
        return read;
    }

    public static long ITrustedWebActivityServiceStub() {
        return INotificationSideChannelStub;
    }

    public static long INotificationSideChannelDefault() {
        return RemoteActionCompatParcelizer;
    }

    public static long ITrustedWebActivityServiceDefault() {
        return INotificationSideChannel_Parcel;
    }

    public static long ITrustedWebActivityService() {
        return INotificationSideChannelStubProxy;
    }

    public static long ITrustedWebActivityCallback_Parcel() {
        return INotificationSideChannelDefault;
    }

    public static long ITrustedWebActivityCallbackStub() {
        return ITrustedWebActivityService_Parcel;
    }

    public static long ITrustedWebActivityCallbackStubProxy() {
        return INotificationSideChannel;
    }

    public static long IPostMessageServiceStubProxy() {
        return ITrustedWebActivityServiceStub;
    }

    public static long ITrustedWebActivityCallbackDefault() {
        return ITrustedWebActivityServiceStubProxy;
    }

    public static long IPostMessageServiceStub() {
        return ITrustedWebActivityCallback_Parcel;
    }

    public static long ITrustedWebActivityCallback() {
        return ITrustedWebActivityService;
    }

    public static long IPostMessageService_Parcel() {
        return ITrustedWebActivityCallbackStubProxy;
    }

    public static long IEngagementSignalsCallbackStub() {
        return ITrustedWebActivityCallbackStub;
    }

    public static long IPostMessageServiceDefault() {
        return ITrustedWebActivityServiceDefault;
    }

    public static long IPostMessageService() {
        return IPostMessageServiceStub;
    }

    public static long IEngagementSignalsCallbackStubProxy() {
        return IPostMessageService_Parcel;
    }

    public static long IEngagementSignalsCallback_Parcel() {
        return IPostMessageServiceStubProxy;
    }

    public static long ICustomTabsService_Parcel() {
        return ITrustedWebActivityCallbackDefault;
    }

    public static long IEngagementSignalsCallbackDefault() {
        return ITrustedWebActivityCallback;
    }

    public static long ICustomTabsServiceStubProxy() {
        return IEngagementSignalsCallbackStub;
    }

    public static long IEngagementSignalsCallback() {
        return IEngagementSignalsCallbackStubProxy;
    }

    public static long ICustomTabsServiceStub() {
        return IPostMessageService;
    }

    public static long ICustomTabsCallback_Parcel() {
        return IEngagementSignalsCallback_Parcel;
    }

    public static long ICustomTabsCallbackStubProxy() {
        return IPostMessageServiceDefault;
    }

    public static long ICustomTabsService() {
        return IEngagementSignalsCallback;
    }

    public static long ICustomTabsCallbackStub() {
        return ICustomTabsService_Parcel;
    }

    public static long ICustomTabsServiceDefault() {
        return ICustomTabsServiceStubProxy;
    }

    public static long _CREATION() {
        return IEngagementSignalsCallbackDefault;
    }

    public static long CoroutineDebuggingKt() {
        return ICustomTabsServiceStub;
    }

    public static long ICustomTabsCallback() {
        return ICustomTabsCallbackStub;
    }

    public static long ICustomTabsCallbackDefault() {
        return ICustomTabsService;
    }

    public static long _BOUNDARY() {
        return ICustomTabsServiceDefault;
    }

    public static long WakelockPlusApiCompanionExternalSyntheticLambda1() {
        return ICustomTabsCallbackStubProxy;
    }

    public static long WakelockPlusApiCompanionExternalSyntheticLambda0() {
        return ICustomTabsCallback_Parcel;
    }

    public static long WakelockPlusApiCodec() {
        return _CREATION;
    }

    public static long WakelockPlusApiCompanioncodec2() {
        return ICustomTabsCallback;
    }

    public static long ArtificialStackFrames() {
        return CoroutineDebuggingKt;
    }

    public static long ToggleMessageCompanion() {
        return _BOUNDARY;
    }

    public static long ToggleMessage() {
        return ICustomTabsCallbackDefault;
    }

    public static long WakelockPlusApiCompanion() {
        return WakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    public static long Messages_gKt() {
        return ArtificialStackFrames;
    }

    public static long WakelockPlusApi() {
        return WakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    public static long ColorUtils() {
        return ToggleMessage;
    }

    public static long ColorUtilsCompanion() {
        return WakelockPlusApiCompanion;
    }

    public static long FlutterError() {
        return ColorUtilsCompanion;
    }

    public static long IsEnabledMessage() {
        return ColorUtils;
    }

    public static long IsEnabledMessageCompanion() {
        return IsEnabledMessageCompanion;
    }
}
