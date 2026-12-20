import 'package:flutter/material.dart';
import 'package:toss/styledtext.dart';
import 'dart:math';

class Tosscoin extends StatefulWidget{
  const Tosscoin({super.key});
  @override
  State<Tosscoin> createState() {
    return _Tosscoinstate();
  }}

  class _Tosscoinstate extends State<Tosscoin>{
    var currentface = 'assets/images/Default.png';

    void toss(){
      int i=Random().nextInt(2);
      print(i);
      setState(() {
      if(i==1){
      currentface ='assets/images/Tail.png';
      }
      else{
        currentface='assets/images/Head.png';
      }
    });
    }

    @override
    Widget build(context){
      return Column(
              // ignore: sort_child_properties_last
              children: [Image.asset(currentface,width: 200,),
            TextButton(onPressed: toss, child: StyledText("Toss"))],mainAxisAlignment: MainAxisAlignment.center,);
    }
  }