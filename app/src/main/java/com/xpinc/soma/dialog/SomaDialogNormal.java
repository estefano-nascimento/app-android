package com.xpinc.soma.dialog;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.dialog.databinding.DialogNormalBinding;
import com.xpinc.soma.drawableutils.UtilsKt;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.ContextExtensionKt;
import com.xpinc.soma.utils.ViewExtentionKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b?\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000e\u001a\u00020\r2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000b2\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u000e\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R*\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00068\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R*\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u001a8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R*\u0010!\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0015\u001a\u0004\b\"\u0010\u0017\"\u0004\b#\u0010\u0019R*\u0010$\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u001a8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001c\u001a\u0004\b%\u0010\u001e\"\u0004\b&\u0010 R*\u0010'\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010\u0015\u001a\u0004\b(\u0010\u0017\"\u0004\b)\u0010\u0019R.\u0010+\u001a\u0004\u0018\u00010*2\b\u0010\u0013\u001a\u0004\u0018\u00010*8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R*\u00101\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b1\u0010\u0015\u001a\u0004\b2\u0010\u0017\"\u0004\b3\u0010\u0019R*\u00104\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b4\u0010\u0015\u001a\u0004\b5\u0010\u0017\"\u0004\b6\u0010\u0019R*\u00107\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u001a8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b7\u0010\u001c\u001a\u0004\b8\u0010\u001e\"\u0004\b9\u0010 R*\u0010:\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u001a8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b:\u0010\u001c\u001a\u0004\b;\u0010\u001e\"\u0004\b<\u0010 R*\u0010=\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u001a8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b=\u0010\u001c\u001a\u0004\b>\u0010\u001e\"\u0004\b?\u0010 R*\u0010@\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u001a8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b@\u0010\u001c\u001a\u0004\bA\u0010\u001e\"\u0004\bB\u0010 R*\u0010C\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bC\u0010\u0015\u001a\u0004\bD\u0010\u0017\"\u0004\bE\u0010\u0019R.\u0010F\u001a\u0004\u0018\u00010*2\b\u0010\u0013\u001a\u0004\u0018\u00010*8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bF\u0010,\u001a\u0004\bG\u0010.\"\u0004\bH\u00100R*\u0010I\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bI\u0010\u0015\u001a\u0004\bJ\u0010\u0017\"\u0004\bK\u0010\u0019R*\u0010L\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u001a8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bL\u0010\u001c\u001a\u0004\bM\u0010\u001e\"\u0004\bN\u0010 R>\u0010O\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\f2\u0010\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR*\u0010U\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u001a8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bU\u0010\u001c\u001a\u0004\bV\u0010\u001e\"\u0004\bW\u0010 R*\u0010X\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u001a8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bX\u0010\u001c\u001a\u0004\bY\u0010\u001e\"\u0004\bZ\u0010 R*\u0010[\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u001a8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b[\u0010\u001c\u001a\u0004\b\\\u0010\u001e\"\u0004\b]\u0010 R*\u0010^\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u001a8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b^\u0010\u001c\u001a\u0004\b_\u0010\u001e\"\u0004\b`\u0010 R*\u0010a\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u001a8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\ba\u0010\u001c\u001a\u0004\bb\u0010\u001e\"\u0004\bc\u0010 R*\u0010d\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u001a8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bd\u0010\u001c\u001a\u0004\be\u0010\u001e\"\u0004\bf\u0010 R*\u0010g\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u001a8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bg\u0010\u001c\u001a\u0004\bh\u0010\u001e\"\u0004\bi\u0010 R*\u0010k\u001a\u00020j2\u0006\u0010\u0013\u001a\u00020j8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bk\u0010l\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR.\u0010q\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000b8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bq\u0010r\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR.\u0010x\u001a\u0004\u0018\u00010w2\b\u0010\u0013\u001a\u0004\u0018\u00010w8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R+\u0010~\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0013\n\u0004\b~\u0010\u0015\u001a\u0004\b\u007f\u0010\u0017\"\u0005\b\u0080\u0001\u0010\u0019R.\u0010\u0081\u0001\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b\u0081\u0001\u0010\u0015\u001a\u0005\b\u0082\u0001\u0010\u0017\"\u0005\b\u0083\u0001\u0010\u0019R.\u0010\u0084\u0001\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b\u0084\u0001\u0010\u0015\u001a\u0005\b\u0085\u0001\u0010\u0017\"\u0005\b\u0086\u0001\u0010\u0019R.\u0010\u0087\u0001\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u001a8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b\u0087\u0001\u0010\u001c\u001a\u0005\b\u0088\u0001\u0010\u001e\"\u0005\b\u0089\u0001\u0010 R.\u0010\u008a\u0001\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b\u008a\u0001\u0010\u0015\u001a\u0005\b\u008b\u0001\u0010\u0017\"\u0005\b\u008c\u0001\u0010\u0019R.\u0010\u008d\u0001\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b\u008d\u0001\u0010\u0015\u001a\u0005\b\u008e\u0001\u0010\u0017\"\u0005\b\u008f\u0001\u0010\u0019R2\u0010\u0090\u0001\u001a\u0004\u0018\u00010*2\b\u0010\u0013\u001a\u0004\u0018\u00010*8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b\u0090\u0001\u0010,\u001a\u0005\b\u0091\u0001\u0010.\"\u0005\b\u0092\u0001\u00100R2\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000b8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b\u0093\u0001\u0010r\u001a\u0005\b\u0094\u0001\u0010t\"\u0005\b\u0095\u0001\u0010vR.\u0010\u0096\u0001\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b\u0096\u0001\u0010\u0015\u001a\u0005\b\u0097\u0001\u0010\u0017\"\u0005\b\u0098\u0001\u0010\u0019R.\u0010\u0099\u0001\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b\u0099\u0001\u0010\u0015\u001a\u0005\b\u009a\u0001\u0010\u0017\"\u0005\b\u009b\u0001\u0010\u0019R.\u0010\u009c\u0001\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u001a8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b\u009c\u0001\u0010\u001c\u001a\u0005\b\u009d\u0001\u0010\u001e\"\u0005\b\u009e\u0001\u0010 R.\u0010\u009f\u0001\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u001a8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b\u009f\u0001\u0010\u001c\u001a\u0005\b \u0001\u0010\u001e\"\u0005\b¡\u0001\u0010 R7\u0010£\u0001\u001a\u0005\u0018\u00010¢\u00012\t\u0010\u0013\u001a\u0005\u0018\u00010¢\u00018\u0007@GX\u0087\u000e¢\u0006\u0018\n\u0006\b£\u0001\u0010¤\u0001\u001a\u0006\b¥\u0001\u0010¦\u0001\"\u0006\b§\u0001\u0010¨\u0001R.\u0010©\u0001\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u001a8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b©\u0001\u0010\u001c\u001a\u0005\bª\u0001\u0010\u001e\"\u0005\b«\u0001\u0010 R.\u0010¬\u0001\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u001a8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b¬\u0001\u0010\u001c\u001a\u0005\b\u00ad\u0001\u0010\u001e\"\u0005\b®\u0001\u0010 R.\u0010¯\u0001\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u001a8\u0007@GX\u0087\u000e¢\u0006\u0015\n\u0005\b¯\u0001\u0010\u001c\u001a\u0005\b°\u0001\u0010\u001e\"\u0005\b±\u0001\u0010 "}, d2 = {"Lcom/xpinc/soma/dialog/SomaDialogNormal;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "Lkotlin/Function0;", "", "FlutterError", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "Lcom/xpinc/soma/dialog/databinding/DialogNormalBinding;", "ColorUtils", "Lcom/xpinc/soma/dialog/databinding/DialogNormalBinding;", "value", "infoViewBackgroundColor", "I", "getInfoViewBackgroundColor", "()I", "setInfoViewBackgroundColor", "(I)V", "", "infoViewBackgroundRadius", CoreConstants.Wrapper.Type.FLUTTER, "getInfoViewBackgroundRadius", "()F", "setInfoViewBackgroundRadius", "(F)V", "infoViewBackgroundBorderColor", "getInfoViewBackgroundBorderColor", "setInfoViewBackgroundBorderColor", "infoViewBackgroundBorderSize", "getInfoViewBackgroundBorderSize", "setInfoViewBackgroundBorderSize", "infoIcon", "getInfoIcon", "setInfoIcon", "Landroid/graphics/drawable/Drawable;", "infoIconDrawable", "Landroid/graphics/drawable/Drawable;", "getInfoIconDrawable", "()Landroid/graphics/drawable/Drawable;", "setInfoIconDrawable", "(Landroid/graphics/drawable/Drawable;)V", "infoIconRes", "getInfoIconRes", "setInfoIconRes", "infoIconColor", "getInfoIconColor", "setInfoIconColor", "infoIconWidth", "getInfoIconWidth", "setInfoIconWidth", "infoIconHeight", "getInfoIconHeight", "setInfoIconHeight", "infoIconMarginStart", "getInfoIconMarginStart", "setInfoIconMarginStart", "infoIconMarginEnd", "getInfoIconMarginEnd", "setInfoIconMarginEnd", "actionIcon", "getActionIcon", "setActionIcon", "actionIconDrawable", "getActionIconDrawable", "setActionIconDrawable", "actionIconColor", "getActionIconColor", "setActionIconColor", "actionIconWidth", "getActionIconWidth", "setActionIconWidth", "actionListener", "Lkotlin/jvm/functions/Function0;", "getActionListener", "()Lkotlin/jvm/functions/Function0;", "setActionListener", "(Lkotlin/jvm/functions/Function0;)V", "actionIconHeight", "getActionIconHeight", "setActionIconHeight", "actionIconMarginStart", "getActionIconMarginStart", "setActionIconMarginStart", "actionIconMarginEnd", "getActionIconMarginEnd", "setActionIconMarginEnd", "containerMarginTop", "getContainerMarginTop", "setContainerMarginTop", "containerMarginStart", "getContainerMarginStart", "setContainerMarginStart", "containerMarginEnd", "getContainerMarginEnd", "setContainerMarginEnd", "containerMarginBottom", "getContainerMarginBottom", "setContainerMarginBottom", "", "showMessage", "Z", "getShowMessage", "()Z", "setShowMessage", "(Z)V", "message", "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", "setMessage", "(Ljava/lang/String;)V", "Landroid/text/Spannable;", "spannableMessage", "Landroid/text/Spannable;", "getSpannableMessage", "()Landroid/text/Spannable;", "setSpannableMessage", "(Landroid/text/Spannable;)V", "messageStyle", "getMessageStyle", "setMessageStyle", "messageTextColor", "getMessageTextColor", "setMessageTextColor", "messageLineSpacingExtra", "getMessageLineSpacingExtra", "setMessageLineSpacingExtra", "linkTextMarginTop", "getLinkTextMarginTop", "setLinkTextMarginTop", "linkTextColor", "getLinkTextColor", "setLinkTextColor", "image", "getImage", "setImage", "imageDrawable", "getImageDrawable", "setImageDrawable", "title", "getTitle", "setTitle", "titleStyle", "getTitleStyle", "setTitleStyle", "titleTextColor", "getTitleTextColor", "setTitleTextColor", "titleMarginStart", "getTitleMarginStart", "setTitleMarginStart", "titleMarginEnd", "getTitleMarginEnd", "setTitleMarginEnd", "Landroid/view/View;", "contentView", "Landroid/view/View;", "getContentView", "()Landroid/view/View;", "setContentView", "(Landroid/view/View;)V", "contentViewMarginTop", "getContentViewMarginTop", "setContentViewMarginTop", "marginTop", "getMarginTop", "setMarginTop", "marginBottom", "getMarginBottom", "setMarginBottom"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaDialogNormal extends ConstraintLayout {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final DialogNormalBinding FlutterError;
    private int actionIcon;
    private int actionIconColor;
    private Drawable actionIconDrawable;
    private float actionIconHeight;
    private float actionIconMarginEnd;
    private float actionIconMarginStart;
    private float actionIconWidth;
    private Function0<Unit> actionListener;
    private float containerMarginBottom;
    private float containerMarginEnd;
    private float containerMarginStart;
    private float containerMarginTop;
    private View contentView;
    private float contentViewMarginTop;
    private int image;
    private Drawable imageDrawable;
    private int infoIcon;
    private int infoIconColor;
    private Drawable infoIconDrawable;
    private float infoIconHeight;
    private float infoIconMarginEnd;
    private float infoIconMarginStart;
    private int infoIconRes;
    private float infoIconWidth;
    private int infoViewBackgroundBorderColor;
    private float infoViewBackgroundBorderSize;
    private int infoViewBackgroundColor;
    private float infoViewBackgroundRadius;
    private int linkTextColor;
    private float linkTextMarginTop;
    private float marginBottom;
    private float marginTop;
    private String message;
    private int messageLineSpacingExtra;
    private int messageStyle;
    private int messageTextColor;
    private boolean showMessage;
    private Spannable spannableMessage;
    private String title;
    private float titleMarginEnd;
    private float titleMarginStart;
    private int titleStyle;
    private int titleTextColor;

    public /* synthetic */ SomaDialogNormal(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.ColorUtils : i, (i3 & 8) != 0 ? R.style.ColorUtilsCompanion : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaDialogNormal(Context context, AttributeSet attributeSet, int i, int i2) {
        super(new ContextThemeWrapper(context, i2), attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        DialogNormalBinding dialogNormalBindingIsEnabledMessage = DialogNormalBinding.IsEnabledMessage(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(dialogNormalBindingIsEnabledMessage, "");
        this.FlutterError = dialogNormalBindingIsEnabledMessage;
        this.showMessage = true;
        this.message = ContextExtensionKt.IsEnabledMessage(context);
        setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.IMediaControllerCallbackStub, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setContentViewMarginTop(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatCallbackStubCompat, 0.0f));
        setTitleMarginEnd(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompatMediaSessionImplApi191, 0.0f));
        setTitleMarginStart(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompatMediaSessionImplApi21, 0.0f));
        setTitleStyle(typedArrayObtainStyledAttributes.getResourceId(R.styleable.MediaSessionCompatMediaSessionImplApi18, 0));
        setTitleTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatMediaSessionImplApi19, -16777216));
        setTitle(typedArrayObtainStyledAttributes.getString(R.styleable.MediaSessionCompatCallback));
        setImageDrawable(typedArrayObtainStyledAttributes.getDrawable(R.styleable.MediaControllerCompatMediaControllerImpl));
        setLinkTextMarginTop(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompat, 0.0f));
        setLinkTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatTransportControlsApi24, 0));
        setMessageLineSpacingExtra((int) typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompat1, 0.0f));
        setMessageStyle(typedArrayObtainStyledAttributes.getResourceId(R.styleable.MediaSessionCompatCallbackCallbackHandler, 0));
        setMessage(typedArrayObtainStyledAttributes.getString(R.styleable.MediaControllerCompatTransportControlsBase));
        setShowMessage(typedArrayObtainStyledAttributes.getBoolean(R.styleable.MediaSessionCompatMediaSessionImpl, true));
        setContainerMarginTop(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatMediaControllerImplApi21ExtraBinderRequestResultReceiver, 0.0f));
        setContainerMarginBottom(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatCallback, 0.0f));
        setContainerMarginEnd(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompat, 0.0f));
        setContainerMarginStart(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatMediaControllerImplApi21ExtraCallback, 0.0f));
        setActionIconMarginEnd(typedArrayObtainStyledAttributes.getDimension(R.styleable.IMediaControllerCallback_Parcel, 0.0f));
        setActionIconMarginStart(typedArrayObtainStyledAttributes.getDimension(R.styleable.IMediaSessionStub, 0.0f));
        setActionIconHeight(typedArrayObtainStyledAttributes.getDimension(R.styleable.IMediaSession, 0.0f));
        setActionIconWidth(typedArrayObtainStyledAttributes.getDimension(R.styleable.IMediaSessionDefault, 0.0f));
        setActionIconColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaControllerCallbackStubProxy, 0));
        setActionIconDrawable(typedArrayObtainStyledAttributes.getDrawable(R.styleable.IMediaControllerCallbackDefault));
        setInfoIconMarginEnd(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatMediaControllerImplBase, 0.0f));
        setInfoIconMarginStart(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatTransportControls, 0.0f));
        setInfoIconHeight(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatTransportControlsApi21, 0.0f));
        setInfoIconWidth(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatPlaybackInfo, 0.0f));
        setInfoIconColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatMediaControllerImplApi29, 0));
        setInfoIconDrawable(typedArrayObtainStyledAttributes.getDrawable(R.styleable.MediaControllerCompatMediaControllerImplApi21));
        setMarginTop(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatTransportControlsApi29, 0.0f));
        setMarginBottom(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatTransportControlsApi23, 0.0f));
        setInfoViewBackgroundColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatCallbackMediaControllerCallbackApi21, 0));
        setInfoViewBackgroundRadius(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatCallbackMessageHandler, 0.0f));
        setInfoViewBackgroundBorderColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaSessionStubProxy, 0));
        setInfoViewBackgroundBorderSize(typedArrayObtainStyledAttributes.getDimension(R.styleable.IMediaSession_Parcel, 0.0f));
        setMessageTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatCallbackMediaSessionCallbackApi21, 0));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setInfoViewBackgroundColor(int i) {
        this.infoViewBackgroundColor = i;
        setBackground(UtilsKt.ColorUtilsCompanion(this.infoViewBackgroundRadius, i, Integer.valueOf((int) this.infoViewBackgroundBorderSize), Integer.valueOf(this.infoViewBackgroundBorderColor), 3));
    }

    public final void setInfoViewBackgroundRadius(float f) {
        this.infoViewBackgroundRadius = f;
        setBackground(UtilsKt.ColorUtilsCompanion(f, this.infoViewBackgroundColor, Integer.valueOf((int) this.infoViewBackgroundBorderSize), Integer.valueOf(this.infoViewBackgroundBorderColor), 3));
    }

    public final void setInfoViewBackgroundBorderColor(int i) {
        this.infoViewBackgroundBorderColor = i;
        setBackground(UtilsKt.ColorUtilsCompanion(this.infoViewBackgroundRadius, this.infoViewBackgroundColor, Integer.valueOf((int) this.infoViewBackgroundBorderSize), Integer.valueOf(i), 3));
    }

    public final void setInfoViewBackgroundBorderSize(float f) {
        this.infoViewBackgroundBorderSize = f;
        setBackground(UtilsKt.ColorUtilsCompanion(this.infoViewBackgroundRadius, this.infoViewBackgroundColor, Integer.valueOf((int) f), Integer.valueOf(this.infoViewBackgroundBorderColor), 3));
    }

    public final void setInfoIcon(int i) {
        ImageView imageView;
        this.infoIcon = i;
        DialogNormalBinding dialogNormalBinding = this.FlutterError;
        if (dialogNormalBinding == null || (imageView = dialogNormalBinding.FlutterError) == null) {
            return;
        }
        imageView.setImageResource(i);
    }

    public final void setInfoIconDrawable(Drawable drawable) {
        ImageView imageView;
        this.infoIconDrawable = drawable;
        DialogNormalBinding dialogNormalBinding = this.FlutterError;
        if (dialogNormalBinding == null || (imageView = dialogNormalBinding.FlutterError) == null) {
            return;
        }
        imageView.setImageDrawable(drawable);
    }

    public final void setInfoIconRes(int i) {
        DialogNormalBinding dialogNormalBinding;
        ImageView imageView;
        this.infoIconRes = i;
        if (i == 0 || (dialogNormalBinding = this.FlutterError) == null || (imageView = dialogNormalBinding.FlutterError) == null) {
            return;
        }
        imageView.setImageDrawable(ContextCompat.getDrawable(getContext(), i));
    }

    public final void setInfoIconColor(int i) {
        this.infoIconColor = i;
        this.FlutterError.FlutterError.setColorFilter(i);
    }

    public final void setInfoIconWidth(float f) {
        this.infoIconWidth = f;
        this.FlutterError.FlutterError.getLayoutParams().width = (int) f;
    }

    public final void setInfoIconHeight(float f) {
        this.infoIconHeight = f;
        this.FlutterError.FlutterError.getLayoutParams().height = (int) f;
    }

    public final void setInfoIconMarginStart(float f) {
        ImageView imageView;
        this.infoIconMarginStart = f;
        DialogNormalBinding dialogNormalBinding = this.FlutterError;
        ViewGroup.LayoutParams layoutParams = (dialogNormalBinding == null || (imageView = dialogNormalBinding.FlutterError) == null) ? null : imageView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        ((ConstraintLayout.LayoutParams) layoutParams).setMarginStart((int) f);
    }

    public final void setInfoIconMarginEnd(float f) {
        ImageView imageView;
        this.infoIconMarginEnd = f;
        DialogNormalBinding dialogNormalBinding = this.FlutterError;
        ViewGroup.LayoutParams layoutParams = (dialogNormalBinding == null || (imageView = dialogNormalBinding.FlutterError) == null) ? null : imageView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        ((ConstraintLayout.LayoutParams) layoutParams).setMarginEnd((int) f);
    }

    public final void setActionIcon(int i) {
        ImageView imageView;
        this.actionIcon = i;
        DialogNormalBinding dialogNormalBinding = this.FlutterError;
        if (dialogNormalBinding == null || (imageView = dialogNormalBinding.IsEnabledMessageCompanion) == null) {
            return;
        }
        imageView.setImageResource(i);
    }

    public final void setActionIconDrawable(Drawable drawable) {
        ImageView imageView;
        this.actionIconDrawable = drawable;
        DialogNormalBinding dialogNormalBinding = this.FlutterError;
        if (dialogNormalBinding == null || (imageView = dialogNormalBinding.IsEnabledMessageCompanion) == null) {
            return;
        }
        imageView.setImageDrawable(drawable);
    }

    public final void setActionIconColor(int i) {
        ImageView imageView;
        this.actionIconColor = i;
        DialogNormalBinding dialogNormalBinding = this.FlutterError;
        if (dialogNormalBinding == null || (imageView = dialogNormalBinding.IsEnabledMessageCompanion) == null) {
            return;
        }
        imageView.setColorFilter(i);
    }

    public final void setActionIconWidth(float f) {
        this.actionIconWidth = f;
        this.FlutterError.IsEnabledMessageCompanion.getLayoutParams().width = (int) f;
    }

    public final void setActionListener(final Function0<Unit> function0) {
        ImageView imageView;
        this.actionListener = function0;
        DialogNormalBinding dialogNormalBinding = this.FlutterError;
        if (dialogNormalBinding == null || (imageView = dialogNormalBinding.IsEnabledMessageCompanion) == null) {
            return;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.dialog.SomaDialogNormal$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SomaDialogNormal.IsEnabledMessage(function0, view);
            }
        });
    }

    public final void setActionIconHeight(float f) {
        this.actionIconHeight = f;
        this.FlutterError.IsEnabledMessageCompanion.getLayoutParams().height = (int) f;
    }

    public final void setActionIconMarginStart(float f) {
        ImageView imageView;
        this.actionIconMarginStart = f;
        DialogNormalBinding dialogNormalBinding = this.FlutterError;
        ViewGroup.LayoutParams layoutParams = (dialogNormalBinding == null || (imageView = dialogNormalBinding.IsEnabledMessageCompanion) == null) ? null : imageView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        ((ConstraintLayout.LayoutParams) layoutParams).setMarginStart((int) f);
    }

    public final void setActionIconMarginEnd(float f) {
        ImageView imageView;
        this.actionIconMarginEnd = f;
        DialogNormalBinding dialogNormalBinding = this.FlutterError;
        ViewGroup.LayoutParams layoutParams = (dialogNormalBinding == null || (imageView = dialogNormalBinding.IsEnabledMessageCompanion) == null) ? null : imageView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        ((ConstraintLayout.LayoutParams) layoutParams).setMarginEnd((int) f);
    }

    public final void setContainerMarginTop(float f) {
        LinearLayout linearLayout;
        this.containerMarginTop = f;
        DialogNormalBinding dialogNormalBinding = this.FlutterError;
        ViewGroup.LayoutParams layoutParams = (dialogNormalBinding == null || (linearLayout = dialogNormalBinding.ColorUtils) == null) ? null : linearLayout.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        ((ConstraintLayout.LayoutParams) layoutParams).topMargin = (int) f;
    }

    public final void setContainerMarginStart(float f) {
        LinearLayout linearLayout;
        this.containerMarginStart = f;
        DialogNormalBinding dialogNormalBinding = this.FlutterError;
        ViewGroup.LayoutParams layoutParams = (dialogNormalBinding == null || (linearLayout = dialogNormalBinding.ColorUtils) == null) ? null : linearLayout.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        ((ConstraintLayout.LayoutParams) layoutParams).setMarginStart((int) f);
    }

    public final void setContainerMarginEnd(float f) {
        LinearLayout linearLayout;
        this.containerMarginEnd = f;
        DialogNormalBinding dialogNormalBinding = this.FlutterError;
        ViewGroup.LayoutParams layoutParams = (dialogNormalBinding == null || (linearLayout = dialogNormalBinding.ColorUtils) == null) ? null : linearLayout.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        ((ConstraintLayout.LayoutParams) layoutParams).setMarginEnd((int) f);
    }

    public final void setContainerMarginBottom(float f) {
        LinearLayout linearLayout;
        this.containerMarginBottom = f;
        DialogNormalBinding dialogNormalBinding = this.FlutterError;
        ViewGroup.LayoutParams layoutParams = (dialogNormalBinding == null || (linearLayout = dialogNormalBinding.ColorUtils) == null) ? null : linearLayout.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        ((ConstraintLayout.LayoutParams) layoutParams).bottomMargin = (int) f;
    }

    public final void setShowMessage(boolean z) {
        SomaTextView somaTextView;
        SomaTextView somaTextView2;
        this.showMessage = z;
        if (z) {
            DialogNormalBinding dialogNormalBinding = this.FlutterError;
            if (dialogNormalBinding == null || (somaTextView2 = dialogNormalBinding.WakelockPlusApi) == null) {
                return;
            }
            ViewExtentionKt.FlutterError(somaTextView2);
            return;
        }
        DialogNormalBinding dialogNormalBinding2 = this.FlutterError;
        if (dialogNormalBinding2 == null || (somaTextView = dialogNormalBinding2.WakelockPlusApi) == null) {
            return;
        }
        ViewExtentionKt.IsEnabledMessageCompanion(somaTextView);
    }

    public final void setMessage(String str) {
        SomaTextView somaTextView;
        SomaTextView somaTextView2;
        SomaTextView somaTextView3;
        this.message = str;
        if (str == null || str.length() <= 0) {
            DialogNormalBinding dialogNormalBinding = this.FlutterError;
            if (dialogNormalBinding == null || (somaTextView = dialogNormalBinding.WakelockPlusApi) == null) {
                return;
            }
            ViewExtentionKt.IsEnabledMessageCompanion(somaTextView);
            return;
        }
        DialogNormalBinding dialogNormalBinding2 = this.FlutterError;
        if (dialogNormalBinding2 != null && (somaTextView3 = dialogNormalBinding2.WakelockPlusApi) != null) {
            ViewExtentionKt.FlutterError(somaTextView3);
        }
        DialogNormalBinding dialogNormalBinding3 = this.FlutterError;
        if (dialogNormalBinding3 == null || (somaTextView2 = dialogNormalBinding3.WakelockPlusApi) == null) {
            return;
        }
        somaTextView2.setText(this.message);
    }

    public final void setSpannableMessage(Spannable spannable) {
        SomaTextView somaTextView;
        SomaTextView somaTextView2;
        SomaTextView somaTextView3;
        this.spannableMessage = spannable;
        if (spannable == null || spannable.length() <= 0) {
            DialogNormalBinding dialogNormalBinding = this.FlutterError;
            if (dialogNormalBinding == null || (somaTextView = dialogNormalBinding.WakelockPlusApi) == null) {
                return;
            }
            ViewExtentionKt.IsEnabledMessageCompanion(somaTextView);
            return;
        }
        DialogNormalBinding dialogNormalBinding2 = this.FlutterError;
        if (dialogNormalBinding2 != null && (somaTextView3 = dialogNormalBinding2.WakelockPlusApi) != null) {
            ViewExtentionKt.FlutterError(somaTextView3);
        }
        DialogNormalBinding dialogNormalBinding3 = this.FlutterError;
        if (dialogNormalBinding3 == null || (somaTextView2 = dialogNormalBinding3.WakelockPlusApi) == null) {
            return;
        }
        somaTextView2.setText(this.spannableMessage);
    }

    public final void setMessageStyle(int i) {
        this.messageStyle = i;
        SomaTextView somaTextView = this.FlutterError.WakelockPlusApi;
        if (somaTextView != null) {
            somaTextView.setTextAppearance(getContext(), i);
        }
    }

    public final void setMessageTextColor(int i) {
        this.messageTextColor = i;
        SomaTextView somaTextView = this.FlutterError.WakelockPlusApi;
        if (somaTextView != null) {
            somaTextView.setTextColor(i);
        }
    }

    public final void setMessageLineSpacingExtra(int i) {
        SomaTextView somaTextView;
        this.messageLineSpacingExtra = i;
        DialogNormalBinding dialogNormalBinding = this.FlutterError;
        if (dialogNormalBinding == null || (somaTextView = dialogNormalBinding.WakelockPlusApi) == null) {
            return;
        }
        somaTextView.setLineSpacing(TypedValue.applyDimension(2, i, getResources().getDisplayMetrics()), 1.0f);
    }

    public final void setLinkTextMarginTop(float f) {
        LinkText linkText;
        this.linkTextMarginTop = f;
        DialogNormalBinding dialogNormalBinding = this.FlutterError;
        ViewGroup.LayoutParams layoutParams = (dialogNormalBinding == null || (linkText = dialogNormalBinding.Messages_gKt) == null) ? null : linkText.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        ((LinearLayout.LayoutParams) layoutParams).topMargin = (int) f;
    }

    public final void setLinkTextColor(int i) {
        LinkText linkText;
        this.linkTextColor = i;
        DialogNormalBinding dialogNormalBinding = this.FlutterError;
        if (dialogNormalBinding == null || (linkText = dialogNormalBinding.Messages_gKt) == null) {
            return;
        }
        linkText.setTextColor(i);
    }

    public final void setImage(int i) {
        AppCompatImageView appCompatImageView;
        AppCompatImageView appCompatImageView2;
        this.image = i;
        DialogNormalBinding dialogNormalBinding = this.FlutterError;
        if (dialogNormalBinding != null && (appCompatImageView2 = dialogNormalBinding.IsEnabledMessage) != null) {
            appCompatImageView2.setImageDrawable(ContextCompat.getDrawable(getContext(), i));
        }
        DialogNormalBinding dialogNormalBinding2 = this.FlutterError;
        if (dialogNormalBinding2 == null || (appCompatImageView = dialogNormalBinding2.IsEnabledMessage) == null) {
            return;
        }
        ViewExtentionKt.FlutterError(appCompatImageView);
    }

    public final void setImageDrawable(Drawable drawable) {
        AppCompatImageView appCompatImageView;
        AppCompatImageView appCompatImageView2;
        this.imageDrawable = drawable;
        DialogNormalBinding dialogNormalBinding = this.FlutterError;
        if (dialogNormalBinding != null && (appCompatImageView2 = dialogNormalBinding.IsEnabledMessage) != null) {
            appCompatImageView2.setImageDrawable(drawable);
        }
        DialogNormalBinding dialogNormalBinding2 = this.FlutterError;
        if (dialogNormalBinding2 == null || (appCompatImageView = dialogNormalBinding2.IsEnabledMessage) == null) {
            return;
        }
        ViewExtentionKt.FlutterError(appCompatImageView);
    }

    public final void setTitle(String str) {
        SomaTextView somaTextView;
        SomaTextView somaTextView2;
        SomaTextView somaTextView3;
        this.title = str;
        if (str == null || str.length() <= 0) {
            DialogNormalBinding dialogNormalBinding = this.FlutterError;
            if (dialogNormalBinding == null || (somaTextView = dialogNormalBinding.ToggleMessage) == null) {
                return;
            }
            ViewExtentionKt.IsEnabledMessageCompanion(somaTextView);
            return;
        }
        DialogNormalBinding dialogNormalBinding2 = this.FlutterError;
        if (dialogNormalBinding2 != null && (somaTextView3 = dialogNormalBinding2.ToggleMessage) != null) {
            ViewExtentionKt.FlutterError(somaTextView3);
        }
        DialogNormalBinding dialogNormalBinding3 = this.FlutterError;
        if (dialogNormalBinding3 == null || (somaTextView2 = dialogNormalBinding3.ToggleMessage) == null) {
            return;
        }
        somaTextView2.setText(this.title);
    }

    public final void setTitleStyle(int i) {
        this.titleStyle = i;
        SomaTextView somaTextView = this.FlutterError.ToggleMessage;
        if (somaTextView != null) {
            somaTextView.setTextAppearance(getContext(), i);
        }
    }

    public final void setTitleTextColor(int i) {
        this.titleTextColor = i;
        SomaTextView somaTextView = this.FlutterError.ToggleMessage;
        if (somaTextView != null) {
            somaTextView.setTextColor(i);
        }
    }

    public final void setTitleMarginStart(float f) {
        SomaTextView somaTextView;
        this.titleMarginStart = f;
        DialogNormalBinding dialogNormalBinding = this.FlutterError;
        ViewGroup.LayoutParams layoutParams = (dialogNormalBinding == null || (somaTextView = dialogNormalBinding.ToggleMessage) == null) ? null : somaTextView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        ((ConstraintLayout.LayoutParams) layoutParams).setMarginStart((int) f);
    }

    public final void setTitleMarginEnd(float f) {
        SomaTextView somaTextView;
        this.titleMarginEnd = f;
        DialogNormalBinding dialogNormalBinding = this.FlutterError;
        ViewGroup.LayoutParams layoutParams = (dialogNormalBinding == null || (somaTextView = dialogNormalBinding.ToggleMessage) == null) ? null : somaTextView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        ((ConstraintLayout.LayoutParams) layoutParams).setMarginEnd((int) f);
    }

    public final void setContentView(View view) {
        FrameLayout frameLayout;
        this.contentView = view;
        ViewParent parent = view != null ? view.getParent() : null;
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        DialogNormalBinding dialogNormalBinding = this.FlutterError;
        if (dialogNormalBinding == null || (frameLayout = dialogNormalBinding.ColorUtilsCompanion) == null) {
            return;
        }
        frameLayout.removeAllViews();
        if (view != null) {
            frameLayout.addView(view);
        }
    }

    public final void setContentViewMarginTop(float f) {
        FrameLayout frameLayout;
        this.contentViewMarginTop = f;
        DialogNormalBinding dialogNormalBinding = this.FlutterError;
        ViewGroup.LayoutParams layoutParams = (dialogNormalBinding == null || (frameLayout = dialogNormalBinding.ColorUtilsCompanion) == null) ? null : frameLayout.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        ((LinearLayout.LayoutParams) layoutParams).topMargin = (int) f;
    }

    public final void setMarginTop(float f) {
        ConstraintLayout constraintLayout;
        this.marginTop = f;
        DialogNormalBinding dialogNormalBinding = this.FlutterError;
        ViewGroup.LayoutParams layoutParams = (dialogNormalBinding == null || (constraintLayout = dialogNormalBinding.ToggleMessageCompanion) == null) ? null : constraintLayout.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        ((ConstraintLayout.LayoutParams) layoutParams).topMargin = (int) f;
    }

    public final void setMarginBottom(float f) {
        FrameLayout frameLayout;
        this.marginBottom = f;
        DialogNormalBinding dialogNormalBinding = this.FlutterError;
        ViewGroup.LayoutParams layoutParams = (dialogNormalBinding == null || (frameLayout = dialogNormalBinding.ColorUtilsCompanion) == null) ? null : frameLayout.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        ((LinearLayout.LayoutParams) layoutParams).bottomMargin = (int) f;
    }

    public final void FlutterError(String p0, final Function0<Unit> p1) {
        this.FlutterError.Messages_gKt.setText(p0);
        this.FlutterError.Messages_gKt.setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.dialog.SomaDialogNormal$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SomaDialogNormal.ColorUtilsCompanion(p1, view);
            }
        });
        LinkText linkText = this.FlutterError.Messages_gKt;
        Intrinsics.checkNotNullExpressionValue(linkText, "");
        ViewExtentionKt.FlutterError(linkText);
    }

    public static /* synthetic */ void IsEnabledMessage(Function0 function0, View view) {
        Callback.onClick_enter(view);
        if (function0 != null) {
            try {
            } finally {
                Callback.onClick_exit();
            }
        }
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function0 function0, View view) {
        Callback.onClick_enter(view);
        if (function0 != null) {
            try {
                function0.invoke();
            } finally {
                Callback.onClick_exit();
            }
        }
    }

    public final int getTitleTextColor() {
        return this.titleTextColor;
    }

    public final int getTitleStyle() {
        return this.titleStyle;
    }

    public final float getTitleMarginStart() {
        return this.titleMarginStart;
    }

    public final float getTitleMarginEnd() {
        return this.titleMarginEnd;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Spannable getSpannableMessage() {
        return this.spannableMessage;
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

    public final int getMessageLineSpacingExtra() {
        return this.messageLineSpacingExtra;
    }

    public final String getMessage() {
        return this.message;
    }

    public final float getMarginTop() {
        return this.marginTop;
    }

    public final float getMarginBottom() {
        return this.marginBottom;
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

    public final int getInfoIconRes() {
        return this.infoIconRes;
    }

    public final float getInfoIconMarginStart() {
        return this.infoIconMarginStart;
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

    public final int getInfoIcon() {
        return this.infoIcon;
    }

    public final Drawable getImageDrawable() {
        return this.imageDrawable;
    }

    public final int getImage() {
        return this.image;
    }

    public final float getContentViewMarginTop() {
        return this.contentViewMarginTop;
    }

    public final View getContentView() {
        return this.contentView;
    }

    public final float getContainerMarginTop() {
        return this.containerMarginTop;
    }

    public final float getContainerMarginStart() {
        return this.containerMarginStart;
    }

    public final float getContainerMarginEnd() {
        return this.containerMarginEnd;
    }

    public final float getContainerMarginBottom() {
        return this.containerMarginBottom;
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
    public SomaDialogNormal(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaDialogNormal(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaDialogNormal(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
