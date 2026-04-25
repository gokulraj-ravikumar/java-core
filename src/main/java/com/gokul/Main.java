package com.gokul;

import com.gokul.exceptions.ExceptionAdvancedDemo;
import com.gokul.exceptions.ExceptionBasicDemo;
import com.gokul.functional.BuiltInFunctionalInterfacesDemo;
import com.gokul.functional.FunctionalBasicsDemo;
import com.gokul.functional.LambdaScopeAndCaptureDemo;
import com.gokul.functional.MethodReferencesDemo;
import com.gokul.generics.GenericsAdvancedDemo;
import com.gokul.generics.GenericsBasicDemo;
import com.gokul.streams.StreamsAggregationDemo;
import com.gokul.streams.StreamsBasicsDemo;
import com.gokul.streams.StreamsOperationsDemo;


public class Main {
    public static void main(String[] args) {
        if (args.length == 0) {
            printUsage();
            return;
        }

        String mode = args[0].toLowerCase();

        switch (mode) {
            case "exceptions-basic":
                ExceptionBasicDemo.main(new String[0]);
                break;
            case "exceptions-advanced":
                ExceptionAdvancedDemo.main(new String[0]);
                break;
            case "exceptions-all":
                ExceptionBasicDemo.main(new String[0]);
                ExceptionAdvancedDemo.main(new String[0]);
                break;
            case "generics-basic":
                GenericsBasicDemo.main(new String[0]);
                break;
            case "generics-advanced":
                GenericsAdvancedDemo.main(new String[0]);
                break;
            case "generics-all":
                GenericsBasicDemo.main(new String[0]);
                GenericsAdvancedDemo.main(new String[0]);
                break;
            case "functional-basic":
                FunctionalBasicsDemo.main(new String[0]);
                break;
            case "functional-scope":
                LambdaScopeAndCaptureDemo.main(new String[0]);
                break;
            case "functional-method-ref":
                MethodReferencesDemo.main(new String[0]);
                break;
            case "functional-builtins":
                BuiltInFunctionalInterfacesDemo.main(new String[0]);
                break;
            case "functional-all":
                FunctionalBasicsDemo.main(new String[0]);
                LambdaScopeAndCaptureDemo.main(new String[0]);
                MethodReferencesDemo.main(new String[0]);
                BuiltInFunctionalInterfacesDemo.main(new String[0]);
                break;
            case "streams-basic":
                StreamsBasicsDemo.main(new String[0]);
                break;
            case "streams-operations":
                StreamsOperationsDemo.main(new String[0]);
                break;
            case "streams-aggregation":
                StreamsAggregationDemo.main(new String[0]);
                break;
            case "streams-all":
                StreamsBasicsDemo.main(new String[0]);
                StreamsOperationsDemo.main(new String[0]);
                StreamsAggregationDemo.main(new String[0]);
                break;
            default:
                System.out.println("Unknown mode: " + args[0]);
                printUsage();
        }
    }

    private static void printUsage() {
        System.out.println("Usage: java com.gokul.Main <mode>");
        System.out.println("Modes:");
        System.out.println("  exceptions-basic");
        System.out.println("  exceptions-advanced");
        System.out.println("  exceptions-all");
        System.out.println("  generics-basic");
        System.out.println("  generics-advanced");
        System.out.println("  generics-all");
        System.out.println("  functional-basic");
        System.out.println("  functional-scope");
        System.out.println("  functional-method-ref");
        System.out.println("  functional-builtins");
        System.out.println("  functional-all");
        System.out.println("  streams-basic");
        System.out.println("  streams-operations");
        System.out.println("  streams-aggregation");
        System.out.println("  streams-all");
    }

}