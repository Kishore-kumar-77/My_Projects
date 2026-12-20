import 'package:flutter/material.dart';

import 'package:toss/gradientcontainer.dart';
void main() {
  runApp(
    MaterialApp(
      home: Scaffold(
        body: GradientContainer(const Color.fromARGB(255, 115, 106, 121),const Color.fromARGB(255, 44, 49, 104)),
      ),
    ),
  );
}
