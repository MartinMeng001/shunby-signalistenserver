 $(function () {
    var chart;
    var chartcompare;
    var daychar;
    $(document).ready(function() {
        chart = new Highcharts.Chart({
     		 chart: {
                renderTo: 'container',
                type: 'line',
                marginRight: 130,
                marginBottom: 25
            },
            title: {
                text: '东西向',
                x: -20//center
            },
            subtitle: {
                text: '车流量统计',
                x: -20
            },
            xAxis: {
                categories: ['00:00-04:00', '04:00-06：00', '06:00-08:00', '08：00-10:00', '10:00-12:00', '12:00-14:00', '14:00-16:00', '16:00-18:00', '18:00-20:00', '20:00-22:00', '22:00-23:59']
            },
            yAxis: {
                title: {
                    text: ''
                },
                plotLines: [{
                    value: 0,
                    width: 2,
                    color: '#808080'
                }]
            },         
             legend: {
                layout: 'vertical',
                align: 'right',
                verticalAlign: 'top',
                x: -10,
                y: 100,
                borderWidth: 0
            },
            series: [{
                name: '东',
                data: [7.0, 6.9, 9.5, 14.5, 18.2, 21.5, 22.2, 23.5, 26.3, 18.3, 9.6]
            }, {
                name: '西',
                data: [-0.2, 0.8, 5.7, 11.3, 17.0, 22.0, 23.8, 24.1, 26.1, 14.1, 2.5]
            }]
        });
        ///////////////////////////////////////////////////////////////////////////////////////
        chartcompare = new Highcharts.Chart({
    		 chart: {
               renderTo: 'containerCompare',
               type: 'line',
               marginRight: 130,
               marginBottom: 25
           },
           title: {
               text: '东西向',
               x: -20//center
           },
           subtitle: {
               text: '车流量统计',
               x: -20
           },
           xAxis: {
               categories: ['00:00-04:00', '04:00-06：00', '06:00-08:00', '08：00-10:00', '10:00-12:00', '12:00-14:00', '14:00-16:00', '16:00-18:00', '18:00-20:00', '20:00-22:00', '22:00-23:59']
           },
           yAxis: {
               title: {
                   text: ''
               },
               plotLines: [{
                   value: 0,
                   width: 2,
                   color: 'gray'
               }]
           },         
            legend: {
               layout: 'vertical',
               align: 'right',
               verticalAlign: 'top',
               x: -10,
               y: 100,
               borderWidth: 0
           },
           series: [{
               name: '东',
               data: [3.0, 4.9, 5.5, 10.5, 14.2, 16.5, 16.2, 17.5, 18, 18.3, 9.6]
           }, {
               name: '西',
               data: [-0.2, 0.8, 5.7, 10.3, 15.0, 12.0, 13.8, 14.1, 16.1, 14.1, 2.5]
           }]
       });
    });
    ////////////////////////////////////////////////
    
});