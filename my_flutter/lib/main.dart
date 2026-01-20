import 'package:flutter/material.dart';

import 'main_screen.dart';
import 'settings_screen.dart';

void main() {
  runApp(const FlutterScreen());
}

class FlutterScreen extends StatelessWidget {
  const FlutterScreen({super.key});

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      initialRoute: '/',
      routes: {
        '/': (context) => MainScreen(),
        '/settings': (context) => SettingsScreen(),
      },
    );
  }
}
