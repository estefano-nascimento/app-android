package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.ExpandableListView;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.transition.AutoTransition;
import androidx.transition.TransitionManager;
import br.com.xp.dynamic.R;
import br.com.xp.dynamic.component.XPDynamicExpandableItemView;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.domain.DynamicComponent;
import com.dynatrace.android.callback.Callback;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.common.base.Ascii;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import o.ArtificialStackFrames;
import o.ICustomTabsService;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR$\u0010\r\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010$\u001a\u00020\u000e8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b$\u0010&\"\u0004\b'\u0010("}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/ExpandableViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ExpandableViewHolder;", "Landroid/content/Context;", "context", "Lbr/com/xp/dynamic/domain/DynamicComponent;", "dynamicComponent", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "<init>", "(Landroid/content/Context;Lbr/com/xp/dynamic/domain/DynamicComponent;Landroidx/recyclerview/widget/RecyclerView;)V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "", "isHidden", "", "position", "", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/ExpandableViewHolder;ZI)V", "Landroid/view/ViewGroup;", "parent", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/ExpandableViewHolder;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ExpandableViewHolder;", "getHolder", "()Lbr/com/xp/dynamic/presentation/adapter/renderers/ExpandableViewHolder;", "setHolder", "(Lbr/com/xp/dynamic/presentation/adapter/renderers/ExpandableViewHolder;)V", "isHided", "Z", "()Z", "setHided", "(Z)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ExpandableViewRenderer extends ViewRenderer<ExpandableViewHolder> {
    private static long ColorUtilsCompanion;
    private static char[] FlutterError;
    private final Context context;
    private ExpandableViewHolder holder;
    private boolean isHided;
    private final RecyclerView recyclerView;
    private static final byte[] $$c = {97, 91, 47, 88};
    private static final int $$d = 40;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {1, -118, ByteSourceJsonBootstrapper.UTF8_BOM_1, Ascii.DC4, Ascii.DC2, -10, -18, -9, -2};
    private static final int $$b = 29;
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;

    private static String $$e(int i, byte b, short s) {
        int i2 = (b * 3) + 98;
        int i3 = 4 - (i * 3);
        byte[] bArr = $$c;
        int i4 = s * 2;
        byte[] bArr2 = new byte[1 - i4];
        int i5 = 0 - i4;
        int i6 = -1;
        if (bArr == null) {
            i3++;
            i2 += i3;
        }
        while (true) {
            i6++;
            bArr2[i6] = (byte) i2;
            if (i6 == i5) {
                return new String(bArr2, 0);
            }
            byte b2 = bArr[i3];
            i3++;
            i2 += b2;
        }
    }

    private static void a(int i, int i2, byte b, Object[] objArr) {
        int i3 = (i2 * 2) + 4;
        byte[] bArr = $$a;
        int i4 = (i * 32) + 82;
        byte[] bArr2 = new byte[4 - b];
        int i5 = 3 - b;
        int i6 = -1;
        if (bArr == null) {
            i3++;
            i4 = i3 + i4 + 5;
            i6 = -1;
        }
        while (true) {
            int i7 = i3;
            int i8 = i4;
            int i9 = i6 + 1;
            bArr2[i9] = (byte) i8;
            if (i9 == i5) {
                objArr[0] = new String(bArr2, 0);
                return;
            } else {
                i3 = i7 + 1;
                i4 = i8 + bArr[i7] + 5;
                i6 = i9;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExpandableViewRenderer(Context context, DynamicComponent dynamicComponent, RecyclerView recyclerView) {
        super(dynamicComponent.getType());
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(dynamicComponent, "");
        Intrinsics.checkNotNullParameter(recyclerView, "");
        this.context = context;
        this.recyclerView = recyclerView;
        this.isHided = true;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 41;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (ExpandableViewHolder) viewHolder, z, i);
        int i5 = IsEnabledMessage + 99;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ExpandableViewHolder expandableViewHolderCreateViewHolder = createViewHolder(viewGroup);
        int i4 = IsEnabledMessage + 21;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return expandableViewHolderCreateViewHolder;
    }

    public final void bindView(SimpleVO model, final ExpandableViewHolder holder, boolean isHidden, int position) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(model, "");
        Intrinsics.checkNotNullParameter(holder, "");
        this.holder = holder;
        holder.getItem().setSimpleVO(model);
        ((ImageView) holder.getItem().findViewById(R.id.IEngagementSignalsCallback)).setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.dynamic.presentation.adapter.renderers.ExpandableViewRenderer$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 97;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                ExpandableViewRenderer expandableViewRenderer = this.f$0;
                if (i4 != 0) {
                    ExpandableViewRenderer.$r8$lambda$GbqIWZvOd8QCnxzytDvQscwExrc(expandableViewRenderer, holder, view);
                    return;
                }
                ExpandableViewRenderer.$r8$lambda$GbqIWZvOd8QCnxzytDvQscwExrc(expandableViewRenderer, holder, view);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        int i2 = ColorUtils + 23;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void bindView$lambda$0(ExpandableViewRenderer expandableViewRenderer, ExpandableViewHolder expandableViewHolder, View view) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(expandableViewRenderer, "");
        Intrinsics.checkNotNullParameter(expandableViewHolder, "");
        if (expandableViewRenderer.isHided) {
            expandableViewHolder.getItem().expand();
            int i2 = ColorUtils + 41;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 2 / 2;
            }
        } else {
            expandableViewHolder.getItem().collapse();
            int i4 = ColorUtils + 21;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        }
        TransitionManager.ColorUtils(expandableViewRenderer.recyclerView, new AutoTransition());
        expandableViewRenderer.isHided = !expandableViewRenderer.isHided;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final ExpandableViewHolder createViewHolder(ViewGroup parent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        ExpandableViewHolder expandableViewHolder = new ExpandableViewHolder(new XPDynamicExpandableItemView(this.context, null));
        int i2 = ColorUtils + 7;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return expandableViewHolder;
    }

    private static void b(int i, int i2, char c, Object[] objArr) throws Throwable {
        int i3 = 2 % 2;
        ArtificialStackFrames artificialStackFrames = new ArtificialStackFrames();
        long[] jArr = new long[i];
        artificialStackFrames.IsEnabledMessage = 0;
        while (artificialStackFrames.IsEnabledMessage < i) {
            int i4 = $10 + 7;
            $11 = i4 % 128;
            int i5 = i4 % 2;
            int i6 = artificialStackFrames.IsEnabledMessage;
            try {
                Object[] objArr2 = {Integer.valueOf(FlutterError[i2 + i6])};
                Object objColorUtils = ICustomTabsService.ColorUtils(749395485);
                if (objColorUtils == null) {
                    byte b = (byte) 0;
                    byte b2 = (byte) (b + 1);
                    objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (46918 - TextUtils.indexOf("", "")), ExpandableListView.getPackedPositionChild(0L) + 1683, 32 - ExpandableListView.getPackedPositionChild(0L), -686210087, false, $$e(b, b2, (byte) (b2 - 1)), new Class[]{Integer.TYPE});
                }
                Object[] objArr3 = {Long.valueOf(((Long) ((Method) objColorUtils).invoke(null, objArr2)).longValue()), Long.valueOf(i6), Long.valueOf(ColorUtilsCompanion), Integer.valueOf(c)};
                Object objColorUtils2 = ICustomTabsService.ColorUtils(1912295340);
                if (objColorUtils2 == null) {
                    byte b3 = (byte) 0;
                    byte b4 = b3;
                    objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) - 1), 2638 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (Process.myTid() >> 22) + 42, -1974939032, false, $$e(b3, b4, b4), new Class[]{Long.TYPE, Long.TYPE, Long.TYPE, Integer.TYPE});
                }
                jArr[i6] = ((Long) ((Method) objColorUtils2).invoke(null, objArr3)).longValue();
                Object[] objArr4 = {artificialStackFrames, artificialStackFrames};
                Object objColorUtils3 = ICustomTabsService.ColorUtils(1612511129);
                if (objColorUtils3 == null) {
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), 5126 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), 79 - View.getDefaultSize(0, 0), -1683002787, false, "d", new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils3).invoke(null, objArr4);
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        char[] cArr = new char[i];
        artificialStackFrames.IsEnabledMessage = 0;
        while (artificialStackFrames.IsEnabledMessage < i) {
            cArr[artificialStackFrames.IsEnabledMessage] = (char) jArr[artificialStackFrames.IsEnabledMessage];
            Object[] objArr5 = {artificialStackFrames, artificialStackFrames};
            Object objColorUtils4 = ICustomTabsService.ColorUtils(1612511129);
            if (objColorUtils4 == null) {
                objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (TextUtils.lastIndexOf("", '0', 0, 0) + 1), 5125 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), 78 - ExpandableListView.getPackedPositionChild(0L), -1683002787, false, "d", new Class[]{Object.class, Object.class});
            }
            ((Method) objColorUtils4).invoke(null, objArr5);
            int i7 = $10 + 63;
            $11 = i7 % 128;
            int i8 = i7 % 2;
        }
        objArr[0] = new String(cArr);
    }

    static {
        char[] cArr = new char[2156];
        ByteBuffer.wrap("3\u0001\u001að`?Nv\u0095éãëÉ\u001d\u0017T~\u009aDÂ\u0092\u0003ù£Çþ-\u0003{cB¬¨êö\u0006Ü_+\u0093qÕ_3¦¡\u008cèÚ? g\u000f¯\u009bY²¨Ègæ.=±K³aE¿\fÖÂì\u009a:[Qûo¦\u0085[Ó*êù\u0000¦^It=\u0083ÜÙ\u008e÷F\u000eé$´rb3\u0001\u001að`?Nv\u0095éãëÉ\u001d\u0017T~\u009aDÂ\u0092\u0003ù£Çþ-\u0003{qB±¨àö\u0017\u008cz¥\u009cßXñ\b*\u0092\\\u009avf¨'Áðû³-tF\u0084x\u008a\u0092HÄ\u0015ý×\u0017\u0093Ifc2\u0094óÎ\u0082àu\u0019È3\u0097eQ\u009f\u001a°Ãê²3\u0001\u001añ`.Nc\u0095éãèÉ\u0015\u0017\u0016~\u008eDÖ\u0092\u0005ù \u001a¢3RI\u008dgÀ¼JÊ\\à¸>öWsmw»»Ð\u001cîE²\u0091\u009bwá®Ïó\u00147bnH\u0086\u0096\u0087ÿ<År\u0013·x/Fp¬©úÖÃ9)jw\u00853\u0001\u001að`;Nt\u0095§ã£É\\\u0017[~\u008eDÑ\u0092\u0003ù¾Çð-3ßDöã\u008cl¢zy±\u000fû%\u001eû\u000e\u0092\u0094¨Ù~\u0016\u0015º+áÁ-\u0097~®\u008fDø\u001a\t0VÇ§\u009dÚ³\u001aJ¹`±\u001e\u00127µM:c,¸çÎ\u00adäH:XSÂi\u008f¿@Ôìê·\u0000{V(oÙ\u0085®Û_ñ\u0000\u0006ñ\\\u008crL\u008bï¡ä3\u0001\u001aç`#Ns\u0095²ãéÉ\u001f\u0017\u0017~\u0092DÍ\u0092\bùÿÇú-5{`B¦¨ìöZÜI+\u008f3L\u001aý`=Nn\u0095©ãô3r\u001aÕ3\u0001\u001aç`#Ns\u0095²ãéÉ\u001f\u0017\u0017~\u009cDÍ\u0092\u0004ùÿÇø-9{oB½¨Øö9Ü\u0017+\u008eqÃ_\u0001¦§\u008cµÚ= k\u000f¤UÄ£\u0004\u0089SÐ\u008ek BÆ8\u0002\u0016RÍ\u0093»È\u0091>O6&½\u001cìÊ%¡Þ\u009fÙu\u0018#N\u001a\u009cðù®\u0018\u00846s±)õ\u0007\"þ\u0083\u001a]3»I\u007fg/¼îÊµàC>KWÎm\u0091»TÐ£î¦\u0004iR<kú\u0081·ßEõ\u0013\u0002êX·v@\u008fü¥«ór\tv&å|\u00833\u0001\u001að`?Nv\u0095éãâÉ\u0017\u0017U~\u008bDÃ\u0092\u001fùµÇå-(½Ø\u0094\u007fîðÀæ\u001b7maG\u009a\u0099ØðTÊH\u001c\u0081w'If3@\u001añ`;Ns\u0095£ã¢É\u001c\u0017]~\u008a\u001cç5\u0002OÎa\u0089ºCÌEæò8·Qtk'½ÿÖOè\u0003\u0002ÎT\u0081mC\u0087\u001b¥n\u008cßö\u0019Ø[\u0003\u009buÄ+,\u0002\u008bx\u0004V\u0000\u008dÄû\u0093Ñf\u000f=fí\\ \u008a4áÍß\u00875Bc\u0007ZÞ°\u009fîgÄ>3åi¤Gy¾Ð\u0099Q°éÊ,äaÏ\u0010æ¿\u009cf²=iá\u001f±5HëX\u0082Ã¸\u0093nW\u0005°;ºÑv\u0087b¾âT¥\nX \u0001×É\u008dÆ£EZìp£&>Ü,óå©\u0095_]u-,ËÂ\u0096øU¯ÅE¦{k\u0011&Èæþ\u0099\u0094DJ\u0015aØ3^\u001añ`(Ns\u0095¯ãÿÉ\u0006\u0017\u0016~\u008dDÝ\u0092\u0019ùþÇô-8{,B¬¨ëö\u0016ÜO+\u0087q\u0088_\u000b¦¢\u008cíÚp b\u000f«UÛ£\u0013\u0089cÐ\u0085>Ø\u0004\u001bS\u008b¹ì\u0087%íh4¨\u0002Ýh\ns·Z\u0018 Á\u000e\u009aÕF£\u0016\u0089ïWÿ>d\u00044Òð¹\u0017\u0087\u001dmÑ;Å\u0002Eè\u0002¶ÿ\u009c¦kn1a\u001f÷æTÌ_\u009aÔ`\u009cOJ3^\u001añ`(Ns\u0095¯ãÿÉ\u0006\u0017\u0016~\u008dDÝ\u0092\u0019ùþÇô-8{,B¬¨ëö\u0016ÜO+\u0087q\u0088_\u001e¦½\u008c¶Ú2 e\u000f©\u0091G¸èÂ1ìj7¶Aæk\u001fµ\u000fÜ\u0094æÄ0\u0000[çeí\u008f!Ù5àµ\nòT\u000f~V\u0089\u009eÓ\u0091ý\u0007\u0004¤.¯x*\u0082~\u00ad°3^\u001añ`(Ns\u0095¯ãÿÉ\u0006\u0017\u0016~\u008dDÝ\u0092\u0019ùþÇô-8{,B¬¨ëö\u0016ÜO+\u0087q\u0088_\u001e¦½\u008c¶Ú3 j\u000f©3X\u001aö`5Nx\u0095µãê3\u0001\u001aä`(No\u0095¥ã£É\u001f\u0017W~\u009aDÑ\u0092\u0006ùµÇå3X\u001aö`5Nx\u0095¡ãùÉ\u0017\u0017K~\u008a3\u0001\u001aç`#Ns\u0095²ãéÉ\u001f\u0017\u0017~\u0098DÖ\u0092\u000bù½Çó-+{mBº¨åö[ÜM+\u0089qÈ_\b¦½\u008cïÚ- )\u000f¹UÉ£\u0005\u0089HÐ\u0087>Å\u00041S§¹ÿ\u00872íp4©\u0002ÀhV¶T\u009d\u0085ëØ3\u0001\u001aâ`?Nn\u0095¢ããÉ\u0000\u0017\u0017~\u0092DÍ\u0092\bùæÇ¢-s{jB¿¨¡ö\u0015ÜO+\u0084qÏ_\u0003¦ü\u008cèÚ, m\u000f§UÑ£\u0004\u0089EÐÌ>ß\u0004\u0007Sº¹þ\u0087/íq4¿\u0002\u009ch\u000b¶Q3\u0001\u001aâ`?Nn\u0095¢ããÉ\u0000\u0017\u0017~\u0092DÍ\u0092\bùæÇ¢-s{jB¿¨¡ö\u001cÜM+\u0083qÉ_\u0001¦¢\u008c÷Ú- a\u000f¸U\u009e£\u0001\u0089UÐ\u008c>Ì\u0004\u0001S£¹é\u0087níu4£õxÜ\u009e¦Z\u0088\nSË%\u0090\u000ffÑn¸ë\u0082´Tq?\u009f\u0001Ûë\n½\u0018\u0084Ýn\u00980x\u001a'íÆ·¾\u0099|`ÏJ\u008d\u001cxæ\u0014ÉÝ\u0093½ejO7\u0016ýø°Ât\u0095È\u007fÎAZ+\u000fòÅÄå®rp(\u0000\u009e)nS±}ü¦vÐzú\u0083$ÎM\u0015w\u0014¡\u009cÊ!ô`\u001e·H³q4\u009b}Å\u0084ïÐ\u0018\u001bBJl\u0096\u0095?¿qé¨\u0013ø<0f\u0001\u0090\u009bºÀÚ\u0003ó\u009b\u0089^§\u0013|Á\n\u0089 lþ;\u0097û\u00ad o©F\b<Ã\u0012\u009cÉ[¿\t\u0095î3M\u001aü`(No\u0095«ãåÉ\u0007\u0017U@%i\u0082\u0013\r=\tæÍ\u0090\u009aºod4\rä7©á=\u008aÍ´\u008a^S\b\u00121ÒÛ\u0092\u0093\u0087º)Àêî§5!CeiÝn.G\u0096=S\u0013\u0002ÈÓ¾\u0082\u0094v3I\u001añ`4Ne\u0095´ãåÉ\u0011\u0017g~\u0086D\u009c\u0092\\3I\u001añ`4Ne\u0095´ãåÉ\u0011\u0017g~\u0086D\u009c\u0092\\ù\u008fÇ -h±/\u0098\u0088â\u0007Ì\u0003\u0017Ça\u0090Ke\u0095>üîÆ£\u00107{ÎE\u008a¯Kù\u0014À×,Å\u0005h\u007f©3K\u001aù`/Nl\u0095§ãøÉ\u001d\u0017J3o\u001aä`*N \u0095\u0094ãùÉ\u001c\u0017L~\u0097DÉ\u0092\u000fùðÇð-3{pBè¨Íö\u001cÜH+\u008fqË_\t3o\u001aú`>Nr\u0095©ãåÉ\u0016\u0017\u0018~\u00adDà\u0092!ùðÇô-){kB¤¨úöTÜ\\+\u008fqÔ_L¦ª\u008c Úh3o\u001aú`>Nr\u0095©ãåÉ\u0016\u0017\u0018~\u00adDà\u0092!ùðÇô-){kB¤¨úöTÜ\\+\u008fqÔ_L¦ª\u008c Úh [\u000füU\u00843\\\u001aû`tNh\u0095§ãþÉ\u0016\u0017O~\u009fDÖ\u0092\u000f\u0011%8\u0097BZl\b·ÌÁ\u0089ëm5<3X\u001aö`5Nx\u0095þãºõñÜX¦\u0099\u0088ÎS\u0003%T3\\\u001aû`tNp\u0095´ããÉ\u0016\u0017M~\u009dDÐ\u0092Dù²Çä-={lB¬9¢\u0010\u0005j\u008aD\u0095\u009f]é\u0000Ãâ\u001d£tlNt\u0098åóKÍ\u0005'×¿\u001b3\\\u001aû`tNs\u0095£ãïÉ\u0007\u0017J~\u009b3\u001e´¸\u009d\u001fç\u0090É\u0086\u0012Wd\u0001Nú\u0090¸ù4Ã0\u0015ü~[@\u0016ªÍü\u0085ÅX3H\u001aá`6Nl\u0095\u0099ãôÉJ\u0017\u000eïöÆQ¼Þ\u0092ÈI\u0019?O\u0015´Ëö¢z\u0098hN©%\u0014\u001b[ñ\u0093§Ú\u009e\u0012tV*·\u0000þ÷>3I\u001añ`4Ne\u0095´ãåÉ\u0011\u0017\u0017~\u008dDÀ\u0092\u0001ùÿÇñ-9{lB\u00ad¨üö\u001dÜYA\u0091h)\u0012ì<½çl\u0091=»Ée¿\f^6Dà\u0084\u008b'µ=_à\t±0OÚ.\u0084\u0094®ÔY\u0017\u0003\u0019-ÑÔdþ%¨ôRµ}q'7ÑÖûÜ¢\f3I\u001añ`4Ne\u0095´ãåÉ\u0011\u0017\u0017~\u0099DË\u0092\u0005ù·Çú-9{]B»¨êö\u001fÜ\u0015+\u0087qÃ_\u0002¦·\u008cêÚ7 g¾\u0014\u0097¬íiÃ8\u0018én¸DL\u009aJóÕÉ\u009b\u001fXtõJó 7ö/Ïº%¥{KQ\b¦ÅüÃÒ\u0007+ÿW\u0099~+\u0004å*·ñz\u00879\u00ad\u008ds\u009b\u001aJ \u001föå\u009dg£6Iä\u001f½&vÌ;\u0092û¸\u0092O\b\u0015@;\u0093Âeè-¾àD±kh1\tÇÅí³´JZ@`\u0088\u008eÀ§gÝèóþ(5^\u007ft\u009aªÈÃ\rùY/\u0092D)zxË£â\u0004\u0098\u008b¶\u009dmV\u001b\u001c1ùï®\u0086l¼:jò\u0001J?GÕÁ\u0083\u0088º^P\u001d\u000eï$ëÓy\u00890§ý^Jt\u0002\"ÓØ\u008b÷G\u00ad&[çq·3o\u001aú`>Nr\u0095©ãåÉ\u0016\u0017\u0015~\u0086D\u009c\u0092\\3\\\u001aû`tNb\u0095³ãåÉ\u001e\u0017\\~ÐDÀ\u0092\u0003ù£Çæ-0{cB±¨ ö\u001dÜ^3Z\u001añ`)Nt\u0095ë3G\u001aú`3Nt\u0095èãÿÉ\u0004\u0017[~ÐDÕ\u0092\u000fù½Çã-q{rBº¨áö\u0004ÜI3_\u001añ`7Nu\u0095èãäÉ\u0005\u0017\u0016~\u0093DÅ\u0092\u0003ù¾Çý-9{{B»3_\u001añ`7Nu\u0095èãÿÉ\u0014\u0017\u0016~\u0098DÅ\u0092\u0001ùµÇÉ-?{cB¥¨ëö\u0006Ü[3_\u001añ`7Nu\u0095èãÿÉ\u0014\u0017\u0016~\u0092DÇ\u0092\u000eù\u008fÇò-9{lB»¨çö\u0000ÜC3\\\u001aû`tNk\u0095£ãþÉ\u001c\u0017]~\u0092D\u008a\u0092\u000bù¾Çò-.{mB¡¨êöZÜK+\u0085qË_\u0019¦¶\u001aî3IIÆgÐ¼\u001bÊQà´>¤W=ms»µÐ\u0017î\n\u0004\u008fRÆk\u001e\u0081cß¨õé\u0002?XqA©h\u000e\u0012\u0081<\u009açW\u0091\u0014»©e¯\f~68àó\u008bAµM_Ï\t\u009e0SÚ\u001c\u0084ä®½Ye\u0003!-ðÔIþ\u0019ú,Ó\u008b©\u0004\u0087\u0000\\Ä*\u0093\u0000fÞ=·í\u008d [40Â\u000e\u0093äE²\u001e\u008bÜaÐ?b\u0015#âþ¸±\u0096yoÐE\u0098\u0013\\é\u001dÆÔ\u009c´3\\\u001aû`tNs\u0095¿ãÿÉ\u0006\u0017]~\u0093D\u008a\u0092\bù¥Çÿ-0{fBæ¨èö\u001dÜT+\u0087qÃ_\u001e¦¢\u008cêÚ7 j\u000f¾3\\\u001aû`tNs\u0095¿ãÿÉ\u0006\u0017]~\u0093Dû\u0092\u000fù¨Çâ-r{`B½¨çö\u0018Ü^+ÎqÀ_\u0005¦¼\u008cÿÚ; v\u000fºUÂ£\u001f\u0089RÐ\u00963\\\u001aû`tNv\u0095£ãâÉ\u0016\u0017W~\u008cD\u008a\u0092\bù¥Çÿ-0{fBæ¨èö\u001dÜT+\u0087qÃ_\u001e¦¢\u008cêÚ7 j\u000f¾\u0010U9òC}m\u007f¶ªÀëê\u001f4^]\u0085gò±\u0007Úµäô\u000e8X%a£\u008bòÕ\u0014ÿ_\b\u008dR\u0081|\u0003\u0085²¯ÿù0\u0003h,±vÉ\u0080\rª\\ó\u0085\u001dÕ3\u0006gÒNd3\u0014\u0006±3\u0001\u001að`?Nv\u0095éãýÉ\u0017\u0017U~\u008bDû\u0092\u001aù¹Çæ-93\u0001\u001að`?Nv\u0095éãÿÉ\u001d\u0017[~\u0095DÁ\u0092\u001eùÿÇô-={qB\u00ad¨ìö\u0015ÜT+\u0084qù_\u000b¦·\u008cöÚ' `3\u0001\u001að`?Nv\u0095éãÿÉ\u001d\u0017[~\u0095DÁ\u0092\u001eùÿÇñ-9{lB±¨êÂjë\u009b\u0091T¿\u001dd\u0082\u0012\u00948væ0\u008fþµªcu\b\u00946\u008cÜR\u008a\u0004³ÖY\u0081öxß\u009e¥Z\u008b\nP\u0090&\u0084\fnÒ,»ò\u0081\u0082Wg<Û\u0002\u008eèF¾\u001e3\u0001\u001aç`#Ns\u0095²ãéÉ\u001f\u0017\u0017~\u0092DÍ\u0092\bùÿÇú-5{`B«¨Ñö\u0019Ü[+\u008cqÊ_\u0003¦±\u008cÇÚ: a\u000f¨UÅ£\u0011\u0089cÐ\u0093>Í\u0004\u0003S¡¹´\u00873íi\u0003#*ÒP\u001d~T¥ËÓÌù#'nN\u0083tá¢8É\u0081À éQ\u0093\u009e½×fH\u0010O: äí\u008d\u0000·qa¢\n\u001c4R3\u0001\u001að`?Nv\u0095éãÿÉ\u001d\u0017[~\u0095DÁ\u0092\u001eùÿÇô-/{vB®¨áö\u0018Ü^+\u0085qÔ_\b3\u0001\u001aç`#Ns\u0095²ãéÉ\u001f\u0017\u0017~\u0092DÍ\u0092\bùÿÇú-5{`Bª¨ýö\u0000Ü\\+\u008fqÊ_\b¦·\u008cêÚ\u0001 n\u000f¤UÙ£X\u0089OÐ\u008d3\u0001\u001að`?Nv\u0095éãîÉ\u0001\u0017L~\u009fDÇ\u0092\tùµ\u0099Û°*Êåä¬?3I4cÛ½\u0096ÔCî\u00078ÂSe\u0081Ý¨,Òãüª'5Q2{Ý¥\u0090ÌOö\u001d ÑKb-S\u0004¢~mP$\u008b»ý¼×S\t\u001e`ÃZ\u0084\u008cQçç3\u0001\u001að`?Nv\u0095éãîÉ\u0001\u0017L~\u0088DÉ\u0092\u0019ù·÷tÞ\u0085¤J\u008a\u0003Q\u009c'\u009b\rtÓ9ºû\u0080¶V~=Ì\u0003\u0093éJ3\u0001\u001að`?Nv\u0095éãîÉ\u0001\u0017L~¡DÍ\u0092\u0007ùµH\u008da|\u001b·5øî+\u0098/²\u009alÛ\u0005\u0005?Fé\u008a\u00823¼{V´\u0000ý9kÓ,\u008d\u0080§ÔPC\nH$\u0093Ý*÷\u007f±a\u0098\u0099âTÌ\u0014\u0017\u0089a\u009bK{\u00956üúÆ«\u0010}{ÃEÙ¯~ù\u0011ÀÜ*½t|^;©òó£Ýh$ô\u000e\u0097XR¢\u0000\u008dÏ×¢3\u0001\u001aä`(No\u0095¥ã£É\u001b\u0017W~\u008eDË\u0092\u0018ù¤Çåó6ÚÚ \u0014\u008e\bUÔÃ\u008dêh\u0090¤¾ãe)\u0013/9\u008dçÑ\u008e\u001e´NbÉ\t17{Ý \u008bý\u0012à;OA\u0092oÅ´\u0003ÂJè¸6¿_0eb³¯Ø\u001dæY\f\u009cZØc\t\u0089\t×®ýüØ÷ñH\u008b\u008d¥ò~?\b|\"\u0094üÒ\u0095)¯by«\u0012K,PÆ\u00863\u0001\u001añ`.Nc\u0095éãáÉ\u0017\u0017\\~\u0097DÅ\u00925ù³Çù-8{gB«¨ýöZÜB+\u008dqÊäUÍá·6\u0099|B¬4á\u001e\nÀB©\u008c\u0093Î3\u0001\u001añ`.Nc\u0095éãáÉ\u001d\u0017M~\u0090DÐ\u0092\u0019z×S&)í\u0007¢Üqªu\u0080À^\u00817_\r\u001cÛÐ°i\u008e!dî2§\u000b1áv¿Æ\u0095\u009cb\u00198\u0011\u0016ÊïtÅ=\u0093¦iªFq\u001c\n3\u0001\u001aä`(No\u0095¥ã£É\u0011\u0017H~\u008bDÍ\u0092\u0004ù¶Çù3i\u001aû`6Nd\u0095 ãåÉ\u0001\u0017P\u001cc5\u0092OYa\u0016ºÅÌÁæ}83Qïk¥½'ÖÂè\u0086\u0002QT\u0006mÃ\u0087\u0080Ùsó+\u0004\u00ad^§p{\u0089Â£Õõ\f\u000fI Ëz½\u008cy¦pÿí\u0011£+o|Ä\u0096\u0097¨TÂ\r\u001bÜ-¤G4\u00991²ãÄ¥\u001e\u00077ÝI\u0093cE".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 2156);
        FlutterError = cArr;
        ColorUtilsCompanion = 1785359383321647764L;
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x0e63  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x13cf  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x13e5  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x1457  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x1c60  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x28cd A[PHI: r2
      0x28cd: PHI (r2v335 int) = (r2v334 int), (r2v364 int) binds: [B:288:0x28cb, B:285:0x28c6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:298:0x2912  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x293d  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x3611 A[Catch: IOException -> 0x3641, PHI: r13 r14
      0x3611: PHI (r13v220 java.lang.String) = (r13v217 java.lang.String), (r13v221 java.lang.String) binds: [B:374:0x360f, B:367:0x35ff] A[DONT_GENERATE, DONT_INLINE]
      0x3611: PHI (r14v194 java.util.Scanner) = (r14v191 java.util.Scanner), (r14v195 java.util.Scanner) binds: [B:374:0x360f, B:367:0x35ff] A[DONT_GENERATE, DONT_INLINE], TryCatch #6 {IOException -> 0x3641, blocks: (B:363:0x35f0, B:365:0x35fc, B:375:0x3611, B:377:0x3617, B:373:0x3607), top: B:435:0x35f0 }] */
    /* JADX WARN: Removed duplicated region for block: B:376:0x3616 A[PHI: r13 r14
      0x3616: PHI (r13v218 java.lang.String) = (r13v217 java.lang.String), (r13v221 java.lang.String) binds: [B:374:0x360f, B:367:0x35ff] A[DONT_GENERATE, DONT_INLINE]
      0x3616: PHI (r14v192 java.util.Scanner) = (r14v191 java.util.Scanner), (r14v195 java.util.Scanner) binds: [B:374:0x360f, B:367:0x35ff] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:402:0x3751 A[Catch: all -> 0x02e3, TryCatch #3 {all -> 0x02e3, blocks: (B:6:0x01a5, B:8:0x01b2, B:9:0x01f6, B:21:0x03be, B:23:0x03cb, B:24:0x0412, B:31:0x052c, B:33:0x0539, B:34:0x057f, B:62:0x0789, B:64:0x078f, B:65:0x07d2, B:95:0x0bba, B:97:0x0bc8, B:98:0x0c14, B:115:0x0dc7, B:117:0x0dd4, B:118:0x0e1e, B:130:0x0ef2, B:132:0x0f01, B:133:0x0f4b, B:142:0x1064, B:144:0x1071, B:145:0x10ba, B:154:0x1227, B:156:0x1235, B:157:0x127e, B:227:0x170f, B:229:0x171c, B:231:0x1764, B:238:0x1843, B:240:0x1849, B:241:0x1886, B:244:0x1962, B:246:0x1974, B:247:0x19b8, B:253:0x1a9b, B:255:0x1aa8, B:256:0x1aee, B:258:0x1af7, B:260:0x1b0f, B:261:0x1b5b, B:309:0x2a91, B:311:0x2a9e, B:312:0x2ae1, B:329:0x3085, B:331:0x3092, B:333:0x30dc, B:339:0x31ba, B:341:0x31c7, B:342:0x3204, B:400:0x3744, B:402:0x3751, B:403:0x3790, B:315:0x2aef, B:317:0x2b07, B:318:0x2b4b, B:273:0x2842, B:275:0x284f, B:277:0x289f, B:206:0x154b, B:208:0x1558, B:210:0x15a5, B:101:0x0c71, B:103:0x0c7f, B:104:0x0cc5, B:39:0x064c, B:41:0x0656, B:42:0x069e, B:52:0x0707, B:54:0x0714, B:55:0x075f), top: B:430:0x01a5 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x06af  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0a6e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object[] IsEnabledMessageCompanion(android.content.Context r62, int r63, int r64, int r65) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 14554
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.presentation.adapter.renderers.ExpandableViewRenderer.IsEnabledMessageCompanion(android.content.Context, int, int, int):java.lang.Object[]");
    }

    public final void setHolder(ExpandableViewHolder expandableViewHolder) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 67;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        this.holder = expandableViewHolder;
        if (i4 == 0) {
            int i5 = 23 / 0;
        }
        int i6 = i2 + 59;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setHided(boolean z) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.isHided = z;
        if (i3 != 0) {
            throw null;
        }
    }

    public final boolean isHided() {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.isHided;
        if (i3 == 0) {
            int i4 = 48 / 0;
        }
        return z;
    }

    public final RecyclerView getRecyclerView() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 85;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        RecyclerView recyclerView = this.recyclerView;
        int i5 = i2 + 35;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return recyclerView;
    }

    public final ExpandableViewHolder getHolder() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 107;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        ExpandableViewHolder expandableViewHolder = this.holder;
        int i5 = i2 + 103;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return expandableViewHolder;
        }
        throw null;
    }

    public final Context getContext() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 5;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Context context = this.context;
        int i5 = i2 + 11;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return context;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX INFO: renamed from: instrumented$0$bindView$-Lbr-com-xp-dynamic-data-model-SimpleVO-Lbr-com-xp-dynamic-presentation-adapter-renderers-ExpandableViewHolder-ZI-V, reason: not valid java name */
    private static /* synthetic */ void m176xf21b2df4(ExpandableViewRenderer expandableViewRenderer, ExpandableViewHolder expandableViewHolder, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                bindView$lambda$0(expandableViewRenderer, expandableViewHolder, view);
                Callback.onClick_exit();
                throw null;
            }
            bindView$lambda$0(expandableViewRenderer, expandableViewHolder, view);
            Callback.onClick_exit();
            int i4 = IsEnabledMessage + 63;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ void $r8$lambda$GbqIWZvOd8QCnxzytDvQscwExrc(ExpandableViewRenderer expandableViewRenderer, ExpandableViewHolder expandableViewHolder, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        m176xf21b2df4(expandableViewRenderer, expandableViewHolder, view);
        int i4 = IsEnabledMessage + 77;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }
}
