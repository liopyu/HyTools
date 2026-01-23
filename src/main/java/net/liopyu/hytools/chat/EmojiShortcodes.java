package net.liopyu.hytools.chat;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class EmojiShortcodes {
    private static final Pattern TOKEN = Pattern.compile(":(?<name>[A-Za-z0-9_+\\-]+):");
    private static final Map<String, String> MAP = build();

    private EmojiShortcodes() {
    }

    public static String replace(String input) {
        if (input == null || input.isEmpty()) return input;

        Matcher m = TOKEN.matcher(input);
        StringBuffer sb = new StringBuffer(input.length());

        while (m.find()) {
            String key = m.group("name").toLowerCase();
            String repl = MAP.get(key);
            if (repl == null) {
                m.appendReplacement(sb, Matcher.quoteReplacement(m.group(0)));
            } else {
                m.appendReplacement(sb, Matcher.quoteReplacement(repl));
            }
        }

        m.appendTail(sb);
        return sb.toString();
    }

    private static Map<String, String> build() {
        Map<String, String> m = new HashMap<>();

        m.put("shrug", "¯\\_(ツ)_/¯");
        m.put("tableflip", "(╯°□°）╯︵ ┻━┻");
        m.put("unflip", "┬─┬ ノ( ゜-゜ノ)");
        m.put("lenny", "( ͡° ͜ʖ ͡°)");
        m.put("lennywink", "( ͡~ ͜ʖ ͡°)");
        m.put("leny", "( ͡° ͜ʖ ͡°)");
        m.put("disapprove", "ಠ_ಠ");
        m.put("approve", "ಠ‿ಠ");
        m.put("glare", "ಠ益ಠ");
        m.put("look", "ಠ_ಠ");
        m.put("oops", "o_O");
        m.put("huh", "O_o");
        m.put("confused", "o_O");
        m.put("wat", "O_o");
        m.put("lol", "LOL");
        m.put("rofl", "ROFL");
        m.put("lmao", "LMAO");
        m.put("yay", "\\o/");
        m.put("celebrate", "\\o/");
        m.put("party", "ヽ(•‿•)ノ");
        m.put("dance", "♪┏(・o･)┛♪");
        m.put("dancing", "♪┗(・o･)┓♪");
        m.put("happy", ":)");
        m.put("smile", ":)");
        m.put("grin", ":D");
        m.put("biggrin", ":-D");
        m.put("laugh", "xD");
        m.put("laugh2", "XD");
        m.put("hehe", "hehe");
        m.put("wink", ";)");
        m.put("wink2", ";-)");
        m.put("tongue", ":P");
        m.put("tongue2", ":-P");
        m.put("blep", ":p");
        m.put("kidding", ";P");
        m.put("kiss", ":*");
        m.put("kiss2", ":-*");
        m.put("blush", "^_^");
        m.put("shy", "^-^");
        m.put("cute", "(^_^)");
        m.put("angel", "O:)");
        m.put("angel2", "O:-)");
        m.put("devil", ">:)");
        m.put("devil2", ">:-)");
        m.put("sad", ":(");
        m.put("frown", ":(");
        m.put("cry", ":'(");
        m.put("cry2", "T_T");
        m.put("sob", "T_T");
        m.put("mad", ">:(");
        m.put("angry", ">:(");
        m.put("annoyed", "-_-");
        m.put("tired", "-_-");
        m.put("sleepy", "-_-'");
        m.put("bored", "-_-");
        m.put("meh", ":|");
        m.put("neutral", ":|");
        m.put("awkward", "o_o");
        m.put("surprised", ":O");
        m.put("shock", "D:");
        m.put("gasp", "D:");
        m.put("scared", "D:");
        m.put("panic", "D:");
        m.put("thinking", "(—_—)");
        m.put("ponder", "(ಠ_ಠ)");
        m.put("facepalm", "(－‸ლ)");
        m.put("sigh", "(；´д｀)");
        m.put("rip", "RIP");
        m.put("ok", "ok");
        m.put("yes", "yes");
        m.put("no", "no");
        m.put("thumbsup", "(y)");
        m.put("thumbsdown", "(n)");
        m.put("heart", "<3");
        m.put("brokenheart", "</3");

        return Collections.unmodifiableMap(m);
    }


}
