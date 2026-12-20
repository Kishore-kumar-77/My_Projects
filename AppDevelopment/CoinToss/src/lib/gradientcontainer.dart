import 'package:flutter/material.dart';

import 'package:toss/toss.dart';

class GradientContainer extends StatelessWidget{
  

  const GradientContainer(this.color1,this.color2,{super.key});
  final Color color1,color2;

  @override
  Widget build (context){
    return Container(
          decoration: BoxDecoration(
            gradient: LinearGradient(
              colors: [
                color1,
                color2,
              ],begin: AlignmentGeometry.topRight,end: AlignmentGeometry.bottomLeft
            ),
          ),
          child: Center(
            child:Tosscoin()
          ),
        );
  }
}
