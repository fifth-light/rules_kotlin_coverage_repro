Repro of bazel-contrib/rules_kotlin#933

Run command below:

```sh
bazel test //... --collect_code_coverage --instrument_test_targets=false --instrumentation_filter=".*" --nocache_test_results --test_output=all
```

You can see these lines in the output:

```
INFO: From Testing //:test_without_package:
...
May 25, 2026 12:41:57 PM com.google.devtools.coverageoutputgenerator.Main runWithArgs
WARNING: There was no coverage found.
```

```
INFO: From Testing //:test_with_package:
...
May 25, 2026 12:41:57 PM com.google.devtools.coverageoutputgenerator.Main runWithArgs
WARNING: There was no coverage found.
```

```
INFO: From Testing //:test_with_package_mismatch:
...
May 25, 2026 1:00:14 PM com.google.devtools.coverageoutputgenerator.Main runWithArgs
WARNING: There was no coverage found.
```

and in coverage report:

```
SF:MainWithoutPackage.kt
FNF:0
FNH:0
LH:0
LF:0
end_of_record
SF:example/MainWithPackage.kt
FN:4,example/MainWithPackage::hello ()Ljava/lang/String;
FNDA:1,example/MainWithPackage::hello ()Ljava/lang/String;
FNF:1
FNH:1
DA:4,1
LH:1
LF:1
end_of_record
SF:mismatch/MainWithPackage.kt
FNF:0
FNH:0
LH:0
LF:0
end_of_record

```
