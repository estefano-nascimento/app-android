package androidx.compose.material3;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.foundation.interaction.FocusInteractionKt;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.text.selection.TextSelectionColors;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.Color;
import com.dynatrace.android.agent.conf.ServerConfiguration;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\bS\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001BÝ\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\u0006\u0010\u0016\u001a\u00020\u0003\u0012\u0006\u0010\u0017\u001a\u00020\u0003\u0012\u0006\u0010\u0018\u001a\u00020\u0003\u0012\u0006\u0010\u0019\u001a\u00020\u0003\u0012\u0006\u0010\u001a\u001a\u00020\u0003\u0012\u0006\u0010\u001b\u001a\u00020\u0003\u0012\u0006\u0010\u001c\u001a\u00020\u0003\u0012\u0006\u0010\u001d\u001a\u00020\u0003\u0012\u0006\u0010\u001e\u001a\u00020\u0003\u0012\u0006\u0010\u001f\u001a\u00020\u0003\u0012\u0006\u0010 \u001a\u00020\u0003\u0012\u0006\u0010!\u001a\u00020\u0003\u0012\u0006\u0010\"\u001a\u00020\u0003\u0012\u0006\u0010#\u001a\u00020\u0003\u0012\u0006\u0010$\u001a\u00020\u0003\u0012\u0006\u0010%\u001a\u00020\u0003\u0012\u0006\u0010&\u001a\u00020\u0003\u0012\u0006\u0010'\u001a\u00020\u0003\u0012\u0006\u0010(\u001a\u00020\u0003\u0012\u0006\u0010)\u001a\u00020\u0003\u0012\u0006\u0010*\u001a\u00020\u0003\u0012\u0006\u0010+\u001a\u00020\u0003\u0012\u0006\u0010,\u001a\u00020\u0003\u0012\u0006\u0010-\u001a\u00020\u0003\u0012\u0006\u0010.\u001a\u00020\u0003¢\u0006\u0002\u0010/J-\u0010a\u001a\b\u0012\u0004\u0012\u00020\u00030b2\u0006\u0010c\u001a\u00020d2\u0006\u0010e\u001a\u00020d2\u0006\u0010f\u001a\u00020gH\u0001¢\u0006\u0004\bh\u0010iJÀ\u0003\u0010j\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u001b\u001a\u00020\u00032\b\b\u0002\u0010\u001c\u001a\u00020\u00032\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010\u001e\u001a\u00020\u00032\b\b\u0002\u0010\u001f\u001a\u00020\u00032\b\b\u0002\u0010 \u001a\u00020\u00032\b\b\u0002\u0010!\u001a\u00020\u00032\b\b\u0002\u0010\"\u001a\u00020\u00032\b\b\u0002\u0010#\u001a\u00020\u00032\b\b\u0002\u0010$\u001a\u00020\u00032\b\b\u0002\u0010%\u001a\u00020\u00032\b\b\u0002\u0010&\u001a\u00020\u00032\b\b\u0002\u0010'\u001a\u00020\u00032\b\b\u0002\u0010(\u001a\u00020\u00032\b\b\u0002\u0010)\u001a\u00020\u00032\b\b\u0002\u0010*\u001a\u00020\u00032\b\b\u0002\u0010+\u001a\u00020\u00032\b\b\u0002\u0010,\u001a\u00020\u00032\b\b\u0002\u0010-\u001a\u00020\u00032\b\b\u0002\u0010.\u001a\u00020\u0003ø\u0001\u0000¢\u0006\u0004\bk\u0010lJ\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030b2\u0006\u0010e\u001a\u00020dH\u0001¢\u0006\u0004\bm\u0010nJ\u0013\u0010o\u001a\u00020d2\b\u0010p\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010q\u001a\u00020rH\u0016J-\u0010s\u001a\b\u0012\u0004\u0012\u00020\u00030b2\u0006\u0010c\u001a\u00020d2\u0006\u0010e\u001a\u00020d2\u0006\u0010f\u001a\u00020gH\u0001¢\u0006\u0004\bt\u0010iJ-\u0010u\u001a\b\u0012\u0004\u0012\u00020\u00030b2\u0006\u0010c\u001a\u00020d2\u0006\u0010e\u001a\u00020d2\u0006\u0010f\u001a\u00020gH\u0001¢\u0006\u0004\bv\u0010iJ-\u0010w\u001a\b\u0012\u0004\u0012\u00020\u00030b2\u0006\u0010c\u001a\u00020d2\u0006\u0010e\u001a\u00020d2\u0006\u0010f\u001a\u00020gH\u0001¢\u0006\u0004\bx\u0010iJ-\u0010y\u001a\b\u0012\u0004\u0012\u00020\u00030b2\u0006\u0010c\u001a\u00020d2\u0006\u0010e\u001a\u00020d2\u0006\u0010f\u001a\u00020gH\u0001¢\u0006\u0004\bz\u0010iJ-\u0010{\u001a\b\u0012\u0004\u0012\u00020\u00030b2\u0006\u0010c\u001a\u00020d2\u0006\u0010e\u001a\u00020d2\u0006\u0010f\u001a\u00020gH\u0001¢\u0006\u0004\b|\u0010iJ-\u0010}\u001a\b\u0012\u0004\u0012\u00020\u00030b2\u0006\u0010c\u001a\u00020d2\u0006\u0010e\u001a\u00020d2\u0006\u0010f\u001a\u00020gH\u0001¢\u0006\u0004\b~\u0010iJ.\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020\u00030b2\u0006\u0010c\u001a\u00020d2\u0006\u0010e\u001a\u00020d2\u0006\u0010f\u001a\u00020gH\u0001¢\u0006\u0005\b\u0080\u0001\u0010iJ/\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020\u00030b2\u0006\u0010c\u001a\u00020d2\u0006\u0010e\u001a\u00020d2\u0006\u0010f\u001a\u00020gH\u0001¢\u0006\u0005\b\u0082\u0001\u0010iJ/\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020\u00030b2\u0006\u0010c\u001a\u00020d2\u0006\u0010e\u001a\u00020d2\u0006\u0010f\u001a\u00020gH\u0001¢\u0006\u0005\b\u0084\u0001\u0010iJ%\u0010\u0085\u0001\u001a\u00020\u000e*\u0004\u0018\u00010\u000e2\u000e\u0010\u0086\u0001\u001a\t\u0012\u0004\u0012\u00020\u000e0\u0087\u0001H\u0000¢\u0006\u0003\b\u0088\u0001R\u0019\u0010\u000b\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\b0\u00101R\u0019\u0010\t\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\b3\u00101R\u0019\u0010\u0011\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\b4\u00101R\u0019\u0010\u001d\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\b5\u00101R\u0019\u0010\u0015\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\b6\u00101R\u0019\u0010!\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\b7\u00101R\u0019\u0010)\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\b8\u00101R\u0019\u0010-\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\b9\u00101R\u0019\u0010%\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\b:\u00101R\u0019\u0010\u0005\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\b;\u00101R\u0019\u0010\u0019\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\b<\u00101R\u0019\u0010\n\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\b=\u00101R\u0019\u0010\f\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\b>\u00101R\u0019\u0010\u0012\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\b?\u00101R\u0019\u0010\u001e\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\b@\u00101R\u0019\u0010\u0016\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\bA\u00101R\u0019\u0010\"\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\bB\u00101R\u0019\u0010*\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\bC\u00101R\u0019\u0010.\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\bD\u00101R\u0019\u0010&\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\bE\u00101R\u0019\u0010\u0006\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\bF\u00101R\u0019\u0010\u001a\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\bG\u00101R\u0019\u0010\u0007\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\bH\u00101R\u0019\u0010\u000f\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\bI\u00101R\u0019\u0010\u001b\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\bJ\u00101R\u0019\u0010\u0013\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\bK\u00101R\u0019\u0010\u001f\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\bL\u00101R\u0019\u0010'\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\bM\u00101R\u0019\u0010+\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\bN\u00101R\u0019\u0010#\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\bO\u00101R\u0019\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\bP\u00101R\u0019\u0010\u0017\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\bQ\u00101R\u0014\u0010R\u001a\u00020\u000e8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\bS\u0010TR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\bU\u0010VR\u0019\u0010\b\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\bW\u00101R\u0019\u0010\u0010\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\bX\u00101R\u0019\u0010\u001c\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\bY\u00101R\u0019\u0010\u0014\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\bZ\u00101R\u0019\u0010 \u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\b[\u00101R\u0019\u0010(\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\b\\\u00101R\u0019\u0010,\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\b]\u00101R\u0019\u0010$\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\b^\u00101R\u0019\u0010\u0004\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\b_\u00101R\u0019\u0010\u0018\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\b`\u00101\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0089\u0001²\u0006\u000b\u0010\u008a\u0001\u001a\u00020dX\u008a\u0084\u0002²\u0006\u000b\u0010\u008a\u0001\u001a\u00020dX\u008a\u0084\u0002²\u0006\u000b\u0010\u008a\u0001\u001a\u00020dX\u008a\u0084\u0002²\u0006\u000b\u0010\u008a\u0001\u001a\u00020dX\u008a\u0084\u0002²\u0006\u000b\u0010\u008a\u0001\u001a\u00020dX\u008a\u0084\u0002²\u0006\u000b\u0010\u008a\u0001\u001a\u00020dX\u008a\u0084\u0002²\u0006\u000b\u0010\u008a\u0001\u001a\u00020dX\u008a\u0084\u0002²\u0006\u000b\u0010\u008a\u0001\u001a\u00020dX\u008a\u0084\u0002²\u0006\u000b\u0010\u008a\u0001\u001a\u00020dX\u008a\u0084\u0002²\u0006\u000b\u0010\u008a\u0001\u001a\u00020dX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/material3/TextFieldColors;", "", "focusedTextColor", "Landroidx/compose/ui/graphics/Color;", "unfocusedTextColor", "disabledTextColor", "errorTextColor", "focusedContainerColor", "unfocusedContainerColor", "disabledContainerColor", "errorContainerColor", "cursorColor", "errorCursorColor", "textSelectionColors", "Landroidx/compose/foundation/text/selection/TextSelectionColors;", "focusedIndicatorColor", "unfocusedIndicatorColor", "disabledIndicatorColor", "errorIndicatorColor", "focusedLeadingIconColor", "unfocusedLeadingIconColor", "disabledLeadingIconColor", "errorLeadingIconColor", "focusedTrailingIconColor", "unfocusedTrailingIconColor", "disabledTrailingIconColor", "errorTrailingIconColor", "focusedLabelColor", "unfocusedLabelColor", "disabledLabelColor", "errorLabelColor", "focusedPlaceholderColor", "unfocusedPlaceholderColor", "disabledPlaceholderColor", "errorPlaceholderColor", "focusedSupportingTextColor", "unfocusedSupportingTextColor", "disabledSupportingTextColor", "errorSupportingTextColor", "focusedPrefixColor", "unfocusedPrefixColor", "disabledPrefixColor", "errorPrefixColor", "focusedSuffixColor", "unfocusedSuffixColor", "disabledSuffixColor", "errorSuffixColor", "(JJJJJJJJJJLandroidx/compose/foundation/text/selection/TextSelectionColors;JJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getCursorColor-0d7_KjU", "()J", "J", "getDisabledContainerColor-0d7_KjU", "getDisabledIndicatorColor-0d7_KjU", "getDisabledLabelColor-0d7_KjU", "getDisabledLeadingIconColor-0d7_KjU", "getDisabledPlaceholderColor-0d7_KjU", "getDisabledPrefixColor-0d7_KjU", "getDisabledSuffixColor-0d7_KjU", "getDisabledSupportingTextColor-0d7_KjU", "getDisabledTextColor-0d7_KjU", "getDisabledTrailingIconColor-0d7_KjU", "getErrorContainerColor-0d7_KjU", "getErrorCursorColor-0d7_KjU", "getErrorIndicatorColor-0d7_KjU", "getErrorLabelColor-0d7_KjU", "getErrorLeadingIconColor-0d7_KjU", "getErrorPlaceholderColor-0d7_KjU", "getErrorPrefixColor-0d7_KjU", "getErrorSuffixColor-0d7_KjU", "getErrorSupportingTextColor-0d7_KjU", "getErrorTextColor-0d7_KjU", "getErrorTrailingIconColor-0d7_KjU", "getFocusedContainerColor-0d7_KjU", "getFocusedIndicatorColor-0d7_KjU", "getFocusedLabelColor-0d7_KjU", "getFocusedLeadingIconColor-0d7_KjU", "getFocusedPlaceholderColor-0d7_KjU", "getFocusedPrefixColor-0d7_KjU", "getFocusedSuffixColor-0d7_KjU", "getFocusedSupportingTextColor-0d7_KjU", "getFocusedTextColor-0d7_KjU", "getFocusedTrailingIconColor-0d7_KjU", "selectionColors", "getSelectionColors", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/text/selection/TextSelectionColors;", "getTextSelectionColors", "()Landroidx/compose/foundation/text/selection/TextSelectionColors;", "getUnfocusedContainerColor-0d7_KjU", "getUnfocusedIndicatorColor-0d7_KjU", "getUnfocusedLabelColor-0d7_KjU", "getUnfocusedLeadingIconColor-0d7_KjU", "getUnfocusedPlaceholderColor-0d7_KjU", "getUnfocusedPrefixColor-0d7_KjU", "getUnfocusedSuffixColor-0d7_KjU", "getUnfocusedSupportingTextColor-0d7_KjU", "getUnfocusedTextColor-0d7_KjU", "getUnfocusedTrailingIconColor-0d7_KjU", "containerColor", "Landroidx/compose/runtime/State;", "enabled", "", "isError", "interactionSource", "Landroidx/compose/foundation/interaction/InteractionSource;", "containerColor$material3_release", "(ZZLandroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "copy", "copy-ejIjP34", "(JJJJJJJJJJLandroidx/compose/foundation/text/selection/TextSelectionColors;JJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJ)Landroidx/compose/material3/TextFieldColors;", "cursorColor$material3_release", "(ZLandroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "equals", "other", "hashCode", "", "indicatorColor", "indicatorColor$material3_release", "labelColor", "labelColor$material3_release", "leadingIconColor", "leadingIconColor$material3_release", "placeholderColor", "placeholderColor$material3_release", "prefixColor", "prefixColor$material3_release", "suffixColor", "suffixColor$material3_release", "supportingTextColor", "supportingTextColor$material3_release", "textColor", "textColor$material3_release", "trailingIconColor", "trailingIconColor$material3_release", "takeOrElse", "block", "Lkotlin/Function0;", "takeOrElse$material3_release", "material3_release", "focused"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TextFieldColors {
    final long ArtificialStackFrames;
    final long ColorUtils;
    final long ColorUtilsCompanion;
    final long CoroutineDebuggingKt;
    final long FlutterError;
    final long ICustomTabsCallback;
    final long ICustomTabsCallbackDefault;
    final TextSelectionColors ICustomTabsCallbackStub;
    final long ICustomTabsCallbackStubProxy;
    final long ICustomTabsCallback_Parcel;
    final long ICustomTabsService;
    final long ICustomTabsServiceDefault;
    final long ICustomTabsServiceStub;
    final long ICustomTabsServiceStubProxy;
    final long ICustomTabsService_Parcel;
    final long IEngagementSignalsCallback;
    final long IEngagementSignalsCallbackDefault;
    final long IEngagementSignalsCallbackStub;
    final long IEngagementSignalsCallbackStubProxy;
    final long IEngagementSignalsCallback_Parcel;
    private final long IPostMessageService;
    private final long IPostMessageServiceDefault;
    private final long IPostMessageServiceStub;
    private final long IPostMessageServiceStubProxy;
    private final long IPostMessageService_Parcel;
    private final long ITrustedWebActivityCallback;
    private final long ITrustedWebActivityCallbackDefault;
    private final long ITrustedWebActivityCallbackStub;
    private final long ITrustedWebActivityCallbackStubProxy;
    private final long ITrustedWebActivityCallback_Parcel;
    final long IsEnabledMessage;
    final long IsEnabledMessageCompanion;
    final long Messages_gKt;
    final long ToggleMessage;
    final long ToggleMessageCompanion;
    final long WakelockPlusApi;
    final long WakelockPlusApiCodec;
    final long WakelockPlusApiCompanion;
    final long WakelockPlusApiCompanionExternalSyntheticLambda0;
    final long WakelockPlusApiCompanionExternalSyntheticLambda1;
    final long WakelockPlusApiCompanioncodec2;
    final long _BOUNDARY;
    final long _CREATION;

    private TextFieldColors(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, TextSelectionColors textSelectionColors, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42) {
        this.ITrustedWebActivityCallback_Parcel = j;
        this.ITrustedWebActivityCallbackStub = j2;
        this.ITrustedWebActivityCallback = j3;
        this.ITrustedWebActivityCallbackDefault = j4;
        this.IPostMessageServiceStub = j5;
        this.ITrustedWebActivityCallbackStubProxy = j6;
        this.IPostMessageService = j7;
        this.IPostMessageService_Parcel = j8;
        this.IPostMessageServiceDefault = j9;
        this.IPostMessageServiceStubProxy = j10;
        this.ICustomTabsCallbackStub = textSelectionColors;
        this.ICustomTabsCallback = j11;
        this.IEngagementSignalsCallbackDefault = j12;
        this.IsEnabledMessageCompanion = j13;
        this.WakelockPlusApiCompanion = j14;
        this._CREATION = j15;
        this.ICustomTabsService_Parcel = j16;
        this.ColorUtilsCompanion = j17;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = j18;
        this.ICustomTabsServiceDefault = j19;
        this.IEngagementSignalsCallbackStubProxy = j20;
        this.WakelockPlusApi = j21;
        this.ICustomTabsCallbackDefault = j22;
        this._BOUNDARY = j23;
        this.ICustomTabsServiceStubProxy = j24;
        this.ColorUtils = j25;
        this.ToggleMessage = j26;
        this.CoroutineDebuggingKt = j27;
        this.ICustomTabsServiceStub = j28;
        this.FlutterError = j29;
        this.WakelockPlusApiCodec = j30;
        this.ICustomTabsCallback_Parcel = j31;
        this.IEngagementSignalsCallbackStub = j32;
        this.Messages_gKt = j33;
        this.WakelockPlusApiCompanioncodec2 = j34;
        this.ICustomTabsService = j35;
        this.IEngagementSignalsCallback = j36;
        this.IsEnabledMessage = j37;
        this.ArtificialStackFrames = j38;
        this.ICustomTabsCallbackStubProxy = j39;
        this.IEngagementSignalsCallback_Parcel = j40;
        this.ToggleMessageCompanion = j41;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = j42;
    }

    public final State<Color> IsEnabledMessageCompanion(boolean z, boolean z2, InteractionSource interactionSource, Composer composer, int i) {
        long j;
        composer.IsEnabledMessage(-1921164569);
        State<Boolean> stateColorUtils = FocusInteractionKt.ColorUtils(interactionSource, composer, (i >> 6) & 14);
        if (!z) {
            j = this.IPostMessageService;
        } else if (z2) {
            j = this.IPostMessageService_Parcel;
        } else {
            j = stateColorUtils.getIsEnabledMessage().booleanValue() ? this.IPostMessageServiceStub : this.ITrustedWebActivityCallbackStubProxy;
        }
        State<Color> stateColorUtilsCompanion = SingleValueAnimationKt.ColorUtilsCompanion(j, AnimationSpecKt.ColorUtilsCompanion(ServerConfiguration.DEFAULT_MAX_BEACON_SIZE_KB_SAAS, 0, (Easing) null, 6), null, composer, 48, 12);
        composer.Messages_gKt();
        return stateColorUtilsCompanion;
    }

    public final State<Color> IsEnabledMessage(boolean z, boolean z2, InteractionSource interactionSource, Composer composer, int i) {
        long j;
        composer.IsEnabledMessage(68412911);
        State<Boolean> stateColorUtils = FocusInteractionKt.ColorUtils(interactionSource, composer, (i >> 6) & 14);
        if (!z) {
            j = this.ITrustedWebActivityCallback;
        } else if (z2) {
            j = this.ITrustedWebActivityCallbackDefault;
        } else {
            j = stateColorUtils.getIsEnabledMessage().booleanValue() ? this.ITrustedWebActivityCallback_Parcel : this.ITrustedWebActivityCallbackStub;
        }
        State<Color> stateIsEnabledMessageCompanion = SnapshotStateKt.IsEnabledMessageCompanion(Color.ColorUtilsCompanion(j), composer, 0);
        composer.Messages_gKt();
        return stateIsEnabledMessageCompanion;
    }

    public final State<Color> IsEnabledMessageCompanion(boolean z, Composer composer) {
        composer.IsEnabledMessage(-1885422187);
        State<Color> stateIsEnabledMessageCompanion = SnapshotStateKt.IsEnabledMessageCompanion(Color.ColorUtilsCompanion(z ? this.IPostMessageServiceStubProxy : this.IPostMessageServiceDefault), composer, 0);
        composer.Messages_gKt();
        return stateIsEnabledMessageCompanion;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !(other instanceof TextFieldColors)) {
            return false;
        }
        TextFieldColors textFieldColors = (TextFieldColors) other;
        return Color.ColorUtils(this.ITrustedWebActivityCallback_Parcel, textFieldColors.ITrustedWebActivityCallback_Parcel) && Color.ColorUtils(this.ITrustedWebActivityCallbackStub, textFieldColors.ITrustedWebActivityCallbackStub) && Color.ColorUtils(this.ITrustedWebActivityCallback, textFieldColors.ITrustedWebActivityCallback) && Color.ColorUtils(this.ITrustedWebActivityCallbackDefault, textFieldColors.ITrustedWebActivityCallbackDefault) && Color.ColorUtils(this.IPostMessageServiceStub, textFieldColors.IPostMessageServiceStub) && Color.ColorUtils(this.ITrustedWebActivityCallbackStubProxy, textFieldColors.ITrustedWebActivityCallbackStubProxy) && Color.ColorUtils(this.IPostMessageService, textFieldColors.IPostMessageService) && Color.ColorUtils(this.IPostMessageService_Parcel, textFieldColors.IPostMessageService_Parcel) && Color.ColorUtils(this.IPostMessageServiceDefault, textFieldColors.IPostMessageServiceDefault) && Color.ColorUtils(this.IPostMessageServiceStubProxy, textFieldColors.IPostMessageServiceStubProxy) && Intrinsics.areEqual(this.ICustomTabsCallbackStub, textFieldColors.ICustomTabsCallbackStub) && Color.ColorUtils(this.ICustomTabsCallback, textFieldColors.ICustomTabsCallback) && Color.ColorUtils(this.IEngagementSignalsCallbackDefault, textFieldColors.IEngagementSignalsCallbackDefault) && Color.ColorUtils(this.IsEnabledMessageCompanion, textFieldColors.IsEnabledMessageCompanion) && Color.ColorUtils(this.WakelockPlusApiCompanion, textFieldColors.WakelockPlusApiCompanion) && Color.ColorUtils(this._CREATION, textFieldColors._CREATION) && Color.ColorUtils(this.ICustomTabsService_Parcel, textFieldColors.ICustomTabsService_Parcel) && Color.ColorUtils(this.ColorUtilsCompanion, textFieldColors.ColorUtilsCompanion) && Color.ColorUtils(this.WakelockPlusApiCompanionExternalSyntheticLambda1, textFieldColors.WakelockPlusApiCompanionExternalSyntheticLambda1) && Color.ColorUtils(this.ICustomTabsServiceDefault, textFieldColors.ICustomTabsServiceDefault) && Color.ColorUtils(this.IEngagementSignalsCallbackStubProxy, textFieldColors.IEngagementSignalsCallbackStubProxy) && Color.ColorUtils(this.WakelockPlusApi, textFieldColors.WakelockPlusApi) && Color.ColorUtils(this.ICustomTabsCallbackDefault, textFieldColors.ICustomTabsCallbackDefault) && Color.ColorUtils(this._BOUNDARY, textFieldColors._BOUNDARY) && Color.ColorUtils(this.ICustomTabsServiceStubProxy, textFieldColors.ICustomTabsServiceStubProxy) && Color.ColorUtils(this.ColorUtils, textFieldColors.ColorUtils) && Color.ColorUtils(this.ToggleMessage, textFieldColors.ToggleMessage) && Color.ColorUtils(this.CoroutineDebuggingKt, textFieldColors.CoroutineDebuggingKt) && Color.ColorUtils(this.ICustomTabsServiceStub, textFieldColors.ICustomTabsServiceStub) && Color.ColorUtils(this.FlutterError, textFieldColors.FlutterError) && Color.ColorUtils(this.WakelockPlusApiCodec, textFieldColors.WakelockPlusApiCodec) && Color.ColorUtils(this.ICustomTabsCallback_Parcel, textFieldColors.ICustomTabsCallback_Parcel) && Color.ColorUtils(this.IEngagementSignalsCallbackStub, textFieldColors.IEngagementSignalsCallbackStub) && Color.ColorUtils(this.Messages_gKt, textFieldColors.Messages_gKt) && Color.ColorUtils(this.WakelockPlusApiCompanioncodec2, textFieldColors.WakelockPlusApiCompanioncodec2) && Color.ColorUtils(this.ICustomTabsService, textFieldColors.ICustomTabsService) && Color.ColorUtils(this.IEngagementSignalsCallback, textFieldColors.IEngagementSignalsCallback) && Color.ColorUtils(this.IsEnabledMessage, textFieldColors.IsEnabledMessage) && Color.ColorUtils(this.ArtificialStackFrames, textFieldColors.ArtificialStackFrames) && Color.ColorUtils(this.ICustomTabsCallbackStubProxy, textFieldColors.ICustomTabsCallbackStubProxy) && Color.ColorUtils(this.IEngagementSignalsCallback_Parcel, textFieldColors.IEngagementSignalsCallback_Parcel) && Color.ColorUtils(this.ToggleMessageCompanion, textFieldColors.ToggleMessageCompanion) && Color.ColorUtils(this.WakelockPlusApiCompanionExternalSyntheticLambda0, textFieldColors.WakelockPlusApiCompanionExternalSyntheticLambda0);
    }

    public final int hashCode() {
        int iWakelockPlusApiCompanionExternalSyntheticLambda0 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ITrustedWebActivityCallback_Parcel);
        int iWakelockPlusApiCompanionExternalSyntheticLambda02 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ITrustedWebActivityCallbackStub);
        int iWakelockPlusApiCompanionExternalSyntheticLambda03 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ITrustedWebActivityCallback);
        int iWakelockPlusApiCompanionExternalSyntheticLambda04 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ITrustedWebActivityCallbackDefault);
        int iWakelockPlusApiCompanionExternalSyntheticLambda05 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.IPostMessageServiceStub);
        int iWakelockPlusApiCompanionExternalSyntheticLambda06 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ITrustedWebActivityCallbackStubProxy);
        int iWakelockPlusApiCompanionExternalSyntheticLambda07 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.IPostMessageService);
        int iWakelockPlusApiCompanionExternalSyntheticLambda08 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.IPostMessageService_Parcel);
        int iWakelockPlusApiCompanionExternalSyntheticLambda09 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.IPostMessageServiceDefault);
        int iWakelockPlusApiCompanionExternalSyntheticLambda010 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.IPostMessageServiceStubProxy);
        int iHashCode = this.ICustomTabsCallbackStub.hashCode();
        int iWakelockPlusApiCompanionExternalSyntheticLambda011 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ICustomTabsCallback);
        int iWakelockPlusApiCompanionExternalSyntheticLambda012 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.IEngagementSignalsCallbackDefault);
        int iWakelockPlusApiCompanionExternalSyntheticLambda013 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.IsEnabledMessageCompanion);
        int iWakelockPlusApiCompanionExternalSyntheticLambda014 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.WakelockPlusApiCompanion);
        int iWakelockPlusApiCompanionExternalSyntheticLambda015 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this._CREATION);
        int iWakelockPlusApiCompanionExternalSyntheticLambda016 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ICustomTabsService_Parcel);
        int iWakelockPlusApiCompanionExternalSyntheticLambda017 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ColorUtilsCompanion);
        int iWakelockPlusApiCompanionExternalSyntheticLambda018 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        int iWakelockPlusApiCompanionExternalSyntheticLambda019 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ICustomTabsServiceDefault);
        int iWakelockPlusApiCompanionExternalSyntheticLambda020 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.IEngagementSignalsCallbackStubProxy);
        int iWakelockPlusApiCompanionExternalSyntheticLambda021 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.WakelockPlusApi);
        int iWakelockPlusApiCompanionExternalSyntheticLambda022 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ICustomTabsCallbackDefault);
        int iWakelockPlusApiCompanionExternalSyntheticLambda023 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this._BOUNDARY);
        int iWakelockPlusApiCompanionExternalSyntheticLambda024 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ICustomTabsServiceStubProxy);
        int iWakelockPlusApiCompanionExternalSyntheticLambda025 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ColorUtils);
        int iWakelockPlusApiCompanionExternalSyntheticLambda026 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ToggleMessage);
        int iWakelockPlusApiCompanionExternalSyntheticLambda027 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.CoroutineDebuggingKt);
        int iWakelockPlusApiCompanionExternalSyntheticLambda028 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ICustomTabsServiceStub);
        int iWakelockPlusApiCompanionExternalSyntheticLambda029 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.FlutterError);
        int iWakelockPlusApiCompanionExternalSyntheticLambda030 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.WakelockPlusApiCodec);
        int iWakelockPlusApiCompanionExternalSyntheticLambda031 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ICustomTabsCallback_Parcel);
        int iWakelockPlusApiCompanionExternalSyntheticLambda032 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.IEngagementSignalsCallbackStub);
        int iWakelockPlusApiCompanionExternalSyntheticLambda033 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.Messages_gKt);
        int iWakelockPlusApiCompanionExternalSyntheticLambda034 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.WakelockPlusApiCompanioncodec2);
        int iWakelockPlusApiCompanionExternalSyntheticLambda035 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ICustomTabsService);
        int iWakelockPlusApiCompanionExternalSyntheticLambda036 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.IEngagementSignalsCallback);
        int iWakelockPlusApiCompanionExternalSyntheticLambda037 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.IsEnabledMessage);
        int iWakelockPlusApiCompanionExternalSyntheticLambda038 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ArtificialStackFrames);
        int iWakelockPlusApiCompanionExternalSyntheticLambda039 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ICustomTabsCallbackStubProxy);
        int iWakelockPlusApiCompanionExternalSyntheticLambda040 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.IEngagementSignalsCallback_Parcel);
        return (((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((iWakelockPlusApiCompanionExternalSyntheticLambda0 * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda02) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda03) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda04) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda05) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda06) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda07) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda08) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda09) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda010) * 31) + iHashCode) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda011) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda012) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda013) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda014) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda015) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda016) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda017) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda018) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda019) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda020) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda021) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda022) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda023) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda024) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda025) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda026) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda027) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda028) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda029) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda030) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda031) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda032) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda033) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda034) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda035) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda036) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda037) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda038) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda039) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda040) * 31) + Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ToggleMessageCompanion)) * 31) + Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
    }

    public final TextFieldColors ColorUtilsCompanion(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, TextSelectionColors textSelectionColors, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42) {
        Color.Companion companion = Color.INSTANCE;
        long j43 = j == Color.Companion.FlutterError() ? this.ITrustedWebActivityCallback_Parcel : j;
        Color.Companion companion2 = Color.INSTANCE;
        long j44 = j2 == Color.Companion.FlutterError() ? this.ITrustedWebActivityCallbackStub : j2;
        Color.Companion companion3 = Color.INSTANCE;
        long j45 = j3 == Color.Companion.FlutterError() ? this.ITrustedWebActivityCallback : j3;
        Color.Companion companion4 = Color.INSTANCE;
        long j46 = j4 == Color.Companion.FlutterError() ? this.ITrustedWebActivityCallbackDefault : j4;
        Color.Companion companion5 = Color.INSTANCE;
        long j47 = j5 == Color.Companion.FlutterError() ? this.IPostMessageServiceStub : j5;
        Color.Companion companion6 = Color.INSTANCE;
        long j48 = j6 == Color.Companion.FlutterError() ? this.ITrustedWebActivityCallbackStubProxy : j6;
        Color.Companion companion7 = Color.INSTANCE;
        long j49 = j7 == Color.Companion.FlutterError() ? this.IPostMessageService : j7;
        Color.Companion companion8 = Color.INSTANCE;
        long j50 = j8 == Color.Companion.FlutterError() ? this.IPostMessageService_Parcel : j8;
        Color.Companion companion9 = Color.INSTANCE;
        long j51 = j9 == Color.Companion.FlutterError() ? this.IPostMessageServiceDefault : j9;
        Color.Companion companion10 = Color.INSTANCE;
        long j52 = j10 == Color.Companion.FlutterError() ? this.IPostMessageServiceStubProxy : j10;
        TextSelectionColors textSelectionColorsInvoke = textSelectionColors == null ? new Function0<TextSelectionColors>() { // from class: androidx.compose.material3.TextFieldColors$copy$11
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
            public final TextSelectionColors invoke() {
                return this.FlutterError.ICustomTabsCallbackStub;
            }

            {
                super(0);
            }
        }.invoke() : textSelectionColors;
        Color.Companion companion11 = Color.INSTANCE;
        long j53 = j11 == Color.Companion.FlutterError() ? this.ICustomTabsCallback : j11;
        Color.Companion companion12 = Color.INSTANCE;
        long j54 = j12 == Color.Companion.FlutterError() ? this.IEngagementSignalsCallbackDefault : j12;
        Color.Companion companion13 = Color.INSTANCE;
        long j55 = j13 == Color.Companion.FlutterError() ? this.IsEnabledMessageCompanion : j13;
        Color.Companion companion14 = Color.INSTANCE;
        long j56 = j14 == Color.Companion.FlutterError() ? this.WakelockPlusApiCompanion : j14;
        Color.Companion companion15 = Color.INSTANCE;
        long j57 = j15 == Color.Companion.FlutterError() ? this._CREATION : j15;
        Color.Companion companion16 = Color.INSTANCE;
        long j58 = j16 == Color.Companion.FlutterError() ? this.ICustomTabsService_Parcel : j16;
        Color.Companion companion17 = Color.INSTANCE;
        long j59 = j17 == Color.Companion.FlutterError() ? this.ColorUtilsCompanion : j17;
        Color.Companion companion18 = Color.INSTANCE;
        long j60 = j18 == Color.Companion.FlutterError() ? this.WakelockPlusApiCompanionExternalSyntheticLambda1 : j18;
        Color.Companion companion19 = Color.INSTANCE;
        long j61 = j19 == Color.Companion.FlutterError() ? this.ICustomTabsServiceDefault : j19;
        Color.Companion companion20 = Color.INSTANCE;
        long j62 = j20 == Color.Companion.FlutterError() ? this.IEngagementSignalsCallbackStubProxy : j20;
        Color.Companion companion21 = Color.INSTANCE;
        long j63 = j21 == Color.Companion.FlutterError() ? this.WakelockPlusApi : j21;
        Color.Companion companion22 = Color.INSTANCE;
        long j64 = j22 == Color.Companion.FlutterError() ? this.ICustomTabsCallbackDefault : j22;
        Color.Companion companion23 = Color.INSTANCE;
        long j65 = j23 == Color.Companion.FlutterError() ? this._BOUNDARY : j23;
        Color.Companion companion24 = Color.INSTANCE;
        long j66 = j24 == Color.Companion.FlutterError() ? this.ICustomTabsServiceStubProxy : j24;
        Color.Companion companion25 = Color.INSTANCE;
        long j67 = j25 == Color.Companion.FlutterError() ? this.ColorUtils : j25;
        Color.Companion companion26 = Color.INSTANCE;
        long j68 = j26 == Color.Companion.FlutterError() ? this.ToggleMessage : j26;
        Color.Companion companion27 = Color.INSTANCE;
        long j69 = j27 == Color.Companion.FlutterError() ? this.CoroutineDebuggingKt : j27;
        Color.Companion companion28 = Color.INSTANCE;
        long j70 = j28 == Color.Companion.FlutterError() ? this.ICustomTabsServiceStub : j28;
        Color.Companion companion29 = Color.INSTANCE;
        long j71 = j29 == Color.Companion.FlutterError() ? this.FlutterError : j29;
        Color.Companion companion30 = Color.INSTANCE;
        long j72 = j30 == Color.Companion.FlutterError() ? this.WakelockPlusApiCodec : j30;
        Color.Companion companion31 = Color.INSTANCE;
        long j73 = j31 == Color.Companion.FlutterError() ? this.ICustomTabsCallback_Parcel : j31;
        Color.Companion companion32 = Color.INSTANCE;
        long j74 = j32 == Color.Companion.FlutterError() ? this.IEngagementSignalsCallbackStub : j32;
        Color.Companion companion33 = Color.INSTANCE;
        long j75 = j33 == Color.Companion.FlutterError() ? this.Messages_gKt : j33;
        Color.Companion companion34 = Color.INSTANCE;
        long j76 = j34 == Color.Companion.FlutterError() ? this.WakelockPlusApiCompanioncodec2 : j34;
        Color.Companion companion35 = Color.INSTANCE;
        long j77 = j35 == Color.Companion.FlutterError() ? this.ICustomTabsService : j35;
        Color.Companion companion36 = Color.INSTANCE;
        long j78 = j36 == Color.Companion.FlutterError() ? this.IEngagementSignalsCallback : j36;
        Color.Companion companion37 = Color.INSTANCE;
        long j79 = j37 == Color.Companion.FlutterError() ? this.IsEnabledMessage : j37;
        Color.Companion companion38 = Color.INSTANCE;
        long j80 = j38 == Color.Companion.FlutterError() ? this.ArtificialStackFrames : j38;
        Color.Companion companion39 = Color.INSTANCE;
        long j81 = j39 == Color.Companion.FlutterError() ? this.ICustomTabsCallbackStubProxy : j39;
        Color.Companion companion40 = Color.INSTANCE;
        long j82 = j40 == Color.Companion.FlutterError() ? this.IEngagementSignalsCallback_Parcel : j40;
        Color.Companion companion41 = Color.INSTANCE;
        long j83 = j41 == Color.Companion.FlutterError() ? this.ToggleMessageCompanion : j41;
        Color.Companion companion42 = Color.INSTANCE;
        return new TextFieldColors(j43, j44, j45, j46, j47, j48, j49, j50, j51, j52, textSelectionColorsInvoke, j53, j54, j55, j56, j57, j58, j59, j60, j61, j62, j63, j64, j65, j66, j67, j68, j69, j70, j71, j72, j73, j74, j75, j76, j77, j78, j79, j80, j81, j82, j83, j42 == Color.Companion.FlutterError() ? this.WakelockPlusApiCompanionExternalSyntheticLambda0 : j42, null);
    }

    public /* synthetic */ TextFieldColors(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, TextSelectionColors textSelectionColors, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, j3, j4, j5, j6, j7, j8, j9, j10, textSelectionColors, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, j22, j23, j24, j25, j26, j27, j28, j29, j30, j31, j32, j33, j34, j35, j36, j37, j38, j39, j40, j41, j42);
    }
}
