package androidx.compose.ui.text.android;

import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.DrawFilter;
import android.graphics.Matrix;
import android.graphics.NinePatch;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Picture;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.RenderNode;
import android.graphics.fonts.Font;
import android.graphics.text.MeasuredText;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Ü\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0019\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0017\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u001f\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\fH\u0016¢\u0006\u0004\b\n\u0010\rJ/\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\n\u0010\u0012J/\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\n\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\bJ\u001f\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0016H\u0017¢\u0006\u0004\b\u0015\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0018\u0010\u000bJ\u001f\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0016H\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0018\u0010\rJ\u001f\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0016H\u0017¢\u0006\u0004\b\u0018\u0010\u001aJ/\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0018\u0010\u0012J7\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u0016H\u0017¢\u0006\u0004\b\u0018\u0010\u001cJ/\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0018\u0010\u0014J\u0019\u0010\u001f\u001a\u00020\u001e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u001eH\u0016¢\u0006\u0004\b!\u0010\u0003J/\u0010\"\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\"\u0010#J7\u0010%\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&JO\u0010%\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u00062\u0006\u0010)\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010*J)\u0010,\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020+2\u0006\u0010\u000f\u001a\u00020\u001d2\b\u0010\u0010\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b,\u0010-J3\u0010,\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020+2\b\u0010\u000f\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0010\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b,\u0010.J3\u0010,\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020+2\b\u0010\u000f\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0010\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b,\u0010/J1\u0010,\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020+2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b,\u00100JY\u0010,\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u0002012\u0006\u0010\u000f\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u00132\u0006\u0010)\u001a\u00020\u00062\b\u00102\u001a\u0004\u0018\u00010$H\u0017¢\u0006\u0004\b,\u00103JY\u0010,\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u0002012\u0006\u0010\u000f\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u00132\u0006\u0010)\u001a\u00020\u00062\b\u00102\u001a\u0004\u0018\u00010$H\u0017¢\u0006\u0004\b,\u00104JS\u00106\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020+2\u0006\u0010\u000f\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u0002052\u0006\u0010\u001b\u001a\u00020\u00132\b\u0010'\u001a\u0004\u0018\u0001012\u0006\u0010(\u001a\u00020\u00132\b\u0010)\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b6\u00107J/\u00108\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020$H\u0016¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u0013H\u0016¢\u0006\u0004\b:\u0010;J\u001f\u0010:\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020<H\u0016¢\u0006\u0004\b:\u0010=J\u001f\u0010:\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020>H\u0016¢\u0006\u0004\b:\u0010?J\u0017\u0010:\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020@H\u0016¢\u0006\u0004\b:\u0010AJ\u001f\u0010:\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020@2\u0006\u0010\u000f\u001a\u00020<H\u0016¢\u0006\u0004\b:\u0010BJG\u0010C\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020$H\u0016¢\u0006\u0004\bC\u0010DJ7\u0010C\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\f2\u0006\u0010\u000f\u001a\u0002052\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u0002052\u0006\u0010\u001b\u001a\u00020$H\u0016¢\u0006\u0004\bC\u0010EJG\u0010G\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u0002012\u0006\u0010\u000f\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u0002052\u0006\u0010\u0011\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u00132\u0006\u0010'\u001a\u00020F2\u0006\u0010(\u001a\u00020$H\u0016¢\u0006\u0004\bG\u0010HJ7\u0010I\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020$H\u0016¢\u0006\u0004\bI\u0010JJ\u001f\u0010K\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u0002052\u0006\u0010\u000f\u001a\u00020$H\u0016¢\u0006\u0004\bK\u0010LJ/\u0010K\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u0002052\u0006\u0010\u000f\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020$H\u0016¢\u0006\u0004\bK\u0010MJ\u001f\u0010N\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020$H\u0016¢\u0006\u0004\bN\u0010OJ7\u0010N\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020$H\u0016¢\u0006\u0004\bN\u0010JJ\u0017\u0010P\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020$H\u0016¢\u0006\u0004\bP\u0010QJ)\u0010S\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020R2\u0006\u0010\u000f\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\bS\u0010TJ)\u0010S\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020R2\u0006\u0010\u000f\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\bS\u0010UJ\u001f\u0010V\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020$H\u0016¢\u0006\u0004\bV\u0010WJ\u0017\u0010Y\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020XH\u0016¢\u0006\u0004\bY\u0010ZJ\u001f\u0010Y\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020X2\u0006\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\bY\u0010[J\u001f\u0010Y\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020X2\u0006\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\bY\u0010\\J'\u0010]\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020$H\u0016¢\u0006\u0004\b]\u0010^J\u001f\u0010_\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u0002052\u0006\u0010\u000f\u001a\u00020$H\u0016¢\u0006\u0004\b_\u0010LJ1\u0010_\u001a\u00020\u001e2\b\u0010\u0005\u001a\u0004\u0018\u0001052\u0006\u0010\u000f\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020$H\u0016¢\u0006\u0004\b_\u0010MJ7\u0010a\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020`2\u0006\u0010\u000f\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u0002052\u0006\u0010\u001b\u001a\u00020$H\u0017¢\u0006\u0004\ba\u0010bJ'\u0010a\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020c2\u0006\u0010\u000f\u001a\u0002052\u0006\u0010\u0010\u001a\u00020$H\u0017¢\u0006\u0004\ba\u0010dJ'\u0010e\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0013H\u0016¢\u0006\u0004\be\u0010fJ\u001f\u0010g\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020$H\u0016¢\u0006\u0004\bg\u0010hJ\u001f\u0010g\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020$H\u0016¢\u0006\u0004\bg\u0010OJ7\u0010g\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020$H\u0016¢\u0006\u0004\bg\u0010JJ\u0017\u0010j\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020iH\u0016¢\u0006\u0004\bj\u0010kJ/\u0010l\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020$H\u0016¢\u0006\u0004\bl\u0010mJG\u0010l\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020$H\u0016¢\u0006\u0004\bl\u0010nJ?\u0010o\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020`2\u0006\u0010\u000f\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020$H\u0016¢\u0006\u0004\bo\u0010pJ?\u0010o\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020q2\u0006\u0010\u000f\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020$H\u0016¢\u0006\u0004\bo\u0010rJ/\u0010o\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020c2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020$H\u0016¢\u0006\u0004\bo\u0010sJ?\u0010o\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020c2\u0006\u0010\u000f\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020$H\u0016¢\u0006\u0004\bo\u0010tJG\u0010u\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020`2\u0006\u0010\u000f\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020$H\u0016¢\u0006\u0004\bu\u0010vJ7\u0010u\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020c2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020$H\u0016¢\u0006\u0004\bu\u0010wJW\u0010y\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020x2\u0006\u0010\u000f\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020\u00062\u0006\u00102\u001a\u00020$H\u0016¢\u0006\u0004\by\u0010zJW\u0010y\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020`2\u0006\u0010\u000f\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020\u00062\u0006\u00102\u001a\u00020$H\u0016¢\u0006\u0004\by\u0010{JW\u0010y\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020q2\u0006\u0010\u000f\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020\u00062\u0006\u00102\u001a\u00020$H\u0016¢\u0006\u0004\by\u0010|Jz\u0010\u0082\u0001\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020}2\u0006\u0010\u000f\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u0002052\u0006\u0010\u0011\u001a\u00020\u00132\b\u0010\u001b\u001a\u0004\u0018\u0001052\u0006\u0010'\u001a\u00020\u00132\b\u0010(\u001a\u0004\u0018\u0001012\u0006\u0010)\u001a\u00020\u00132\b\u00102\u001a\u0004\u0018\u00010~2\u0006\u0010\u007f\u001a\u00020\u00132\u0007\u0010\u0080\u0001\u001a\u00020\u00132\u0007\u0010\u0081\u0001\u001a\u00020$H\u0016¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u0011\u0010\u0084\u0001\u001a\u00020\u001eH\u0016¢\u0006\u0005\b\u0084\u0001\u0010\u0003J\u0019\u0010\u0085\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\tH\u0016¢\u0006\u0005\b\u0085\u0001\u0010\u000bJ\u0012\u0010\u0086\u0001\u001a\u00020\u0013H\u0016¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u0015\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u0088\u0001H\u0016¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u0012\u0010\u008b\u0001\u001a\u00020\u0013H\u0016¢\u0006\u0006\b\u008b\u0001\u0010\u0087\u0001J\u0019\u0010\u008c\u0001\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u001dH\u0017¢\u0006\u0005\b\u008c\u0001\u0010 J\u0012\u0010\u008d\u0001\u001a\u00020\u0013H\u0016¢\u0006\u0006\b\u008d\u0001\u0010\u0087\u0001J\u0012\u0010\u008e\u0001\u001a\u00020\u0013H\u0016¢\u0006\u0006\b\u008e\u0001\u0010\u0087\u0001J\u0012\u0010\u008f\u0001\u001a\u00020\u0013H\u0016¢\u0006\u0006\b\u008f\u0001\u0010\u0087\u0001J\u0012\u0010\u0090\u0001\u001a\u00020\u0013H\u0016¢\u0006\u0006\b\u0090\u0001\u0010\u0087\u0001J\u0012\u0010\u0091\u0001\u001a\u00020\u0006H\u0016¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J\u0019\u0010\u0093\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0005\b\u0093\u0001\u0010\bJ#\u0010\u0093\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0007\u0010\u000f\u001a\u00030\u0094\u0001H\u0017¢\u0006\u0006\b\u0093\u0001\u0010\u0095\u0001J\u0019\u0010\u0093\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\fH\u0016¢\u0006\u0005\b\u0093\u0001\u0010\rJ#\u0010\u0093\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\f2\u0007\u0010\u000f\u001a\u00030\u0094\u0001H\u0017¢\u0006\u0006\b\u0093\u0001\u0010\u0096\u0001J1\u0010\u0093\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0005\b\u0093\u0001\u0010\u0012J;\u0010\u0093\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0007\u0010\u001b\u001a\u00030\u0094\u0001H\u0017¢\u0006\u0006\b\u0093\u0001\u0010\u0097\u0001J\u0011\u0010\u0098\u0001\u001a\u00020\u001eH\u0016¢\u0006\u0005\b\u0098\u0001\u0010\u0003J\u0019\u0010\u0099\u0001\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u0013H\u0016¢\u0006\u0005\b\u0099\u0001\u0010;J\u001a\u0010\u009a\u0001\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u000eH\u0016¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J\u0012\u0010\u009c\u0001\u001a\u00020\u0013H\u0016¢\u0006\u0006\b\u009c\u0001\u0010\u0087\u0001J&\u0010\u009d\u0001\u001a\u00020\u00132\b\u0010\u0005\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J.\u0010\u009d\u0001\u001a\u00020\u00132\b\u0010\u0005\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010$2\u0006\u0010\u0010\u001a\u00020\u0013H\u0017¢\u0006\u0006\b\u009d\u0001\u0010\u009f\u0001J<\u0010\u009d\u0001\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\b\u0010\u001b\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0006\b\u009d\u0001\u0010 \u0001JD\u0010\u009d\u0001\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\b\u0010\u001b\u001a\u0004\u0018\u00010$2\u0006\u0010'\u001a\u00020\u0013H\u0017¢\u0006\u0006\b\u009d\u0001\u0010¡\u0001J$\u0010¢\u0001\u001a\u00020\u00132\b\u0010\u0005\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u0013H\u0016¢\u0006\u0006\b¢\u0001\u0010£\u0001J,\u0010¢\u0001\u001a\u00020\u00132\b\u0010\u0005\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0013H\u0017¢\u0006\u0006\b¢\u0001\u0010¤\u0001J:\u0010¢\u0001\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u0013H\u0016¢\u0006\u0006\b¢\u0001\u0010¥\u0001JB\u0010¢\u0001\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u0013H\u0017¢\u0006\u0006\b¢\u0001\u0010¦\u0001J\"\u0010§\u0001\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0006\b§\u0001\u0010¨\u0001J\u001c\u0010©\u0001\u001a\u00020\u001e2\b\u0010\u0005\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0006\b©\u0001\u0010ª\u0001J\u0019\u0010«\u0001\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u0013H\u0016¢\u0006\u0005\b«\u0001\u0010;J\u001d\u0010¬\u0001\u001a\u00020\u001e2\t\u0010\u0005\u001a\u0005\u0018\u00010\u0088\u0001H\u0016¢\u0006\u0006\b¬\u0001\u0010\u00ad\u0001J\u001b\u0010®\u0001\u001a\u00020\u001e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0005\b®\u0001\u0010 J\"\u0010¯\u0001\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0006\b¯\u0001\u0010¨\u0001J\"\u0010°\u0001\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0006\b°\u0001\u0010¨\u0001R\u0019\u0010³\u0001\u001a\u00020\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b±\u0001\u0010²\u0001"}, d2 = {"Landroidx/compose/ui/text/android/TextAndroidCanvas;", "Landroid/graphics/Canvas;", "<init>", "()V", "Landroid/graphics/Path;", "p0", "", "clipOutPath", "(Landroid/graphics/Path;)Z", "Landroid/graphics/Rect;", "clipOutRect", "(Landroid/graphics/Rect;)Z", "Landroid/graphics/RectF;", "(Landroid/graphics/RectF;)Z", "", "p1", "p2", "p3", "(FFFF)Z", "", "(IIII)Z", "clipPath", "Landroid/graphics/Region$Op;", "(Landroid/graphics/Path;Landroid/graphics/Region$Op;)Z", "clipRect", "(Landroid/graphics/Rect;Landroid/graphics/Region$Op;)Z", "(Landroid/graphics/RectF;Landroid/graphics/Region$Op;)Z", "p4", "(FFFFLandroid/graphics/Region$Op;)Z", "Landroid/graphics/Matrix;", "", "concat", "(Landroid/graphics/Matrix;)V", "disableZ", "drawARGB", "(IIII)V", "Landroid/graphics/Paint;", "drawArc", "(Landroid/graphics/RectF;FFZLandroid/graphics/Paint;)V", "p5", "p6", "p7", "(FFFFFFZLandroid/graphics/Paint;)V", "Landroid/graphics/Bitmap;", "drawBitmap", "(Landroid/graphics/Bitmap;Landroid/graphics/Matrix;Landroid/graphics/Paint;)V", "(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Paint;)V", "(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/RectF;Landroid/graphics/Paint;)V", "(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V", "", "p8", "([IIIFFIIZLandroid/graphics/Paint;)V", "([IIIIIIIZLandroid/graphics/Paint;)V", "", "drawBitmapMesh", "(Landroid/graphics/Bitmap;II[FI[IILandroid/graphics/Paint;)V", "drawCircle", "(FFFLandroid/graphics/Paint;)V", "drawColor", "(I)V", "Landroid/graphics/BlendMode;", "(ILandroid/graphics/BlendMode;)V", "Landroid/graphics/PorterDuff$Mode;", "(ILandroid/graphics/PorterDuff$Mode;)V", "", "(J)V", "(JLandroid/graphics/BlendMode;)V", "drawDoubleRoundRect", "(Landroid/graphics/RectF;FFLandroid/graphics/RectF;FFLandroid/graphics/Paint;)V", "(Landroid/graphics/RectF;[FLandroid/graphics/RectF;[FLandroid/graphics/Paint;)V", "Landroid/graphics/fonts/Font;", "drawGlyphs", "([II[FIILandroid/graphics/fonts/Font;Landroid/graphics/Paint;)V", "drawLine", "(FFFFLandroid/graphics/Paint;)V", "drawLines", "([FLandroid/graphics/Paint;)V", "([FIILandroid/graphics/Paint;)V", "drawOval", "(Landroid/graphics/RectF;Landroid/graphics/Paint;)V", "drawPaint", "(Landroid/graphics/Paint;)V", "Landroid/graphics/NinePatch;", "drawPatch", "(Landroid/graphics/NinePatch;Landroid/graphics/Rect;Landroid/graphics/Paint;)V", "(Landroid/graphics/NinePatch;Landroid/graphics/RectF;Landroid/graphics/Paint;)V", "drawPath", "(Landroid/graphics/Path;Landroid/graphics/Paint;)V", "Landroid/graphics/Picture;", "drawPicture", "(Landroid/graphics/Picture;)V", "(Landroid/graphics/Picture;Landroid/graphics/Rect;)V", "(Landroid/graphics/Picture;Landroid/graphics/RectF;)V", "drawPoint", "(FFLandroid/graphics/Paint;)V", "drawPoints", "", "drawPosText", "([CII[FLandroid/graphics/Paint;)V", "", "(Ljava/lang/String;[FLandroid/graphics/Paint;)V", "drawRGB", "(III)V", "drawRect", "(Landroid/graphics/Rect;Landroid/graphics/Paint;)V", "Landroid/graphics/RenderNode;", "drawRenderNode", "(Landroid/graphics/RenderNode;)V", "drawRoundRect", "(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V", "(FFFFFFLandroid/graphics/Paint;)V", "drawText", "([CIIFFLandroid/graphics/Paint;)V", "", "(Ljava/lang/CharSequence;IIFFLandroid/graphics/Paint;)V", "(Ljava/lang/String;FFLandroid/graphics/Paint;)V", "(Ljava/lang/String;IIFFLandroid/graphics/Paint;)V", "drawTextOnPath", "([CIILandroid/graphics/Path;FFLandroid/graphics/Paint;)V", "(Ljava/lang/String;Landroid/graphics/Path;FFLandroid/graphics/Paint;)V", "Landroid/graphics/text/MeasuredText;", "drawTextRun", "(Landroid/graphics/text/MeasuredText;IIIIFFZLandroid/graphics/Paint;)V", "([CIIIIFFZLandroid/graphics/Paint;)V", "(Ljava/lang/CharSequence;IIIIFFZLandroid/graphics/Paint;)V", "Landroid/graphics/Canvas$VertexMode;", "", "p9", "p10", "p11", "drawVertices", "(Landroid/graphics/Canvas$VertexMode;I[FI[FI[II[SIILandroid/graphics/Paint;)V", "enableZ", "getClipBounds", "getDensity", "()I", "Landroid/graphics/DrawFilter;", "getDrawFilter", "()Landroid/graphics/DrawFilter;", "getHeight", "getMatrix", "getMaximumBitmapHeight", "getMaximumBitmapWidth", "getSaveCount", "getWidth", "isOpaque", "()Z", "quickReject", "Landroid/graphics/Canvas$EdgeType;", "(Landroid/graphics/Path;Landroid/graphics/Canvas$EdgeType;)Z", "(Landroid/graphics/RectF;Landroid/graphics/Canvas$EdgeType;)Z", "(FFFFLandroid/graphics/Canvas$EdgeType;)Z", "restore", "restoreToCount", "rotate", "(F)V", "save", "saveLayer", "(Landroid/graphics/RectF;Landroid/graphics/Paint;)I", "(Landroid/graphics/RectF;Landroid/graphics/Paint;I)I", "(FFFFLandroid/graphics/Paint;)I", "(FFFFLandroid/graphics/Paint;I)I", "saveLayerAlpha", "(Landroid/graphics/RectF;I)I", "(Landroid/graphics/RectF;II)I", "(FFFFI)I", "(FFFFII)I", "scale", "(FF)V", "setBitmap", "(Landroid/graphics/Bitmap;)V", "setDensity", "setDrawFilter", "(Landroid/graphics/DrawFilter;)V", "setMatrix", "skew", "translate", "IsEnabledMessage", "Landroid/graphics/Canvas;", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TextAndroidCanvas extends Canvas {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public Canvas ColorUtilsCompanion;

    @Override // android.graphics.Canvas
    public final boolean getClipBounds(Rect p0) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        boolean clipBounds = canvas.getClipBounds(p0);
        if (clipBounds) {
            p0.set(0, 0, p0.width(), Integer.MAX_VALUE);
        }
        return clipBounds;
    }

    @Override // android.graphics.Canvas
    public final void setBitmap(Bitmap p0) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.setBitmap(p0);
    }

    @Override // android.graphics.Canvas
    public final void enableZ() {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.enableZ();
    }

    @Override // android.graphics.Canvas
    public final void disableZ() {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.disableZ();
    }

    @Override // android.graphics.Canvas
    public final boolean isOpaque() {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        return canvas.isOpaque();
    }

    @Override // android.graphics.Canvas
    public final int getWidth() {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        return canvas.getWidth();
    }

    @Override // android.graphics.Canvas
    public final int getHeight() {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        return canvas.getHeight();
    }

    @Override // android.graphics.Canvas
    public final int getDensity() {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        return canvas.getDensity();
    }

    @Override // android.graphics.Canvas
    public final void setDensity(int p0) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.setDensity(p0);
    }

    @Override // android.graphics.Canvas
    public final int getMaximumBitmapWidth() {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        return canvas.getMaximumBitmapWidth();
    }

    @Override // android.graphics.Canvas
    public final int getMaximumBitmapHeight() {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        return canvas.getMaximumBitmapHeight();
    }

    @Override // android.graphics.Canvas
    public final int save() {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        return canvas.save();
    }

    @Override // android.graphics.Canvas
    @Deprecated(message = "Deprecated in Java")
    public final int saveLayer(RectF p0, Paint p1, int p2) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        return canvas.saveLayer(p0, p1, p2);
    }

    @Override // android.graphics.Canvas
    public final int saveLayer(RectF p0, Paint p1) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        return canvas.saveLayer(p0, p1);
    }

    @Override // android.graphics.Canvas
    @Deprecated(message = "Deprecated in Java")
    public final int saveLayer(float p0, float p1, float p2, float p3, Paint p4, int p5) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        return canvas.saveLayer(p0, p1, p2, p3, p4, p5);
    }

    @Override // android.graphics.Canvas
    public final int saveLayer(float p0, float p1, float p2, float p3, Paint p4) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        return canvas.saveLayer(p0, p1, p2, p3, p4);
    }

    @Override // android.graphics.Canvas
    @Deprecated(message = "Deprecated in Java")
    public final int saveLayerAlpha(RectF p0, int p1, int p2) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        return canvas.saveLayerAlpha(p0, p1, p2);
    }

    @Override // android.graphics.Canvas
    public final int saveLayerAlpha(RectF p0, int p1) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        return canvas.saveLayerAlpha(p0, p1);
    }

    @Override // android.graphics.Canvas
    @Deprecated(message = "Deprecated in Java")
    public final int saveLayerAlpha(float p0, float p1, float p2, float p3, int p4, int p5) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        return canvas.saveLayerAlpha(p0, p1, p2, p3, p4, p5);
    }

    @Override // android.graphics.Canvas
    public final int saveLayerAlpha(float p0, float p1, float p2, float p3, int p4) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        return canvas.saveLayerAlpha(p0, p1, p2, p3, p4);
    }

    @Override // android.graphics.Canvas
    public final void restore() {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.restore();
    }

    @Override // android.graphics.Canvas
    public final int getSaveCount() {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        return canvas.getSaveCount();
    }

    @Override // android.graphics.Canvas
    public final void restoreToCount(int p0) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.restoreToCount(p0);
    }

    @Override // android.graphics.Canvas
    public final void translate(float p0, float p1) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.translate(p0, p1);
    }

    @Override // android.graphics.Canvas
    public final void scale(float p0, float p1) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.scale(p0, p1);
    }

    @Override // android.graphics.Canvas
    public final void rotate(float p0) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.rotate(p0);
    }

    @Override // android.graphics.Canvas
    public final void skew(float p0, float p1) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.skew(p0, p1);
    }

    @Override // android.graphics.Canvas
    public final void concat(Matrix p0) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.concat(p0);
    }

    @Override // android.graphics.Canvas
    public final void setMatrix(Matrix p0) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.setMatrix(p0);
    }

    @Override // android.graphics.Canvas
    @Deprecated(message = "Deprecated in Java")
    public final void getMatrix(Matrix p0) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.getMatrix(p0);
    }

    @Override // android.graphics.Canvas
    @Deprecated(message = "Deprecated in Java")
    public final boolean clipRect(RectF p0, Region.Op p1) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        return canvas.clipRect(p0, p1);
    }

    @Override // android.graphics.Canvas
    @Deprecated(message = "Deprecated in Java")
    public final boolean clipRect(Rect p0, Region.Op p1) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        return canvas.clipRect(p0, p1);
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(RectF p0) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        return canvas.clipRect(p0);
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(Rect p0) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        return canvas.clipRect(p0);
    }

    @Override // android.graphics.Canvas
    @Deprecated(message = "Deprecated in Java")
    public final boolean clipRect(float p0, float p1, float p2, float p3, Region.Op p4) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        return canvas.clipRect(p0, p1, p2, p3, p4);
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(float p0, float p1, float p2, float p3) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        return canvas.clipRect(p0, p1, p2, p3);
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(int p0, int p1, int p2, int p3) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        return canvas.clipRect(p0, p1, p2, p3);
    }

    @Override // android.graphics.Canvas
    public final boolean clipOutRect(RectF p0) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        return canvas.clipOutRect(p0);
    }

    @Override // android.graphics.Canvas
    public final boolean clipOutRect(Rect p0) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        return canvas.clipOutRect(p0);
    }

    @Override // android.graphics.Canvas
    public final boolean clipOutRect(float p0, float p1, float p2, float p3) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        return canvas.clipOutRect(p0, p1, p2, p3);
    }

    @Override // android.graphics.Canvas
    public final boolean clipOutRect(int p0, int p1, int p2, int p3) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        return canvas.clipOutRect(p0, p1, p2, p3);
    }

    @Override // android.graphics.Canvas
    @Deprecated(message = "Deprecated in Java")
    public final boolean clipPath(Path p0, Region.Op p1) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        return canvas.clipPath(p0, p1);
    }

    @Override // android.graphics.Canvas
    public final boolean clipPath(Path p0) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        return canvas.clipPath(p0);
    }

    @Override // android.graphics.Canvas
    public final boolean clipOutPath(Path p0) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        return canvas.clipOutPath(p0);
    }

    @Override // android.graphics.Canvas
    public final DrawFilter getDrawFilter() {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        return canvas.getDrawFilter();
    }

    @Override // android.graphics.Canvas
    public final void setDrawFilter(DrawFilter p0) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.setDrawFilter(p0);
    }

    @Override // android.graphics.Canvas
    @Deprecated(message = "Deprecated in Java")
    public final boolean quickReject(RectF p0, Canvas.EdgeType p1) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        return canvas.quickReject(p0, p1);
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(RectF p0) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        return canvas.quickReject(p0);
    }

    @Override // android.graphics.Canvas
    @Deprecated(message = "Deprecated in Java")
    public final boolean quickReject(Path p0, Canvas.EdgeType p1) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        return canvas.quickReject(p0, p1);
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(Path p0) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        return canvas.quickReject(p0);
    }

    @Override // android.graphics.Canvas
    @Deprecated(message = "Deprecated in Java")
    public final boolean quickReject(float p0, float p1, float p2, float p3, Canvas.EdgeType p4) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        return canvas.quickReject(p0, p1, p2, p3, p4);
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(float p0, float p1, float p2, float p3) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        return canvas.quickReject(p0, p1, p2, p3);
    }

    @Override // android.graphics.Canvas
    public final void drawPicture(Picture p0) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.drawPicture(p0);
    }

    @Override // android.graphics.Canvas
    public final void drawPicture(Picture p0, RectF p1) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.drawPicture(p0, p1);
    }

    @Override // android.graphics.Canvas
    public final void drawPicture(Picture p0, Rect p1) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.drawPicture(p0, p1);
    }

    @Override // android.graphics.Canvas
    public final void drawArc(RectF p0, float p1, float p2, boolean p3, Paint p4) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.drawArc(p0, p1, p2, p3, p4);
    }

    @Override // android.graphics.Canvas
    public final void drawArc(float p0, float p1, float p2, float p3, float p4, float p5, boolean p6, Paint p7) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.drawArc(p0, p1, p2, p3, p4, p5, p6, p7);
    }

    @Override // android.graphics.Canvas
    public final void drawARGB(int p0, int p1, int p2, int p3) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.drawARGB(p0, p1, p2, p3);
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(Bitmap p0, float p1, float p2, Paint p3) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.drawBitmap(p0, p1, p2, p3);
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(Bitmap p0, Rect p1, RectF p2, Paint p3) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.drawBitmap(p0, p1, p2, p3);
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(Bitmap p0, Rect p1, Rect p2, Paint p3) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.drawBitmap(p0, p1, p2, p3);
    }

    @Override // android.graphics.Canvas
    @Deprecated(message = "Deprecated in Java")
    public final void drawBitmap(int[] p0, int p1, int p2, float p3, float p4, int p5, int p6, boolean p7, Paint p8) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.drawBitmap(p0, p1, p2, p3, p4, p5, p6, p7, p8);
    }

    @Override // android.graphics.Canvas
    @Deprecated(message = "Deprecated in Java")
    public final void drawBitmap(int[] p0, int p1, int p2, int p3, int p4, int p5, int p6, boolean p7, Paint p8) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.drawBitmap(p0, p1, p2, p3, p4, p5, p6, p7, p8);
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(Bitmap p0, Matrix p1, Paint p2) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.drawBitmap(p0, p1, p2);
    }

    @Override // android.graphics.Canvas
    public final void drawBitmapMesh(Bitmap p0, int p1, int p2, float[] p3, int p4, int[] p5, int p6, Paint p7) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.drawBitmapMesh(p0, p1, p2, p3, p4, p5, p6, p7);
    }

    @Override // android.graphics.Canvas
    public final void drawCircle(float p0, float p1, float p2, Paint p3) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.drawCircle(p0, p1, p2, p3);
    }

    @Override // android.graphics.Canvas
    public final void drawColor(int p0) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.drawColor(p0);
    }

    @Override // android.graphics.Canvas
    public final void drawColor(long p0) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.drawColor(p0);
    }

    @Override // android.graphics.Canvas
    public final void drawColor(int p0, PorterDuff.Mode p1) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.drawColor(p0, p1);
    }

    @Override // android.graphics.Canvas
    public final void drawColor(int p0, BlendMode p1) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.drawColor(p0, p1);
    }

    @Override // android.graphics.Canvas
    public final void drawColor(long p0, BlendMode p1) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.drawColor(p0, p1);
    }

    @Override // android.graphics.Canvas
    public final void drawLine(float p0, float p1, float p2, float p3, Paint p4) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.drawLine(p0, p1, p2, p3, p4);
    }

    @Override // android.graphics.Canvas
    public final void drawLines(float[] p0, int p1, int p2, Paint p3) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.drawLines(p0, p1, p2, p3);
    }

    @Override // android.graphics.Canvas
    public final void drawLines(float[] p0, Paint p1) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.drawLines(p0, p1);
    }

    @Override // android.graphics.Canvas
    public final void drawOval(RectF p0, Paint p1) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.drawOval(p0, p1);
    }

    @Override // android.graphics.Canvas
    public final void drawOval(float p0, float p1, float p2, float p3, Paint p4) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.drawOval(p0, p1, p2, p3, p4);
    }

    @Override // android.graphics.Canvas
    public final void drawPaint(Paint p0) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.drawPaint(p0);
    }

    @Override // android.graphics.Canvas
    public final void drawPatch(NinePatch p0, Rect p1, Paint p2) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.drawPatch(p0, p1, p2);
    }

    @Override // android.graphics.Canvas
    public final void drawPatch(NinePatch p0, RectF p1, Paint p2) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.drawPatch(p0, p1, p2);
    }

    @Override // android.graphics.Canvas
    public final void drawPath(Path p0, Paint p1) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.drawPath(p0, p1);
    }

    @Override // android.graphics.Canvas
    public final void drawPoint(float p0, float p1, Paint p2) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.drawPoint(p0, p1, p2);
    }

    @Override // android.graphics.Canvas
    public final void drawPoints(float[] p0, int p1, int p2, Paint p3) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.drawPoints(p0, p1, p2, p3);
    }

    @Override // android.graphics.Canvas
    public final void drawPoints(float[] p0, Paint p1) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.drawPoints(p0, p1);
    }

    @Override // android.graphics.Canvas
    @Deprecated(message = "Deprecated in Java")
    public final void drawPosText(char[] p0, int p1, int p2, float[] p3, Paint p4) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.drawPosText(p0, p1, p2, p3, p4);
    }

    @Override // android.graphics.Canvas
    @Deprecated(message = "Deprecated in Java")
    public final void drawPosText(String p0, float[] p1, Paint p2) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.drawPosText(p0, p1, p2);
    }

    @Override // android.graphics.Canvas
    public final void drawRect(RectF p0, Paint p1) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.drawRect(p0, p1);
    }

    @Override // android.graphics.Canvas
    public final void drawRect(Rect p0, Paint p1) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.drawRect(p0, p1);
    }

    @Override // android.graphics.Canvas
    public final void drawRect(float p0, float p1, float p2, float p3, Paint p4) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.drawRect(p0, p1, p2, p3, p4);
    }

    @Override // android.graphics.Canvas
    public final void drawRGB(int p0, int p1, int p2) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.drawRGB(p0, p1, p2);
    }

    @Override // android.graphics.Canvas
    public final void drawRoundRect(RectF p0, float p1, float p2, Paint p3) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.drawRoundRect(p0, p1, p2, p3);
    }

    @Override // android.graphics.Canvas
    public final void drawRoundRect(float p0, float p1, float p2, float p3, float p4, float p5, Paint p6) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.drawRoundRect(p0, p1, p2, p3, p4, p5, p6);
    }

    @Override // android.graphics.Canvas
    public final void drawDoubleRoundRect(RectF p0, float p1, float p2, RectF p3, float p4, float p5, Paint p6) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.drawDoubleRoundRect(p0, p1, p2, p3, p4, p5, p6);
    }

    @Override // android.graphics.Canvas
    public final void drawDoubleRoundRect(RectF p0, float[] p1, RectF p2, float[] p3, Paint p4) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.drawDoubleRoundRect(p0, p1, p2, p3, p4);
    }

    @Override // android.graphics.Canvas
    public final void drawGlyphs(int[] p0, int p1, float[] p2, int p3, int p4, Font p5, Paint p6) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.drawGlyphs(p0, p1, p2, p3, p4, p5, p6);
    }

    @Override // android.graphics.Canvas
    public final void drawText(char[] p0, int p1, int p2, float p3, float p4, Paint p5) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.drawText(p0, p1, p2, p3, p4, p5);
    }

    @Override // android.graphics.Canvas
    public final void drawText(String p0, float p1, float p2, Paint p3) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.drawText(p0, p1, p2, p3);
    }

    @Override // android.graphics.Canvas
    public final void drawText(String p0, int p1, int p2, float p3, float p4, Paint p5) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.drawText(p0, p1, p2, p3, p4, p5);
    }

    @Override // android.graphics.Canvas
    public final void drawText(CharSequence p0, int p1, int p2, float p3, float p4, Paint p5) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.drawText(p0, p1, p2, p3, p4, p5);
    }

    @Override // android.graphics.Canvas
    public final void drawTextOnPath(char[] p0, int p1, int p2, Path p3, float p4, float p5, Paint p6) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.drawTextOnPath(p0, p1, p2, p3, p4, p5, p6);
    }

    @Override // android.graphics.Canvas
    public final void drawTextOnPath(String p0, Path p1, float p2, float p3, Paint p4) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.drawTextOnPath(p0, p1, p2, p3, p4);
    }

    @Override // android.graphics.Canvas
    public final void drawTextRun(char[] p0, int p1, int p2, int p3, int p4, float p5, float p6, boolean p7, Paint p8) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.drawTextRun(p0, p1, p2, p3, p4, p5, p6, p7, p8);
    }

    @Override // android.graphics.Canvas
    public final void drawTextRun(CharSequence p0, int p1, int p2, int p3, int p4, float p5, float p6, boolean p7, Paint p8) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.drawTextRun(p0, p1, p2, p3, p4, p5, p6, p7, p8);
    }

    @Override // android.graphics.Canvas
    public final void drawTextRun(MeasuredText p0, int p1, int p2, int p3, int p4, float p5, float p6, boolean p7, Paint p8) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.drawTextRun(p0, p1, p2, p3, p4, p5, p6, p7, p8);
    }

    @Override // android.graphics.Canvas
    public final void drawVertices(Canvas.VertexMode p0, int p1, float[] p2, int p3, float[] p4, int p5, int[] p6, int p7, short[] p8, int p9, int p10, Paint p11) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.drawVertices(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
    }

    @Override // android.graphics.Canvas
    public final void drawRenderNode(RenderNode p0) {
        Canvas canvas = this.ColorUtilsCompanion;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            canvas = null;
        }
        canvas.drawRenderNode(p0);
    }
}
