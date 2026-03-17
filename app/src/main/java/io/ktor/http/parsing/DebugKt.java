package io.ktor.http.parsing;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001d\u0010\b\u001a\u00020\u0004*\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\b\u0010\t"}, d2 = {"", "offset", "", "node", "", "printlnWithOffset", "(ILjava/lang/Object;)V", "Lio/ktor/http/parsing/Grammar;", "printDebug", "(Lio/ktor/http/parsing/Grammar;I)V"}, k = 2, mv = {1, 4, 1})
public final class DebugKt {
    public static /* synthetic */ void printDebug$default(Grammar grammar, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        printDebug(grammar, i);
    }

    public static final void printDebug(Grammar grammar, int i) {
        while (true) {
            Intrinsics.checkNotNullParameter(grammar, "");
            if (grammar instanceof StringGrammar) {
                StringBuilder sb = new StringBuilder("STRING[");
                sb.append(Regex.INSTANCE.escape(((StringGrammar) grammar).getValue()));
                sb.append(']');
                printlnWithOffset(i, sb.toString());
                return;
            }
            if (grammar instanceof RawGrammar) {
                StringBuilder sb2 = new StringBuilder("STRING[");
                sb2.append(((RawGrammar) grammar).getValue());
                sb2.append(']');
                printlnWithOffset(i, sb2.toString());
                return;
            }
            if (grammar instanceof NamedGrammar) {
                StringBuilder sb3 = new StringBuilder("NAMED[");
                NamedGrammar namedGrammar = (NamedGrammar) grammar;
                sb3.append(namedGrammar.getName());
                sb3.append(']');
                printlnWithOffset(i, sb3.toString());
                grammar = namedGrammar.getGrammar();
            } else {
                if (grammar instanceof SequenceGrammar) {
                    printlnWithOffset(i, "SEQUENCE");
                    Iterator<T> it = ((SequenceGrammar) grammar).getGrammars().iterator();
                    while (it.hasNext()) {
                        printDebug((Grammar) it.next(), i + 2);
                    }
                    return;
                }
                if (grammar instanceof OrGrammar) {
                    printlnWithOffset(i, "OR");
                    Iterator<T> it2 = ((OrGrammar) grammar).getGrammars().iterator();
                    while (it2.hasNext()) {
                        printDebug((Grammar) it2.next(), i + 2);
                    }
                    return;
                }
                if (grammar instanceof MaybeGrammar) {
                    printlnWithOffset(i, "MAYBE");
                    grammar = ((MaybeGrammar) grammar).getGrammar();
                } else if (grammar instanceof ManyGrammar) {
                    printlnWithOffset(i, "MANY");
                    grammar = ((ManyGrammar) grammar).getGrammar();
                } else {
                    if (grammar instanceof AtLeastOne) {
                        printlnWithOffset(i, "MANY_NOT_EMPTY");
                        printDebug(((AtLeastOne) grammar).getGrammar(), i + 2);
                        return;
                    }
                    if (grammar instanceof AnyOfGrammar) {
                        StringBuilder sb4 = new StringBuilder("ANY_OF[");
                        sb4.append(Regex.INSTANCE.escape(((AnyOfGrammar) grammar).getValue()));
                        sb4.append(']');
                        printlnWithOffset(i, sb4.toString());
                        return;
                    }
                    if (!(grammar instanceof RangeGrammar)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    StringBuilder sb5 = new StringBuilder("RANGE[");
                    RangeGrammar rangeGrammar = (RangeGrammar) grammar;
                    sb5.append(rangeGrammar.getFrom());
                    sb5.append('-');
                    sb5.append(rangeGrammar.getTo());
                    sb5.append(']');
                    printlnWithOffset(i, sb5.toString());
                    return;
                }
            }
            i += 2;
        }
    }

    private static final void printlnWithOffset(int i, Object obj) {
        StringBuilder sb = new StringBuilder();
        sb.append(StringsKt.repeat(" ", i));
        sb.append(i / 2);
        sb.append(": ");
        sb.append(obj);
        System.out.println((Object) sb.toString());
    }
}
