public class Main {
    public static void main(String[] args) {
        PluginEditor obj = new PluginEditor();
       System.out.println(obj.install("trim"));
        System.out.println(obj.install("upper"));
        System.out.println(obj.run("hi"));
        System.out.println(obj.installed());
        System.out.println(obj.pluginCount());

    }
}