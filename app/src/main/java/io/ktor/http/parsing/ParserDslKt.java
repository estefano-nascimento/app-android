package io.ktor.http.parsing;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\f\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\b\u0010\u0007\u001a\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\t\u0010\u0007\u001a.\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f2\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\rH\u0000¢\u0006\u0004\b\t\u0010\u0010\u001a\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\u0004\u001a,\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u0013\"\n\b\u0000\u0010\u0012\u0018\u0001*\u00020\u0011*\b\u0012\u0004\u0012\u00020\u00020\u0013H\u0080\b¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001b\u0010\u0017\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001c\u0010\u0019\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0080\u0004¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001c\u0010\u0019\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0080\u0004¢\u0006\u0004\b\u0019\u0010\u0018\u001a\u001c\u0010\u0019\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0002H\u0080\u0004¢\u0006\u0004\b\u0019\u0010\u001b\u001a\u001c\u0010\u001c\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0080\u0004¢\u0006\u0004\b\u001c\u0010\u001a\u001a\u001c\u0010\u001c\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0080\u0004¢\u0006\u0004\b\u001c\u0010\u0018\u001a\u001c\u0010\u001c\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0002H\u0080\u0004¢\u0006\u0004\b\u001c\u0010\u001b\u001a\u001c\u0010\u001f\u001a\u00020\u0002*\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001dH\u0080\u0004¢\u0006\u0004\b\u001f\u0010 "}, d2 = {"", "value", "Lio/ktor/http/parsing/Grammar;", "anyOf", "(Ljava/lang/String;)Lio/ktor/http/parsing/Grammar;", "grammar", "atLeastOne", "(Lio/ktor/http/parsing/Grammar;)Lio/ktor/http/parsing/Grammar;", "many", "maybe", "Lkotlin/Function1;", "Lio/ktor/http/parsing/GrammarBuilder;", "", "Lkotlin/ExtensionFunctionType;", "block", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function0;", "Lio/ktor/http/parsing/ComplexGrammar;", "T", "", "flatten", "(Ljava/util/List;)Ljava/util/List;", "name", "named", "(Lio/ktor/http/parsing/Grammar;Ljava/lang/String;)Lio/ktor/http/parsing/Grammar;", "or", "(Lio/ktor/http/parsing/Grammar;Lio/ktor/http/parsing/Grammar;)Lio/ktor/http/parsing/Grammar;", "(Ljava/lang/String;Lio/ktor/http/parsing/Grammar;)Lio/ktor/http/parsing/Grammar;", "then", "", "other", "to", "(CC)Lio/ktor/http/parsing/Grammar;"}, k = 2, mv = {1, 4, 1})
public final class ParserDslKt {
    public static final Grammar maybe(Grammar grammar) {
        Intrinsics.checkNotNullParameter(grammar, "");
        return new MaybeGrammar(grammar);
    }

    public static final Grammar maybe(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        return new MaybeGrammar(new StringGrammar(str));
    }

    public static final Function0<Grammar> maybe(final Function1<? super GrammarBuilder, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        return new Function0<Grammar>() { // from class: io.ktor.http.parsing.ParserDslKt.maybe.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Grammar invoke() {
                GrammarBuilder grammarBuilder = new GrammarBuilder();
                function1.invoke(grammarBuilder);
                return ParserDslKt.maybe(grammarBuilder.build());
            }

            {
                super(0);
            }
        };
    }

    public static final Grammar then(String str, Grammar grammar) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(grammar, "");
        return then(new StringGrammar(str), grammar);
    }

    public static final Grammar then(Grammar grammar, Grammar grammar2) {
        Intrinsics.checkNotNullParameter(grammar, "");
        Intrinsics.checkNotNullParameter(grammar2, "");
        return new SequenceGrammar(CollectionsKt.listOf((Object[]) new Grammar[]{grammar, grammar2}));
    }

    public static final Grammar then(Grammar grammar, String str) {
        Intrinsics.checkNotNullParameter(grammar, "");
        Intrinsics.checkNotNullParameter(str, "");
        return then(grammar, new StringGrammar(str));
    }

    public static final Grammar or(Grammar grammar, Grammar grammar2) {
        Intrinsics.checkNotNullParameter(grammar, "");
        Intrinsics.checkNotNullParameter(grammar2, "");
        return new OrGrammar(CollectionsKt.listOf((Object[]) new Grammar[]{grammar, grammar2}));
    }

    public static final Grammar or(Grammar grammar, String str) {
        Intrinsics.checkNotNullParameter(grammar, "");
        Intrinsics.checkNotNullParameter(str, "");
        return or(grammar, new StringGrammar(str));
    }

    public static final Grammar or(String str, Grammar grammar) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(grammar, "");
        return or(new StringGrammar(str), grammar);
    }

    public static final Grammar many(Grammar grammar) {
        Intrinsics.checkNotNullParameter(grammar, "");
        return new ManyGrammar(grammar);
    }

    public static final Grammar atLeastOne(Grammar grammar) {
        Intrinsics.checkNotNullParameter(grammar, "");
        return new AtLeastOne(grammar);
    }

    public static final Grammar named(Grammar grammar, String str) {
        Intrinsics.checkNotNullParameter(grammar, "");
        Intrinsics.checkNotNullParameter(str, "");
        return new NamedGrammar(str, grammar);
    }

    public static final Grammar anyOf(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        return new AnyOfGrammar(str);
    }

    public static final Grammar to(char c, char c2) {
        return new RangeGrammar(c, c2);
    }

    public static final /* synthetic */ <T extends ComplexGrammar> List<Grammar> flatten(List<? extends Grammar> list) {
        Intrinsics.checkNotNullParameter(list, "");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Intrinsics.reifiedOperationMarker(3, "T");
            if (obj instanceof ComplexGrammar) {
                CollectionsKt.addAll(arrayList, ((ComplexGrammar) obj).getGrammars());
            } else {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
