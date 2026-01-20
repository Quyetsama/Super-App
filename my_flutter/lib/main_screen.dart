import 'package:flutter/material.dart';

class MainScreen extends StatelessWidget {
  const MainScreen({super.key});

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      body: ListView.separated(
        itemCount: 100,
        itemBuilder: (context, index) => Text('Item $index'),
        separatorBuilder: (context, index) => const Divider(),
      ),
    );
  }
}
