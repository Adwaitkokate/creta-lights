{
  "format": "solidcraft/73",
  "name": "Untitled",
  "units": "mm",
  "params": [
    {
      "name": "ground_L1",
      "expr": "52 mm",
      "unit": "mm",
      "model": false
    },
    {
      "name": "horn_L2",
      "expr": "20 mm",
      "unit": "mm",
      "model": false
    }
  ],
  "features": [
    {
      "id": 3,
      "name": "Box1",
      "suppressed": false,
      "body_names": [
        "FrameRail"
      ],
      "param_names": [
        "d1",
        "d2",
        "d3"
      ],
      "component": 1,
      "type": "box",
      "corner": [22.0, -85.0, -10.5],
      "length": "84",
      "width": "6",
      "height": "15",
      "operation": "new_body",
      "centred": true
    },
    {
      "id": 4,
      "name": "Box2",
      "suppressed": false,
      "param_names": [
        "d4",
        "d5",
        "d6"
      ],
      "component": 1,
      "participants": [
        "FrameRail"
      ],
      "type": "box",
      "corner": [39.0, -86.0, -6.0],
      "length": "30",
      "width": "32",
      "height": "6",
      "operation": "join",
      "centred": true
    },
    {
      "id": 5,
      "name": "Box3",
      "suppressed": false,
      "param_names": [
        "d7",
        "d8",
        "d9"
      ],
      "component": 1,
      "participants": [
        "FrameRail"
      ],
      "type": "box",
      "corner": [22.0, -79.0, -15.5],
      "length": "84",
      "width": "18",
      "height": "5",
      "operation": "join",
      "centred": true
    },
    {
      "id": 6,
      "name": "Box4",
      "suppressed": false,
      "param_names": [
        "d10",
        "d11",
        "d12"
      ],
      "component": 1,
      "participants": [
        "FrameRail"
      ],
      "type": "box",
      "corner": [-18.0, -4.0, -14.0],
      "length": "16",
      "width": "168",
      "height": "8",
      "operation": "join",
      "centred": true
    },
    {
      "id": 7,
      "name": "Box5",
      "suppressed": false,
      "param_names": [
        "d13",
        "d14",
        "d15"
      ],
      "component": 1,
      "participants": [
        "FrameRail"
      ],
      "type": "box",
      "corner": [22.0, 77.0, -10.0],
      "length": "84",
      "width": "6",
      "height": "60",
      "operation": "join",
      "centred": true
    },
    {
      "id": 8,
      "name": "Box6",
      "suppressed": false,
      "param_names": [
        "d16",
        "d17",
        "d18"
      ],
      "component": 1,
      "participants": [
        "FrameRail"
      ],
      "type": "box",
      "corner": [20.0, -68.0, -15.5],
      "length": "8",
      "width": "8",
      "height": "5",
      "operation": "join",
      "centred": true
    },
    {
      "id": 9,
      "name": "Box7",
      "suppressed": false,
      "param_names": [
        "d19",
        "d20",
        "d21"
      ],
      "component": 1,
      "participants": [
        "FrameRail"
      ],
      "type": "box",
      "corner": [0.0, 77.0, -10.0],
      "length": "21",
      "width": "10",
      "height": "41",
      "operation": "cut",
      "centred": true
    },
    {
      "id": 10,
      "name": "Hole1",
      "suppressed": false,
      "param_names": [
        "d22",
        "d23"
      ],
      "component": 1,
      "face_names": [
        "F6:+z"
      ],
      "participants": [
        "FrameRail"
      ],
      "type": "hole",
      "position": [-18.0, -40.0, -10.0],
      "direction": [0.0, 0.0, -1.0],
      "diameter": "8.5",
      "depth": "8",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 11,
      "name": "Hole2",
      "suppressed": false,
      "param_names": [
        "d24",
        "d25"
      ],
      "component": 1,
      "face_names": [
        "F6:+z"
      ],
      "participants": [
        "FrameRail"
      ],
      "type": "hole",
      "position": [-18.0, 40.0, -10.0],
      "direction": [0.0, 0.0, -1.0],
      "diameter": "8.5",
      "depth": "8",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 12,
      "name": "Hole3",
      "suppressed": false,
      "param_names": [
        "d26",
        "d27"
      ],
      "component": 1,
      "face_names": [
        "F5:+z"
      ],
      "participants": [
        "FrameRail"
      ],
      "type": "hole",
      "position": [10.0, -76.0, -13.0],
      "direction": [0.0, 0.0, -1.0],
      "diameter": "6.6",
      "depth": "5",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 13,
      "name": "Hole4",
      "suppressed": false,
      "param_names": [
        "d28",
        "d29"
      ],
      "component": 1,
      "face_names": [
        "F5:+z"
      ],
      "participants": [
        "FrameRail"
      ],
      "type": "hole",
      "position": [59.0, -76.0, -13.0],
      "direction": [0.0, 0.0, -1.0],
      "diameter": "6.6",
      "depth": "5",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 14,
      "name": "Hole5",
      "suppressed": false,
      "param_names": [
        "d30",
        "d31"
      ],
      "component": 1,
      "face_names": [
        "F3:+z"
      ],
      "participants": [
        "FrameRail"
      ],
      "type": "hole",
      "position": [34.0, -94.0, -3.0],
      "direction": [0.0, 0.0, -1.0],
      "diameter": "5.3",
      "depth": "6",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 15,
      "name": "Hole6",
      "suppressed": false,
      "param_names": [
        "d32",
        "d33"
      ],
      "component": 1,
      "face_names": [
        "F3:+z"
      ],
      "participants": [
        "FrameRail"
      ],
      "type": "hole",
      "position": [34.0, -84.0, -3.0],
      "direction": [0.0, 0.0, -1.0],
      "diameter": "5.3",
      "depth": "6",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 16,
      "name": "Hole7",
      "suppressed": false,
      "param_names": [
        "d34",
        "d35"
      ],
      "component": 1,
      "face_names": [
        "F3:+z"
      ],
      "participants": [
        "FrameRail"
      ],
      "type": "hole",
      "position": [34.0, -74.0, -3.0],
      "direction": [0.0, 0.0, -1.0],
      "diameter": "5.3",
      "depth": "6",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 17,
      "name": "Hole8",
      "suppressed": false,
      "param_names": [
        "d36",
        "d37"
      ],
      "component": 1,
      "face_names": [
        "F6:+y"
      ],
      "participants": [
        "FrameRail"
      ],
      "type": "hole",
      "position": [52.0, 80.0, 0.0],
      "direction": [0.0, -1.0, 0.0],
      "diameter": "6.6",
      "depth": "6",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 18,
      "name": "Hole9",
      "suppressed": false,
      "param_names": [
        "d38",
        "d39"
      ],
      "component": 1,
      "face_names": [
        "F6:+y"
      ],
      "participants": [
        "FrameRail"
      ],
      "type": "hole",
      "position": [-5.0, 80.0, -34.75],
      "direction": [0.0, -1.0, 0.0],
      "diameter": "4.4",
      "depth": "6",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 19,
      "name": "Hole10",
      "suppressed": false,
      "param_names": [
        "d40",
        "d41"
      ],
      "component": 1,
      "face_names": [
        "F6:+y"
      ],
      "participants": [
        "FrameRail"
      ],
      "type": "hole",
      "position": [-5.0, 80.0, 14.75],
      "direction": [0.0, -1.0, 0.0],
      "diameter": "4.4",
      "depth": "6",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 20,
      "name": "Hole11",
      "suppressed": false,
      "param_names": [
        "d42",
        "d43"
      ],
      "component": 1,
      "face_names": [
        "F6:+y"
      ],
      "participants": [
        "FrameRail"
      ],
      "type": "hole",
      "position": [5.0, 80.0, -34.75],
      "direction": [0.0, -1.0, 0.0],
      "diameter": "4.4",
      "depth": "6",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 21,
      "name": "Hole12",
      "suppressed": false,
      "param_names": [
        "d44",
        "d45"
      ],
      "component": 1,
      "face_names": [
        "F6:+y"
      ],
      "participants": [
        "FrameRail"
      ],
      "type": "hole",
      "position": [5.0, 80.0, 14.75],
      "direction": [0.0, -1.0, 0.0],
      "diameter": "4.4",
      "depth": "6",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 22,
      "name": "Box8",
      "suppressed": false,
      "body_names": [
        "RubberStop_0deg"
      ],
      "param_names": [
        "d46",
        "d47",
        "d48"
      ],
      "component": 1,
      "type": "box",
      "corner": [71.0, 71.5, 3.0],
      "length": "6",
      "width": "5",
      "height": "6",
      "operation": "new_body",
      "centred": true
    },
    {
      "id": 23,
      "name": "Box9",
      "suppressed": false,
      "body_names": [
        "RubberStop_120deg"
      ],
      "param_names": [
        "d49",
        "d50",
        "d51"
      ],
      "component": 1,
      "type": "box",
      "corner": [31.0, 71.5, 3.0],
      "length": "6",
      "width": "5",
      "height": "6",
      "operation": "new_body",
      "centred": true
    },
    {
      "id": 26,
      "name": "Box10",
      "suppressed": false,
      "body_names": [
        "PodBody"
      ],
      "param_names": [
        "d52",
        "d53",
        "d54"
      ],
      "component": 24,
      "type": "box",
      "corner": [52.0, 0.0, 0.0],
      "length": "81",
      "width": "127",
      "height": "39",
      "operation": "new_body",
      "centred": true
    },
    {
      "id": 27,
      "name": "Fillet1",
      "suppressed": false,
      "param_names": [
        "d55"
      ],
      "component": 24,
      "edge_refs": [
        {
          "dir": [1.0, 0.0, 0.0],
          "min": [11.5, -63.5, -19.5],
          "max": [92.5, 63.5, 19.5]
        },
        {
          "dir": [-1.0, 0.0, 0.0],
          "min": [11.5, -63.5, -19.5],
          "max": [92.5, 63.5, 19.5]
        },
        {
          "dir": [1.0, 0.0, 0.0],
          "min": [11.5, -63.5, -19.5],
          "max": [92.5, 63.5, 19.5]
        },
        {
          "dir": [-1.0, 0.0, 0.0],
          "min": [11.5, -63.5, -19.5],
          "max": [92.5, 63.5, 19.5]
        }
      ],
      "edge_names": [
        "F26:+z|F26:-y",
        "F26:+y|F26:+z",
        "F26:-y|F26:-z",
        "F26:+y|F26:-z"
      ],
      "type": "fillet",
      "edges": [
        [52.0, -63.5, 19.5],
        [52.0, 63.5, 19.5],
        [52.0, -63.5, -19.5],
        [52.0, 63.5, -19.5]
      ],
      "radius": "3",
      "body": "PodBody",
      "fit": "reduce",
      "turn": "auto"
    },
    {
      "id": 28,
      "name": "Box11",
      "suppressed": false,
      "param_names": [
        "d56",
        "d57",
        "d58"
      ],
      "component": 24,
      "participants": [
        "PodBody"
      ],
      "type": "box",
      "corner": [9.5, -52.0, 0.0],
      "length": "4.5",
      "width": "3.5",
      "height": "33",
      "operation": "join",
      "centred": true
    },
    {
      "id": 29,
      "name": "Box12",
      "suppressed": false,
      "param_names": [
        "d59",
        "d60",
        "d61"
      ],
      "component": 24,
      "participants": [
        "PodBody"
      ],
      "type": "box",
      "corner": [9.5, -39.0, 0.0],
      "length": "4.5",
      "width": "3.5",
      "height": "33",
      "operation": "join",
      "centred": true
    },
    {
      "id": 30,
      "name": "Box13",
      "suppressed": false,
      "param_names": [
        "d62",
        "d63",
        "d64"
      ],
      "component": 24,
      "participants": [
        "PodBody"
      ],
      "type": "box",
      "corner": [9.5, -26.0, 0.0],
      "length": "4.5",
      "width": "3.5",
      "height": "33",
      "operation": "join",
      "centred": true
    },
    {
      "id": 31,
      "name": "Box14",
      "suppressed": false,
      "param_names": [
        "d65",
        "d66",
        "d67"
      ],
      "component": 24,
      "participants": [
        "PodBody"
      ],
      "type": "box",
      "corner": [9.5, -13.0, 0.0],
      "length": "4.5",
      "width": "3.5",
      "height": "33",
      "operation": "join",
      "centred": true
    },
    {
      "id": 32,
      "name": "Box15",
      "suppressed": false,
      "param_names": [
        "d68",
        "d69",
        "d70"
      ],
      "component": 24,
      "participants": [
        "PodBody"
      ],
      "type": "box",
      "corner": [9.5, 0.0, 0.0],
      "length": "4.5",
      "width": "3.5",
      "height": "33",
      "operation": "join",
      "centred": true
    },
    {
      "id": 33,
      "name": "Box16",
      "suppressed": false,
      "param_names": [
        "d71",
        "d72",
        "d73"
      ],
      "component": 24,
      "participants": [
        "PodBody"
      ],
      "type": "box",
      "corner": [9.5, 13.0, 0.0],
      "length": "4.5",
      "width": "3.5",
      "height": "33",
      "operation": "join",
      "centred": true
    },
    {
      "id": 34,
      "name": "Box17",
      "suppressed": false,
      "param_names": [
        "d74",
        "d75",
        "d76"
      ],
      "component": 24,
      "participants": [
        "PodBody"
      ],
      "type": "box",
      "corner": [9.5, 26.0, 0.0],
      "length": "4.5",
      "width": "3.5",
      "height": "33",
      "operation": "join",
      "centred": true
    },
    {
      "id": 35,
      "name": "Box18",
      "suppressed": false,
      "param_names": [
        "d77",
        "d78",
        "d79"
      ],
      "component": 24,
      "participants": [
        "PodBody"
      ],
      "type": "box",
      "corner": [9.5, 39.0, 0.0],
      "length": "4.5",
      "width": "3.5",
      "height": "33",
      "operation": "join",
      "centred": true
    },
    {
      "id": 36,
      "name": "Box19",
      "suppressed": false,
      "param_names": [
        "d80",
        "d81",
        "d82"
      ],
      "component": 24,
      "participants": [
        "PodBody"
      ],
      "type": "box",
      "corner": [9.5, 52.0, 0.0],
      "length": "4.5",
      "width": "3.5",
      "height": "33",
      "operation": "join",
      "centred": true
    },
    {
      "id": 37,
      "name": "Cylinder1",
      "suppressed": false,
      "body_names": [
        "FanShroud_1"
      ],
      "param_names": [
        "d83",
        "d84"
      ],
      "component": 24,
      "type": "cylinder",
      "base": [8.5, -32.0, 0.0],
      "axis": [1.0, 0.0, 0.0],
      "radius": "13",
      "height": "3",
      "operation": "new_body"
    },
    {
      "id": 38,
      "name": "Cylinder2",
      "suppressed": false,
      "body_names": [
        "FanShroud_2"
      ],
      "param_names": [
        "d85",
        "d86"
      ],
      "component": 24,
      "type": "cylinder",
      "base": [8.5, 32.0, 0.0],
      "axis": [1.0, 0.0, 0.0],
      "radius": "13",
      "height": "3",
      "operation": "new_body"
    },
    {
      "id": 39,
      "name": "Cylinder3",
      "suppressed": false,
      "body_names": [
        "WireGland"
      ],
      "param_names": [
        "d87",
        "d88"
      ],
      "component": 24,
      "type": "cylinder",
      "base": [1.5, 0.0, -8.0],
      "axis": [1.0, 0.0, 0.0],
      "radius": "4.5",
      "height": "10",
      "operation": "new_body"
    },
    {
      "id": 40,
      "name": "Cylinder4",
      "suppressed": false,
      "body_names": [
        "Lens_1"
      ],
      "param_names": [
        "d89",
        "d90"
      ],
      "component": 24,
      "type": "cylinder",
      "base": [92.5, -36.0, 0.0],
      "axis": [1.0, 0.0, 0.0],
      "radius": "14",
      "height": "5",
      "operation": "new_body"
    },
    {
      "id": 41,
      "name": "Cylinder5",
      "suppressed": false,
      "body_names": [
        "Lens_2"
      ],
      "param_names": [
        "d91",
        "d92"
      ],
      "component": 24,
      "type": "cylinder",
      "base": [92.5, 0.0, 0.0],
      "axis": [1.0, 0.0, 0.0],
      "radius": "14",
      "height": "5",
      "operation": "new_body"
    },
    {
      "id": 42,
      "name": "Cylinder6",
      "suppressed": false,
      "body_names": [
        "Lens_3"
      ],
      "param_names": [
        "d93",
        "d94"
      ],
      "component": 24,
      "type": "cylinder",
      "base": [92.5, 36.0, 0.0],
      "axis": [1.0, 0.0, 0.0],
      "radius": "14",
      "height": "5",
      "operation": "new_body"
    },
    {
      "id": 43,
      "name": "Hole13",
      "suppressed": false,
      "param_names": [
        "d95",
        "d96"
      ],
      "component": 24,
      "face_names": [
        "F26:-z"
      ],
      "participants": [
        "PodBody"
      ],
      "type": "hole",
      "position": [52.0, -20.0, -19.5],
      "direction": [0.0, 0.0, 1.0],
      "diameter": "5 mm",
      "depth": "10",
      "hole": {
        "type": "simple"
      },
      "thread": "M6"
    },
    {
      "id": 44,
      "name": "Hole14",
      "suppressed": false,
      "param_names": [
        "d97",
        "d98"
      ],
      "component": 24,
      "face_names": [
        "F26:-z"
      ],
      "participants": [
        "PodBody"
      ],
      "type": "hole",
      "position": [52.0, 0.0, -19.5],
      "direction": [0.0, 0.0, 1.0],
      "diameter": "5 mm",
      "depth": "10",
      "hole": {
        "type": "simple"
      },
      "thread": "M6"
    },
    {
      "id": 45,
      "name": "Hole15",
      "suppressed": false,
      "param_names": [
        "d99",
        "d100"
      ],
      "component": 24,
      "face_names": [
        "F26:-z"
      ],
      "participants": [
        "PodBody"
      ],
      "type": "hole",
      "position": [52.0, 20.0, -19.5],
      "direction": [0.0, 0.0, 1.0],
      "diameter": "5 mm",
      "depth": "10",
      "hole": {
        "type": "simple"
      },
      "thread": "M6"
    },
    {
      "id": 46,
      "name": "Hole16",
      "suppressed": false,
      "param_names": [
        "d101",
        "d102"
      ],
      "component": 24,
      "face_names": [
        "F26:-y"
      ],
      "participants": [
        "PodBody"
      ],
      "type": "hole",
      "position": [52.0, -63.5, 0.0],
      "direction": [0.0, 1.0, 0.0],
      "diameter": "4.2 mm",
      "depth": "10",
      "hole": {
        "type": "simple"
      },
      "thread": "M5"
    },
    {
      "id": 47,
      "name": "Hole17",
      "suppressed": false,
      "param_names": [
        "d103",
        "d104"
      ],
      "component": 24,
      "face_names": [
        "F26:-y"
      ],
      "participants": [
        "PodBody"
      ],
      "type": "hole",
      "position": [38.0, -63.5, 0.0],
      "direction": [0.0, 1.0, 0.0],
      "diameter": "4.2 mm",
      "depth": "10",
      "hole": {
        "type": "simple"
      },
      "thread": "M5"
    },
    {
      "id": 48,
      "name": "Hole18",
      "suppressed": false,
      "param_names": [
        "d105",
        "d106"
      ],
      "component": 24,
      "face_names": [
        "F26:+y"
      ],
      "participants": [
        "PodBody"
      ],
      "type": "hole",
      "position": [38.0, 63.5, 0.0],
      "direction": [0.0, -1.0, 0.0],
      "diameter": "4.2 mm",
      "depth": "10",
      "hole": {
        "type": "simple"
      },
      "thread": "M5"
    },
    {
      "id": 49,
      "name": "Hole19",
      "suppressed": false,
      "param_names": [
        "d107",
        "d108"
      ],
      "component": 24,
      "face_names": [
        "F26:+y"
      ],
      "participants": [
        "PodBody"
      ],
      "type": "hole",
      "position": [58.0, 63.5, -10.0],
      "direction": [0.0, -1.0, 0.0],
      "diameter": "4.2 mm",
      "depth": "10",
      "hole": {
        "type": "simple"
      },
      "thread": "M5"
    },
    {
      "id": 52,
      "name": "Box20",
      "suppressed": false,
      "body_names": [
        "UCradle"
      ],
      "param_names": [
        "d109",
        "d110",
        "d111"
      ],
      "component": 50,
      "type": "box",
      "corner": [47.0, 0.0, -21.5],
      "length": "34",
      "width": "137",
      "height": "4",
      "operation": "new_body",
      "centred": true
    },
    {
      "id": 53,
      "name": "Box21",
      "suppressed": false,
      "param_names": [
        "d112",
        "d113",
        "d114"
      ],
      "component": 50,
      "participants": [
        "UCradle"
      ],
      "type": "box",
      "corner": [47.0, -66.5, -5.75],
      "length": "34",
      "width": "4",
      "height": "35.5",
      "operation": "join",
      "centred": true
    },
    {
      "id": 54,
      "name": "Box22",
      "suppressed": false,
      "param_names": [
        "d115",
        "d116",
        "d117"
      ],
      "component": 50,
      "participants": [
        "UCradle"
      ],
      "type": "box",
      "corner": [47.0, 66.5, -5.75],
      "length": "34",
      "width": "4",
      "height": "35.5",
      "operation": "join",
      "centred": true
    },
    {
      "id": 55,
      "name": "Box23",
      "suppressed": false,
      "param_names": [
        "d118",
        "d119",
        "d120"
      ],
      "component": 50,
      "participants": [
        "UCradle"
      ],
      "type": "box",
      "corner": [36.0, -66.5, -24.5],
      "length": "8",
      "width": "6",
      "height": "5",
      "operation": "join",
      "centred": true
    },
    {
      "id": 56,
      "name": "Cylinder7",
      "suppressed": false,
      "param_names": [
        "d121",
        "d122"
      ],
      "component": 50,
      "participants": [
        "UCradle"
      ],
      "type": "cylinder",
      "base": [52.0, 68.5, 0.0],
      "axis": [0.0, 1.0, 0.0],
      "radius": "5",
      "height": "5.5",
      "operation": "join"
    },
    {
      "id": 57,
      "name": "LeverSketch",
      "suppressed": false,
      "component": 50,
      "type": "sketch",
      "plane": {
        "type": "custom",
        "plane": {
          "origin": [0.0, 68.5, 0.0],
          "x_dir": [1.0, 0.0, 0.0],
          "y_dir": [-0.0, 0.0, 1.0]
        }
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "l1.start",
            "pos": [55.464, 2.0],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [45.464, 19.32],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [38.536, 15.32],
            "fixed": false
          },
          {
            "id": "l3.end",
            "pos": [48.536, -2.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 1,
            "construction": false
          }
        ],
        "constraints": [],
        "counters": {
          "l": 4
        }
      }
    },
    {
      "id": 58,
      "name": "Extrude1",
      "suppressed": false,
      "param_names": [
        "d123"
      ],
      "component": 50,
      "type": "extrude",
      "sketch": 57,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "3",
        "convention": "total_distance",
        "direction": "negative"
      },
      "operation": "join",
      "targets": [
        "UCradle"
      ]
    },
    {
      "id": 59,
      "name": "Cylinder8",
      "suppressed": false,
      "param_names": [
        "d124",
        "d125"
      ],
      "component": 50,
      "participants": [
        "UCradle"
      ],
      "type": "cylinder",
      "base": [42.0, 68.5, 17.32],
      "axis": [0.0, 1.0, 0.0],
      "radius": "4.5",
      "height": "3",
      "operation": "join"
    },
    {
      "id": 60,
      "name": "Hole20",
      "suppressed": false,
      "param_names": [
        "d126",
        "d127"
      ],
      "component": 50,
      "face_names": [
        "F58:bottom"
      ],
      "participants": [
        "UCradle"
      ],
      "type": "hole",
      "position": [42.0, 71.5, 17.32],
      "direction": [0.0, -1.0, 0.0],
      "diameter": "3.2",
      "depth": "3",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 61,
      "name": "Hole21",
      "suppressed": false,
      "param_names": [
        "d128",
        "d129"
      ],
      "component": 50,
      "face_names": [
        "F52:-z"
      ],
      "participants": [
        "UCradle"
      ],
      "type": "hole",
      "position": [52.0, -20.0, -23.5],
      "direction": [0.0, 0.0, 1.0],
      "diameter": "6.6",
      "depth": "4",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 62,
      "name": "Hole22",
      "suppressed": false,
      "param_names": [
        "d130",
        "d131"
      ],
      "component": 50,
      "face_names": [
        "F52:-z"
      ],
      "participants": [
        "UCradle"
      ],
      "type": "hole",
      "position": [52.0, 0.0, -23.5],
      "direction": [0.0, 0.0, 1.0],
      "diameter": "6.6",
      "depth": "4",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 63,
      "name": "Hole23",
      "suppressed": false,
      "param_names": [
        "d132",
        "d133"
      ],
      "component": 50,
      "face_names": [
        "F52:-z"
      ],
      "participants": [
        "UCradle"
      ],
      "type": "hole",
      "position": [52.0, 20.0, -23.5],
      "direction": [0.0, 0.0, 1.0],
      "diameter": "6.6",
      "depth": "4",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 64,
      "name": "Hole24",
      "suppressed": false,
      "param_names": [
        "d134",
        "d135"
      ],
      "component": 50,
      "face_names": [
        "F52:-y"
      ],
      "participants": [
        "UCradle"
      ],
      "type": "hole",
      "position": [52.0, -68.5, 0.0],
      "direction": [0.0, 1.0, 0.0],
      "diameter": "5.3",
      "depth": "4",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 65,
      "name": "Hole25",
      "suppressed": false,
      "param_names": [
        "d136",
        "d137"
      ],
      "component": 50,
      "face_names": [
        "F52:-y"
      ],
      "participants": [
        "UCradle"
      ],
      "type": "hole",
      "position": [38.0, -68.5, 0.0],
      "direction": [0.0, 1.0, 0.0],
      "diameter": "5.3",
      "depth": "4",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 66,
      "name": "Hole26",
      "suppressed": false,
      "param_names": [
        "d138",
        "d139"
      ],
      "component": 50,
      "face_names": [
        "F52:+y"
      ],
      "participants": [
        "UCradle"
      ],
      "type": "hole",
      "position": [38.0, 68.5, 0.0],
      "direction": [0.0, -1.0, 0.0],
      "diameter": "5.3",
      "depth": "4",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 67,
      "name": "Hole27",
      "suppressed": false,
      "param_names": [
        "d140",
        "d141"
      ],
      "component": 50,
      "face_names": [
        "F52:+y"
      ],
      "participants": [
        "UCradle"
      ],
      "type": "hole",
      "position": [58.0, 68.5, -10.0],
      "direction": [0.0, -1.0, 0.0],
      "diameter": "5.3",
      "depth": "4",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 68,
      "name": "Hole28",
      "suppressed": false,
      "param_names": [
        "d142",
        "d143"
      ],
      "component": 50,
      "face_names": [
        "F56:top"
      ],
      "participants": [
        "UCradle"
      ],
      "type": "hole",
      "position": [52.0, 74.0, 0.0],
      "direction": [0.0, -1.0, 0.0],
      "diameter": "6.4",
      "depth": "5.5",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 71,
      "name": "Box24",
      "suppressed": false,
      "body_names": [
        "HingeFixed"
      ],
      "param_names": [
        "d144",
        "d145",
        "d146"
      ],
      "component": 69,
      "type": "box",
      "corner": [39.5, -85.0, -1.5],
      "length": "25",
      "width": "30",
      "height": "3",
      "operation": "new_body",
      "centred": true
    },
    {
      "id": 72,
      "name": "Cylinder9",
      "suppressed": false,
      "param_names": [
        "d147",
        "d148"
      ],
      "component": 69,
      "participants": [
        "HingeFixed"
      ],
      "type": "cylinder",
      "base": [52.0, -100.0, 0.0],
      "axis": [0.0, 1.0, 0.0],
      "radius": "5.2",
      "height": "9",
      "operation": "join"
    },
    {
      "id": 73,
      "name": "Cylinder10",
      "suppressed": false,
      "param_names": [
        "d149",
        "d150"
      ],
      "component": 69,
      "participants": [
        "HingeFixed"
      ],
      "type": "cylinder",
      "base": [52.0, -80.0, 0.0],
      "axis": [0.0, 1.0, 0.0],
      "radius": "5.2",
      "height": "10",
      "operation": "join"
    },
    {
      "id": 74,
      "name": "Hole29",
      "suppressed": false,
      "param_names": [
        "d151",
        "d152"
      ],
      "component": 69,
      "face_names": [
        "F71:+z"
      ],
      "participants": [
        "HingeFixed"
      ],
      "type": "hole",
      "position": [34.0, -94.0, 0.0],
      "direction": [0.0, 0.0, -1.0],
      "diameter": "5.3",
      "depth": "3",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 75,
      "name": "Hole30",
      "suppressed": false,
      "param_names": [
        "d153",
        "d154"
      ],
      "component": 69,
      "face_names": [
        "F71:+z"
      ],
      "participants": [
        "HingeFixed"
      ],
      "type": "hole",
      "position": [34.0, -84.0, 0.0],
      "direction": [0.0, 0.0, -1.0],
      "diameter": "5.3",
      "depth": "3",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 76,
      "name": "Hole31",
      "suppressed": false,
      "param_names": [
        "d155",
        "d156"
      ],
      "component": 69,
      "face_names": [
        "F71:+z"
      ],
      "participants": [
        "HingeFixed"
      ],
      "type": "hole",
      "position": [34.0, -74.0, 0.0],
      "direction": [0.0, 0.0, -1.0],
      "diameter": "5.3",
      "depth": "3",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 79,
      "name": "HingeMoveSketch",
      "suppressed": false,
      "component": 77,
      "type": "sketch",
      "plane": {
        "type": "custom",
        "plane": {
          "origin": [0.0, -100.0, 0.0],
          "x_dir": [1.0, 0.0, 0.0],
          "y_dir": [-0.0, 0.0, 1.0]
        }
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "l1.start",
            "pos": [52.0, 0.0],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [71.6596490629358, -13.765834472425105],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [73.38037837198894, -11.30837833955813],
            "fixed": false
          },
          {
            "id": "l3.end",
            "pos": [53.72072930905314, 2.4574561328669753],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 1,
            "construction": false
          }
        ],
        "constraints": [],
        "counters": {
          "l": 4
        }
      }
    },
    {
      "id": 80,
      "name": "Extrude2",
      "suppressed": false,
      "body_names": [
        "HingeMoving"
      ],
      "param_names": [
        "d157"
      ],
      "component": 77,
      "type": "extrude",
      "sketch": 79,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "30",
        "convention": "total_distance",
        "direction": "negative"
      },
      "operation": "new_body"
    },
    {
      "id": 81,
      "name": "Cylinder11",
      "suppressed": false,
      "param_names": [
        "d158",
        "d159"
      ],
      "component": 77,
      "participants": [
        "HingeMoving"
      ],
      "type": "cylinder",
      "base": [52.0, -91.0, 0.0],
      "axis": [0.0, 1.0, 0.0],
      "radius": "5.2",
      "height": "11",
      "operation": "join"
    },
    {
      "id": 82,
      "name": "Cylinder12",
      "suppressed": false,
      "param_names": [
        "d160",
        "d161"
      ],
      "component": 77,
      "participants": [
        "HingeMoving"
      ],
      "type": "cylinder",
      "base": [52.0, -81.0, 0.0],
      "axis": [0.0, 1.0, 0.0],
      "radius": "5.2",
      "height": "11",
      "operation": "join"
    },
    {
      "id": 83,
      "name": "Cylinder13",
      "suppressed": false,
      "param_names": [
        "d162",
        "d163"
      ],
      "component": 77,
      "participants": [
        "HingeMoving"
      ],
      "type": "cylinder",
      "base": [52.0, -101.0, 0.0],
      "axis": [0.0, 1.0, 0.0],
      "radius": "2.8",
      "height": "32",
      "operation": "join"
    },
    {
      "id": 84,
      "name": "Box25",
      "suppressed": false,
      "param_names": [
        "d164",
        "d165",
        "d166"
      ],
      "component": 77,
      "participants": [
        "HingeMoving"
      ],
      "type": "box",
      "corner": [55.0, -70.0, -9.5],
      "length": "16",
      "width": "4",
      "height": "11",
      "operation": "join",
      "centred": true
    },
    {
      "id": 85,
      "name": "Hole32",
      "suppressed": false,
      "param_names": [
        "d167",
        "d168"
      ],
      "component": 77,
      "face_names": [
        "F80:side:l3"
      ],
      "participants": [
        "HingeMoving"
      ],
      "type": "hole",
      "position": [63.55, -94.0, -4.43],
      "direction": [-0.5735697163184464, 0.0, -0.8191567496653964],
      "diameter": "5.3",
      "depth": "4",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 86,
      "name": "Hole33",
      "suppressed": false,
      "param_names": [
        "d169",
        "d170"
      ],
      "component": 77,
      "face_names": [
        "F80:side:l3"
      ],
      "participants": [
        "HingeMoving"
      ],
      "type": "hole",
      "position": [63.55, -84.0, -4.43],
      "direction": [-0.5735697163184464, 0.0, -0.8191567496653964],
      "diameter": "5.3",
      "depth": "4",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 87,
      "name": "Hole34",
      "suppressed": false,
      "param_names": [
        "d171",
        "d172"
      ],
      "component": 77,
      "face_names": [
        "F80:side:l3"
      ],
      "participants": [
        "HingeMoving"
      ],
      "type": "hole",
      "position": [63.55, -74.0, -4.43],
      "direction": [-0.5735697163184464, 0.0, -0.8191567496653964],
      "diameter": "5.3",
      "depth": "4",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 90,
      "name": "Box26",
      "suppressed": false,
      "body_names": [
        "ServoBody"
      ],
      "param_names": [
        "d173",
        "d174",
        "d175"
      ],
      "component": 88,
      "type": "box",
      "corner": [0.0, 100.25, -10.0],
      "length": "20",
      "width": "40.5",
      "height": "40",
      "operation": "new_body",
      "centred": true
    },
    {
      "id": 91,
      "name": "Box27",
      "suppressed": false,
      "param_names": [
        "d176",
        "d177",
        "d178"
      ],
      "component": 88,
      "participants": [
        "ServoBody"
      ],
      "type": "box",
      "corner": [0.0, 82.0, -10.0],
      "length": "20",
      "width": "4",
      "height": "56",
      "operation": "join",
      "centred": true
    },
    {
      "id": 92,
      "name": "Hole35",
      "suppressed": false,
      "param_names": [
        "d179",
        "d180"
      ],
      "component": 88,
      "face_names": [
        "F91:+y#[F90:-z,F91:-z]"
      ],
      "participants": [
        "ServoBody"
      ],
      "type": "hole",
      "position": [-5.0, 84.0, -34.75],
      "direction": [0.0, -1.0, 0.0],
      "diameter": "4.4",
      "depth": "4",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 93,
      "name": "Hole36",
      "suppressed": false,
      "param_names": [
        "d181",
        "d182"
      ],
      "component": 88,
      "face_names": [
        "F91:+y#[F90:+z,F91:+z]"
      ],
      "participants": [
        "ServoBody"
      ],
      "type": "hole",
      "position": [-5.0, 84.0, 14.75],
      "direction": [0.0, -1.0, 0.0],
      "diameter": "4.4",
      "depth": "4",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 94,
      "name": "Hole37",
      "suppressed": false,
      "param_names": [
        "d183",
        "d184"
      ],
      "component": 88,
      "face_names": [
        "F91:+y#[F90:-z,F91:-z]"
      ],
      "participants": [
        "ServoBody"
      ],
      "type": "hole",
      "position": [5.0, 84.0, -34.75],
      "direction": [0.0, -1.0, 0.0],
      "diameter": "4.4",
      "depth": "4",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 95,
      "name": "Hole38",
      "suppressed": false,
      "param_names": [
        "d185",
        "d186"
      ],
      "component": 88,
      "face_names": [
        "F91:+y#[F90:+z,F91:+z]"
      ],
      "participants": [
        "ServoBody"
      ],
      "type": "hole",
      "position": [5.0, 84.0, 14.75],
      "direction": [0.0, -1.0, 0.0],
      "diameter": "4.4",
      "depth": "4",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 96,
      "name": "Cylinder14",
      "suppressed": false,
      "body_names": [
        "ServoSpline"
      ],
      "param_names": [
        "d187",
        "d188"
      ],
      "component": 88,
      "type": "cylinder",
      "base": [0.0, 71.5, 0.0],
      "axis": [0.0, 1.0, 0.0],
      "radius": "3",
      "height": "8.5",
      "operation": "new_body"
    },
    {
      "id": 99,
      "name": "Cylinder15",
      "suppressed": false,
      "body_names": [
        "ServoHorn"
      ],
      "param_names": [
        "d189",
        "d190"
      ],
      "component": 97,
      "type": "cylinder",
      "base": [0.0, 68.5, 0.0],
      "axis": [0.0, 1.0, 0.0],
      "radius": "5.5",
      "height": "5.5",
      "operation": "new_body"
    },
    {
      "id": 100,
      "name": "HornSketch",
      "suppressed": false,
      "component": 97,
      "type": "sketch",
      "plane": {
        "type": "custom",
        "plane": {
          "origin": [0.0, 68.5, 0.0],
          "x_dir": [1.0, 0.0, 0.0],
          "y_dir": [-0.0, 0.0, 1.0]
        }
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "l1.start",
            "pos": [3.897, 2.25],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [-9.969, 24.27],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [-16.031, 20.77],
            "fixed": false
          },
          {
            "id": "l3.end",
            "pos": [-3.897, -2.25],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 1,
            "construction": false
          }
        ],
        "constraints": [],
        "counters": {
          "l": 4
        }
      }
    },
    {
      "id": 101,
      "name": "Extrude3",
      "suppressed": false,
      "param_names": [
        "d191"
      ],
      "component": 97,
      "type": "extrude",
      "sketch": 100,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "3",
        "convention": "total_distance",
        "direction": "negative"
      },
      "operation": "join",
      "targets": [
        "ServoHorn"
      ]
    },
    {
      "id": 102,
      "name": "Cylinder16",
      "suppressed": false,
      "param_names": [
        "d192",
        "d193"
      ],
      "component": 97,
      "participants": [
        "ServoHorn"
      ],
      "type": "cylinder",
      "base": [-12.0, 68.5, 20.78],
      "axis": [0.0, 1.0, 0.0],
      "radius": "3.5",
      "height": "3",
      "operation": "join"
    },
    {
      "id": 103,
      "name": "Hole39",
      "suppressed": false,
      "param_names": [
        "d194",
        "d195"
      ],
      "component": 97,
      "face_names": [
        "F101:bottom"
      ],
      "participants": [
        "ServoHorn"
      ],
      "type": "hole",
      "position": [-8.0, 71.5, 13.8564],
      "direction": [0.0, -1.0, 0.0],
      "diameter": "3",
      "depth": "3",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 104,
      "name": "Hole40",
      "suppressed": false,
      "param_names": [
        "d196",
        "d197"
      ],
      "component": 97,
      "face_names": [
        "F101:bottom"
      ],
      "participants": [
        "ServoHorn"
      ],
      "type": "hole",
      "position": [-10.0, 71.5, 17.3205],
      "direction": [0.0, -1.0, 0.0],
      "diameter": "3",
      "depth": "3",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 105,
      "name": "Hole41",
      "suppressed": false,
      "param_names": [
        "d198",
        "d199"
      ],
      "component": 97,
      "face_names": [
        "F101:bottom"
      ],
      "participants": [
        "ServoHorn"
      ],
      "type": "hole",
      "position": [-12.0, 71.5, 20.7846],
      "direction": [0.0, -1.0, 0.0],
      "diameter": "3",
      "depth": "3",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 108,
      "name": "Cylinder17",
      "suppressed": false,
      "body_names": [
        "PushrodStud"
      ],
      "param_names": [
        "d200",
        "d201"
      ],
      "component": 106,
      "type": "cylinder",
      "base": [-6.0, 70.0, 17.32],
      "axis": [1.0, 0.0, 0.0],
      "radius": "1.5",
      "height": "44",
      "operation": "new_body"
    },
    {
      "id": 109,
      "name": "Cylinder18",
      "suppressed": false,
      "param_names": [
        "d202",
        "d203"
      ],
      "component": 106,
      "participants": [
        "PushrodStud"
      ],
      "type": "cylinder",
      "base": [-3.5, 70.0, 17.32],
      "axis": [1.0, 0.0, 0.0],
      "radius": "2.8",
      "height": "2.5",
      "operation": "join"
    },
    {
      "id": 110,
      "name": "Cylinder19",
      "suppressed": false,
      "param_names": [
        "d204",
        "d205"
      ],
      "component": 106,
      "participants": [
        "PushrodStud"
      ],
      "type": "cylinder",
      "base": [33.0, 70.0, 17.32],
      "axis": [1.0, 0.0, 0.0],
      "radius": "2.8",
      "height": "2.5",
      "operation": "join"
    },
    {
      "id": 111,
      "name": "Cylinder20",
      "suppressed": false,
      "param_names": [
        "d206",
        "d207"
      ],
      "component": 106,
      "participants": [
        "PushrodStud"
      ],
      "type": "cylinder",
      "base": [-10.0, 68.0, 17.32],
      "axis": [0.0, 1.0, 0.0],
      "radius": "5",
      "height": "4",
      "operation": "join"
    },
    {
      "id": 112,
      "name": "Cylinder21",
      "suppressed": false,
      "body_names": [
        "HeimBall_1"
      ],
      "param_names": [
        "d208",
        "d209"
      ],
      "component": 106,
      "type": "cylinder",
      "base": [-10.0, 67.7, 17.32],
      "axis": [0.0, 1.0, 0.0],
      "radius": "3",
      "height": "4.6",
      "operation": "new_body"
    },
    {
      "id": 113,
      "name": "Hole42",
      "suppressed": false,
      "param_names": [
        "d210",
        "d211"
      ],
      "component": 106,
      "face_names": [
        "F112:top"
      ],
      "participants": [
        "HeimBall_1"
      ],
      "type": "hole",
      "position": [-10.0, 72.3, 17.32],
      "direction": [0.0, -1.0, 0.0],
      "diameter": "3",
      "depth": "4.6",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 114,
      "name": "Cylinder22",
      "suppressed": false,
      "param_names": [
        "d212",
        "d213"
      ],
      "component": 106,
      "participants": [
        "PushrodStud"
      ],
      "type": "cylinder",
      "base": [42.0, 68.0, 17.32],
      "axis": [0.0, 1.0, 0.0],
      "radius": "5",
      "height": "4",
      "operation": "join"
    },
    {
      "id": 115,
      "name": "Cylinder23",
      "suppressed": false,
      "body_names": [
        "HeimBall_2"
      ],
      "param_names": [
        "d214",
        "d215"
      ],
      "component": 106,
      "type": "cylinder",
      "base": [42.0, 67.7, 17.32],
      "axis": [0.0, 1.0, 0.0],
      "radius": "3",
      "height": "4.6",
      "operation": "new_body"
    },
    {
      "id": 116,
      "name": "Hole43",
      "suppressed": false,
      "param_names": [
        "d216",
        "d217"
      ],
      "component": 106,
      "face_names": [
        "F115:top"
      ],
      "participants": [
        "HeimBall_2"
      ],
      "type": "hole",
      "position": [42.0, 72.3, 17.32],
      "direction": [0.0, -1.0, 0.0],
      "diameter": "3",
      "depth": "4.6",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 117,
      "name": "Hole44",
      "suppressed": false,
      "param_names": [
        "d218",
        "d219"
      ],
      "component": 106,
      "face_names": [
        "F111:top"
      ],
      "participants": [
        "PushrodStud"
      ],
      "type": "hole",
      "position": [-10.0, 72.0, 17.32],
      "direction": [0.0, -1.0, 0.0],
      "diameter": "6",
      "depth": "4",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 118,
      "name": "Hole45",
      "suppressed": false,
      "param_names": [
        "d220",
        "d221"
      ],
      "component": 106,
      "face_names": [
        "F114:top"
      ],
      "participants": [
        "PushrodStud"
      ],
      "type": "hole",
      "position": [42.0, 72.0, 17.32],
      "direction": [0.0, -1.0, 0.0],
      "diameter": "6",
      "depth": "4",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 121,
      "name": "Cylinder24",
      "suppressed": false,
      "body_names": [
        "PreloadSpring"
      ],
      "param_names": [
        "d222",
        "d223"
      ],
      "component": 119,
      "type": "cylinder",
      "base": [20.0, -67.0, -21.0],
      "axis": [1.0, 0.0, 0.0],
      "radius": "0.9",
      "height": "16",
      "operation": "new_body"
    },
    {
      "id": 122,
      "name": "Cylinder25",
      "suppressed": false,
      "param_names": [
        "d224",
        "d225"
      ],
      "component": 119,
      "participants": [
        "PreloadSpring"
      ],
      "type": "cylinder",
      "base": [23.0, -67.0, -21.0],
      "axis": [1.0, 0.0, 0.0],
      "radius": "3.2",
      "height": "1.2",
      "operation": "join"
    },
    {
      "id": 123,
      "name": "Cylinder26",
      "suppressed": false,
      "param_names": [
        "d226",
        "d227"
      ],
      "component": 119,
      "participants": [
        "PreloadSpring"
      ],
      "type": "cylinder",
      "base": [24.8, -67.0, -21.0],
      "axis": [1.0, 0.0, 0.0],
      "radius": "3.2",
      "height": "1.2",
      "operation": "join"
    },
    {
      "id": 124,
      "name": "Cylinder27",
      "suppressed": false,
      "param_names": [
        "d228",
        "d229"
      ],
      "component": 119,
      "participants": [
        "PreloadSpring"
      ],
      "type": "cylinder",
      "base": [26.6, -67.0, -21.0],
      "axis": [1.0, 0.0, 0.0],
      "radius": "3.2",
      "height": "1.2",
      "operation": "join"
    },
    {
      "id": 125,
      "name": "Cylinder28",
      "suppressed": false,
      "param_names": [
        "d230",
        "d231"
      ],
      "component": 119,
      "participants": [
        "PreloadSpring"
      ],
      "type": "cylinder",
      "base": [28.4, -67.0, -21.0],
      "axis": [1.0, 0.0, 0.0],
      "radius": "3.2",
      "height": "1.2",
      "operation": "join"
    },
    {
      "id": 126,
      "name": "Cylinder29",
      "suppressed": false,
      "param_names": [
        "d232",
        "d233"
      ],
      "component": 119,
      "participants": [
        "PreloadSpring"
      ],
      "type": "cylinder",
      "base": [30.2, -67.0, -21.0],
      "axis": [1.0, 0.0, 0.0],
      "radius": "3.2",
      "height": "1.2",
      "operation": "join"
    },
    {
      "id": 127,
      "name": "Cylinder30",
      "suppressed": false,
      "param_names": [
        "d234",
        "d235"
      ],
      "component": 119,
      "participants": [
        "PreloadSpring"
      ],
      "type": "cylinder",
      "base": [32.0, -67.0, -21.0],
      "axis": [1.0, 0.0, 0.0],
      "radius": "3.2",
      "height": "1.2",
      "operation": "join"
    },
    {
      "id": 128,
      "name": "Cylinder31",
      "suppressed": false,
      "param_names": [
        "d236",
        "d237"
      ],
      "component": 119,
      "participants": [
        "PreloadSpring"
      ],
      "type": "cylinder",
      "base": [33.8, -67.0, -21.0],
      "axis": [1.0, 0.0, 0.0],
      "radius": "3.2",
      "height": "1.2",
      "operation": "join"
    },
    {
      "id": 131,
      "name": "Sketch1",
      "suppressed": false,
      "component": 129,
      "type": "sketch",
      "plane": {
        "type": "origin",
        "name": "XZ"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "l1.start",
            "pos": [0.0, 12.0],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [2.0, 12.0],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [2.0, -0.0],
            "fixed": false
          },
          {
            "id": "l3.end",
            "pos": [3.5, -0.0],
            "fixed": false
          },
          {
            "id": "l4.end",
            "pos": [3.5, -4.0],
            "fixed": false
          },
          {
            "id": "l5.end",
            "pos": [0.0, -4.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l5",
            "type": "line",
            "a": 5,
            "b": 6,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l6",
            "type": "line",
            "a": 6,
            "b": 1,
            "construction": false,
            "fixed": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "fix",
            "p": 1
          },
          {
            "id": "k2",
            "type": "fix",
            "p": 2
          },
          {
            "id": "k3",
            "type": "fix",
            "p": 3
          },
          {
            "id": "k4",
            "type": "fix",
            "p": 4
          },
          {
            "id": "k5",
            "type": "fix",
            "p": 5
          },
          {
            "id": "k6",
            "type": "fix",
            "p": 6
          }
        ],
        "counters": {
          "k": 6,
          "l": 6
        }
      }
    },
    {
      "id": 132,
      "name": "Revolve1",
      "suppressed": false,
      "body_names": [
        "Body1"
      ],
      "param_names": [
        "d238"
      ],
      "component": 129,
      "type": "revolve",
      "sketch": 131,
      "profiles": {
        "type": "all"
      },
      "axis": {
        "type": "sketch_axis",
        "axis": "y"
      },
      "angle": "360 deg",
      "operation": "new_body",
      "convention": "sketch_normal",
      "join_profile_arcs": true
    },
    {
      "id": 133,
      "name": "Sketch2",
      "suppressed": false,
      "param_names": [
        "d239"
      ],
      "component": 129,
      "type": "sketch",
      "plane": {
        "type": "offset",
        "base": {
          "type": "origin",
          "name": "XY"
        },
        "distance": "4 mm"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "p1",
            "pos": [-0.8660254037844383, 1.5],
            "fixed": false
          },
          {
            "id": "p2",
            "pos": [-1.7320508075688772, 2.1211504774498136e-16],
            "fixed": false
          },
          {
            "id": "p3",
            "pos": [-0.8660254037844394, -1.4999999999999996],
            "fixed": false
          },
          {
            "id": "p4",
            "pos": [0.8660254037844375, -1.5000000000000007],
            "fixed": false
          },
          {
            "id": "p5",
            "pos": [1.7320508075688772, -4.242300954899627e-16],
            "fixed": false
          },
          {
            "id": "p6",
            "pos": [0.8660254037844382, 1.5000000000000002],
            "fixed": false
          },
          {
            "id": "c1.center",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "c2.center",
            "pos": [0.0, 0.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l5",
            "type": "line",
            "a": 5,
            "b": 6,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l6",
            "type": "line",
            "a": 6,
            "b": 1,
            "construction": false,
            "fixed": true
          },
          {
            "id": "c1",
            "type": "circle",
            "c": 7,
            "r": 1.5,
            "construction": true,
            "fixed": true
          },
          {
            "id": "c2",
            "type": "circle",
            "c": 8,
            "r": 1.7320508075688772,
            "construction": true,
            "fixed": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "equal",
            "a": 0,
            "b": 1
          },
          {
            "id": "k2",
            "type": "equal",
            "a": 1,
            "b": 2
          },
          {
            "id": "k3",
            "type": "equal",
            "a": 2,
            "b": 3
          },
          {
            "id": "k4",
            "type": "equal",
            "a": 3,
            "b": 4
          },
          {
            "id": "k5",
            "type": "equal",
            "a": 4,
            "b": 5
          },
          {
            "id": "k6",
            "type": "concentric",
            "a": 6,
            "b": 7
          },
          {
            "id": "k7",
            "type": "point_on_curve",
            "p": 1,
            "c": 7
          },
          {
            "id": "k8",
            "type": "point_on_curve",
            "p": 2,
            "c": 7
          },
          {
            "id": "k9",
            "type": "point_on_curve",
            "p": 3,
            "c": 7
          },
          {
            "id": "k10",
            "type": "point_on_curve",
            "p": 4,
            "c": 7
          },
          {
            "id": "k11",
            "type": "point_on_curve",
            "p": 5,
            "c": 7
          },
          {
            "id": "k12",
            "type": "point_on_curve",
            "p": 6,
            "c": 7
          },
          {
            "id": "k13",
            "type": "tangent",
            "a": 0,
            "b": 6
          },
          {
            "id": "k14",
            "type": "coincident",
            "p": 0,
            "q": 8
          },
          {
            "id": "k15",
            "type": "coincident",
            "p": 0,
            "q": 7
          },
          {
            "id": "k16",
            "type": "fix",
            "p": 1
          },
          {
            "id": "k17",
            "type": "fix",
            "p": 2
          },
          {
            "id": "k18",
            "type": "fix",
            "p": 3
          },
          {
            "id": "k19",
            "type": "fix",
            "p": 4
          },
          {
            "id": "k20",
            "type": "fix",
            "p": 5
          },
          {
            "id": "k21",
            "type": "fix",
            "p": 6
          },
          {
            "id": "k22",
            "type": "fix",
            "p": 7
          },
          {
            "id": "k23",
            "type": "fix",
            "p": 8
          }
        ],
        "counters": {
          "c": 2,
          "k": 23,
          "l": 6,
          "p": 6
        }
      }
    },
    {
      "id": 134,
      "name": "Extrude4",
      "suppressed": false,
      "param_names": [
        "d240"
      ],
      "component": 129,
      "type": "extrude",
      "sketch": 133,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "2 mm",
        "convention": "total_distance",
        "direction": "negative"
      },
      "operation": "cut"
    },
    {
      "id": 135,
      "name": "Thread1",
      "suppressed": false,
      "component": 129,
      "face_names": [
        "F132:side:l2"
      ],
      "type": "thread",
      "face": [2.0, 0.0, -6.0],
      "designation": "M4x0.7",
      "continuous_flanks": true
    },
    {
      "id": 138,
      "name": "Sketch3",
      "suppressed": false,
      "component": 136,
      "type": "sketch",
      "plane": {
        "type": "origin",
        "name": "XZ"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "l1.start",
            "pos": [0.0, 12.0],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [2.0, 12.0],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [2.0, -0.0],
            "fixed": false
          },
          {
            "id": "l3.end",
            "pos": [3.5, -0.0],
            "fixed": false
          },
          {
            "id": "l4.end",
            "pos": [3.5, -4.0],
            "fixed": false
          },
          {
            "id": "l5.end",
            "pos": [0.0, -4.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l5",
            "type": "line",
            "a": 5,
            "b": 6,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l6",
            "type": "line",
            "a": 6,
            "b": 1,
            "construction": false,
            "fixed": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "fix",
            "p": 1
          },
          {
            "id": "k2",
            "type": "fix",
            "p": 2
          },
          {
            "id": "k3",
            "type": "fix",
            "p": 3
          },
          {
            "id": "k4",
            "type": "fix",
            "p": 4
          },
          {
            "id": "k5",
            "type": "fix",
            "p": 5
          },
          {
            "id": "k6",
            "type": "fix",
            "p": 6
          }
        ],
        "counters": {
          "k": 6,
          "l": 6
        }
      }
    },
    {
      "id": 139,
      "name": "Revolve2",
      "suppressed": false,
      "body_names": [
        "Body2"
      ],
      "param_names": [
        "d241"
      ],
      "component": 136,
      "type": "revolve",
      "sketch": 138,
      "profiles": {
        "type": "all"
      },
      "axis": {
        "type": "sketch_axis",
        "axis": "y"
      },
      "angle": "360 deg",
      "operation": "new_body",
      "convention": "sketch_normal",
      "join_profile_arcs": true
    },
    {
      "id": 140,
      "name": "Sketch4",
      "suppressed": false,
      "param_names": [
        "d242"
      ],
      "component": 136,
      "type": "sketch",
      "plane": {
        "type": "offset",
        "base": {
          "type": "origin",
          "name": "XY"
        },
        "distance": "4 mm"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "p1",
            "pos": [-0.8660254037844383, 1.5],
            "fixed": false
          },
          {
            "id": "p2",
            "pos": [-1.7320508075688772, 2.1211504774498136e-16],
            "fixed": false
          },
          {
            "id": "p3",
            "pos": [-0.8660254037844394, -1.4999999999999996],
            "fixed": false
          },
          {
            "id": "p4",
            "pos": [0.8660254037844375, -1.5000000000000007],
            "fixed": false
          },
          {
            "id": "p5",
            "pos": [1.7320508075688772, -4.242300954899627e-16],
            "fixed": false
          },
          {
            "id": "p6",
            "pos": [0.8660254037844382, 1.5000000000000002],
            "fixed": false
          },
          {
            "id": "c1.center",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "c2.center",
            "pos": [0.0, 0.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l5",
            "type": "line",
            "a": 5,
            "b": 6,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l6",
            "type": "line",
            "a": 6,
            "b": 1,
            "construction": false,
            "fixed": true
          },
          {
            "id": "c1",
            "type": "circle",
            "c": 7,
            "r": 1.5,
            "construction": true,
            "fixed": true
          },
          {
            "id": "c2",
            "type": "circle",
            "c": 8,
            "r": 1.7320508075688772,
            "construction": true,
            "fixed": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "equal",
            "a": 0,
            "b": 1
          },
          {
            "id": "k2",
            "type": "equal",
            "a": 1,
            "b": 2
          },
          {
            "id": "k3",
            "type": "equal",
            "a": 2,
            "b": 3
          },
          {
            "id": "k4",
            "type": "equal",
            "a": 3,
            "b": 4
          },
          {
            "id": "k5",
            "type": "equal",
            "a": 4,
            "b": 5
          },
          {
            "id": "k6",
            "type": "concentric",
            "a": 6,
            "b": 7
          },
          {
            "id": "k7",
            "type": "point_on_curve",
            "p": 1,
            "c": 7
          },
          {
            "id": "k8",
            "type": "point_on_curve",
            "p": 2,
            "c": 7
          },
          {
            "id": "k9",
            "type": "point_on_curve",
            "p": 3,
            "c": 7
          },
          {
            "id": "k10",
            "type": "point_on_curve",
            "p": 4,
            "c": 7
          },
          {
            "id": "k11",
            "type": "point_on_curve",
            "p": 5,
            "c": 7
          },
          {
            "id": "k12",
            "type": "point_on_curve",
            "p": 6,
            "c": 7
          },
          {
            "id": "k13",
            "type": "tangent",
            "a": 0,
            "b": 6
          },
          {
            "id": "k14",
            "type": "coincident",
            "p": 0,
            "q": 8
          },
          {
            "id": "k15",
            "type": "coincident",
            "p": 0,
            "q": 7
          },
          {
            "id": "k16",
            "type": "fix",
            "p": 1
          },
          {
            "id": "k17",
            "type": "fix",
            "p": 2
          },
          {
            "id": "k18",
            "type": "fix",
            "p": 3
          },
          {
            "id": "k19",
            "type": "fix",
            "p": 4
          },
          {
            "id": "k20",
            "type": "fix",
            "p": 5
          },
          {
            "id": "k21",
            "type": "fix",
            "p": 6
          },
          {
            "id": "k22",
            "type": "fix",
            "p": 7
          },
          {
            "id": "k23",
            "type": "fix",
            "p": 8
          }
        ],
        "counters": {
          "c": 2,
          "k": 23,
          "l": 6,
          "p": 6
        }
      }
    },
    {
      "id": 141,
      "name": "Extrude5",
      "suppressed": false,
      "param_names": [
        "d243"
      ],
      "component": 136,
      "type": "extrude",
      "sketch": 140,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "2 mm",
        "convention": "total_distance",
        "direction": "negative"
      },
      "operation": "cut"
    },
    {
      "id": 142,
      "name": "Thread2",
      "suppressed": false,
      "component": 136,
      "face_names": [
        "F139:side:l2"
      ],
      "type": "thread",
      "face": [2.0, 0.0, -6.0],
      "designation": "M4x0.7",
      "continuous_flanks": true
    },
    {
      "id": 145,
      "name": "Sketch5",
      "suppressed": false,
      "component": 143,
      "type": "sketch",
      "plane": {
        "type": "origin",
        "name": "XZ"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "l1.start",
            "pos": [0.0, 12.0],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [2.0, 12.0],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [2.0, -0.0],
            "fixed": false
          },
          {
            "id": "l3.end",
            "pos": [3.5, -0.0],
            "fixed": false
          },
          {
            "id": "l4.end",
            "pos": [3.5, -4.0],
            "fixed": false
          },
          {
            "id": "l5.end",
            "pos": [0.0, -4.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l5",
            "type": "line",
            "a": 5,
            "b": 6,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l6",
            "type": "line",
            "a": 6,
            "b": 1,
            "construction": false,
            "fixed": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "fix",
            "p": 1
          },
          {
            "id": "k2",
            "type": "fix",
            "p": 2
          },
          {
            "id": "k3",
            "type": "fix",
            "p": 3
          },
          {
            "id": "k4",
            "type": "fix",
            "p": 4
          },
          {
            "id": "k5",
            "type": "fix",
            "p": 5
          },
          {
            "id": "k6",
            "type": "fix",
            "p": 6
          }
        ],
        "counters": {
          "k": 6,
          "l": 6
        }
      }
    },
    {
      "id": 146,
      "name": "Revolve3",
      "suppressed": false,
      "body_names": [
        "Body3"
      ],
      "param_names": [
        "d244"
      ],
      "component": 143,
      "type": "revolve",
      "sketch": 145,
      "profiles": {
        "type": "all"
      },
      "axis": {
        "type": "sketch_axis",
        "axis": "y"
      },
      "angle": "360 deg",
      "operation": "new_body",
      "convention": "sketch_normal",
      "join_profile_arcs": true
    },
    {
      "id": 147,
      "name": "Sketch6",
      "suppressed": false,
      "param_names": [
        "d245"
      ],
      "component": 143,
      "type": "sketch",
      "plane": {
        "type": "offset",
        "base": {
          "type": "origin",
          "name": "XY"
        },
        "distance": "4 mm"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "p1",
            "pos": [-0.8660254037844383, 1.5],
            "fixed": false
          },
          {
            "id": "p2",
            "pos": [-1.7320508075688772, 2.1211504774498136e-16],
            "fixed": false
          },
          {
            "id": "p3",
            "pos": [-0.8660254037844394, -1.4999999999999996],
            "fixed": false
          },
          {
            "id": "p4",
            "pos": [0.8660254037844375, -1.5000000000000007],
            "fixed": false
          },
          {
            "id": "p5",
            "pos": [1.7320508075688772, -4.242300954899627e-16],
            "fixed": false
          },
          {
            "id": "p6",
            "pos": [0.8660254037844382, 1.5000000000000002],
            "fixed": false
          },
          {
            "id": "c1.center",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "c2.center",
            "pos": [0.0, 0.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l5",
            "type": "line",
            "a": 5,
            "b": 6,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l6",
            "type": "line",
            "a": 6,
            "b": 1,
            "construction": false,
            "fixed": true
          },
          {
            "id": "c1",
            "type": "circle",
            "c": 7,
            "r": 1.5,
            "construction": true,
            "fixed": true
          },
          {
            "id": "c2",
            "type": "circle",
            "c": 8,
            "r": 1.7320508075688772,
            "construction": true,
            "fixed": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "equal",
            "a": 0,
            "b": 1
          },
          {
            "id": "k2",
            "type": "equal",
            "a": 1,
            "b": 2
          },
          {
            "id": "k3",
            "type": "equal",
            "a": 2,
            "b": 3
          },
          {
            "id": "k4",
            "type": "equal",
            "a": 3,
            "b": 4
          },
          {
            "id": "k5",
            "type": "equal",
            "a": 4,
            "b": 5
          },
          {
            "id": "k6",
            "type": "concentric",
            "a": 6,
            "b": 7
          },
          {
            "id": "k7",
            "type": "point_on_curve",
            "p": 1,
            "c": 7
          },
          {
            "id": "k8",
            "type": "point_on_curve",
            "p": 2,
            "c": 7
          },
          {
            "id": "k9",
            "type": "point_on_curve",
            "p": 3,
            "c": 7
          },
          {
            "id": "k10",
            "type": "point_on_curve",
            "p": 4,
            "c": 7
          },
          {
            "id": "k11",
            "type": "point_on_curve",
            "p": 5,
            "c": 7
          },
          {
            "id": "k12",
            "type": "point_on_curve",
            "p": 6,
            "c": 7
          },
          {
            "id": "k13",
            "type": "tangent",
            "a": 0,
            "b": 6
          },
          {
            "id": "k14",
            "type": "coincident",
            "p": 0,
            "q": 8
          },
          {
            "id": "k15",
            "type": "coincident",
            "p": 0,
            "q": 7
          },
          {
            "id": "k16",
            "type": "fix",
            "p": 1
          },
          {
            "id": "k17",
            "type": "fix",
            "p": 2
          },
          {
            "id": "k18",
            "type": "fix",
            "p": 3
          },
          {
            "id": "k19",
            "type": "fix",
            "p": 4
          },
          {
            "id": "k20",
            "type": "fix",
            "p": 5
          },
          {
            "id": "k21",
            "type": "fix",
            "p": 6
          },
          {
            "id": "k22",
            "type": "fix",
            "p": 7
          },
          {
            "id": "k23",
            "type": "fix",
            "p": 8
          }
        ],
        "counters": {
          "c": 2,
          "k": 23,
          "l": 6,
          "p": 6
        }
      }
    },
    {
      "id": 148,
      "name": "Extrude6",
      "suppressed": false,
      "param_names": [
        "d246"
      ],
      "component": 143,
      "type": "extrude",
      "sketch": 147,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "2 mm",
        "convention": "total_distance",
        "direction": "negative"
      },
      "operation": "cut"
    },
    {
      "id": 149,
      "name": "Thread3",
      "suppressed": false,
      "component": 143,
      "face_names": [
        "F146:side:l2"
      ],
      "type": "thread",
      "face": [2.0, 0.0, -6.0],
      "designation": "M4x0.7",
      "continuous_flanks": true
    },
    {
      "id": 152,
      "name": "Sketch7",
      "suppressed": false,
      "component": 150,
      "type": "sketch",
      "plane": {
        "type": "origin",
        "name": "XZ"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "l1.start",
            "pos": [0.0, 12.0],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [2.0, 12.0],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [2.0, -0.0],
            "fixed": false
          },
          {
            "id": "l3.end",
            "pos": [3.5, -0.0],
            "fixed": false
          },
          {
            "id": "l4.end",
            "pos": [3.5, -4.0],
            "fixed": false
          },
          {
            "id": "l5.end",
            "pos": [0.0, -4.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l5",
            "type": "line",
            "a": 5,
            "b": 6,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l6",
            "type": "line",
            "a": 6,
            "b": 1,
            "construction": false,
            "fixed": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "fix",
            "p": 1
          },
          {
            "id": "k2",
            "type": "fix",
            "p": 2
          },
          {
            "id": "k3",
            "type": "fix",
            "p": 3
          },
          {
            "id": "k4",
            "type": "fix",
            "p": 4
          },
          {
            "id": "k5",
            "type": "fix",
            "p": 5
          },
          {
            "id": "k6",
            "type": "fix",
            "p": 6
          }
        ],
        "counters": {
          "k": 6,
          "l": 6
        }
      }
    },
    {
      "id": 153,
      "name": "Revolve4",
      "suppressed": false,
      "body_names": [
        "Body4"
      ],
      "param_names": [
        "d247"
      ],
      "component": 150,
      "type": "revolve",
      "sketch": 152,
      "profiles": {
        "type": "all"
      },
      "axis": {
        "type": "sketch_axis",
        "axis": "y"
      },
      "angle": "360 deg",
      "operation": "new_body",
      "convention": "sketch_normal",
      "join_profile_arcs": true
    },
    {
      "id": 154,
      "name": "Sketch8",
      "suppressed": false,
      "param_names": [
        "d248"
      ],
      "component": 150,
      "type": "sketch",
      "plane": {
        "type": "offset",
        "base": {
          "type": "origin",
          "name": "XY"
        },
        "distance": "4 mm"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "p1",
            "pos": [-0.8660254037844383, 1.5],
            "fixed": false
          },
          {
            "id": "p2",
            "pos": [-1.7320508075688772, 2.1211504774498136e-16],
            "fixed": false
          },
          {
            "id": "p3",
            "pos": [-0.8660254037844394, -1.4999999999999996],
            "fixed": false
          },
          {
            "id": "p4",
            "pos": [0.8660254037844375, -1.5000000000000007],
            "fixed": false
          },
          {
            "id": "p5",
            "pos": [1.7320508075688772, -4.242300954899627e-16],
            "fixed": false
          },
          {
            "id": "p6",
            "pos": [0.8660254037844382, 1.5000000000000002],
            "fixed": false
          },
          {
            "id": "c1.center",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "c2.center",
            "pos": [0.0, 0.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l5",
            "type": "line",
            "a": 5,
            "b": 6,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l6",
            "type": "line",
            "a": 6,
            "b": 1,
            "construction": false,
            "fixed": true
          },
          {
            "id": "c1",
            "type": "circle",
            "c": 7,
            "r": 1.5,
            "construction": true,
            "fixed": true
          },
          {
            "id": "c2",
            "type": "circle",
            "c": 8,
            "r": 1.7320508075688772,
            "construction": true,
            "fixed": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "equal",
            "a": 0,
            "b": 1
          },
          {
            "id": "k2",
            "type": "equal",
            "a": 1,
            "b": 2
          },
          {
            "id": "k3",
            "type": "equal",
            "a": 2,
            "b": 3
          },
          {
            "id": "k4",
            "type": "equal",
            "a": 3,
            "b": 4
          },
          {
            "id": "k5",
            "type": "equal",
            "a": 4,
            "b": 5
          },
          {
            "id": "k6",
            "type": "concentric",
            "a": 6,
            "b": 7
          },
          {
            "id": "k7",
            "type": "point_on_curve",
            "p": 1,
            "c": 7
          },
          {
            "id": "k8",
            "type": "point_on_curve",
            "p": 2,
            "c": 7
          },
          {
            "id": "k9",
            "type": "point_on_curve",
            "p": 3,
            "c": 7
          },
          {
            "id": "k10",
            "type": "point_on_curve",
            "p": 4,
            "c": 7
          },
          {
            "id": "k11",
            "type": "point_on_curve",
            "p": 5,
            "c": 7
          },
          {
            "id": "k12",
            "type": "point_on_curve",
            "p": 6,
            "c": 7
          },
          {
            "id": "k13",
            "type": "tangent",
            "a": 0,
            "b": 6
          },
          {
            "id": "k14",
            "type": "coincident",
            "p": 0,
            "q": 8
          },
          {
            "id": "k15",
            "type": "coincident",
            "p": 0,
            "q": 7
          },
          {
            "id": "k16",
            "type": "fix",
            "p": 1
          },
          {
            "id": "k17",
            "type": "fix",
            "p": 2
          },
          {
            "id": "k18",
            "type": "fix",
            "p": 3
          },
          {
            "id": "k19",
            "type": "fix",
            "p": 4
          },
          {
            "id": "k20",
            "type": "fix",
            "p": 5
          },
          {
            "id": "k21",
            "type": "fix",
            "p": 6
          },
          {
            "id": "k22",
            "type": "fix",
            "p": 7
          },
          {
            "id": "k23",
            "type": "fix",
            "p": 8
          }
        ],
        "counters": {
          "c": 2,
          "k": 23,
          "l": 6,
          "p": 6
        }
      }
    },
    {
      "id": 155,
      "name": "Extrude7",
      "suppressed": false,
      "param_names": [
        "d249"
      ],
      "component": 150,
      "type": "extrude",
      "sketch": 154,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "2 mm",
        "convention": "total_distance",
        "direction": "negative"
      },
      "operation": "cut"
    },
    {
      "id": 156,
      "name": "Thread4",
      "suppressed": false,
      "component": 150,
      "face_names": [
        "F153:side:l2"
      ],
      "type": "thread",
      "face": [2.0, 0.0, -6.0],
      "designation": "M4x0.7",
      "continuous_flanks": true
    },
    {
      "id": 159,
      "name": "Sketch9",
      "suppressed": false,
      "component": 157,
      "type": "sketch",
      "plane": {
        "type": "origin",
        "name": "XZ"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "l1.start",
            "pos": [0.0, 20.0],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [3.0, 20.0],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [3.0, -0.0],
            "fixed": false
          },
          {
            "id": "l3.end",
            "pos": [5.0, -0.0],
            "fixed": false
          },
          {
            "id": "l4.end",
            "pos": [5.0, -6.0],
            "fixed": false
          },
          {
            "id": "l5.end",
            "pos": [0.0, -6.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l5",
            "type": "line",
            "a": 5,
            "b": 6,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l6",
            "type": "line",
            "a": 6,
            "b": 1,
            "construction": false,
            "fixed": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "fix",
            "p": 1
          },
          {
            "id": "k2",
            "type": "fix",
            "p": 2
          },
          {
            "id": "k3",
            "type": "fix",
            "p": 3
          },
          {
            "id": "k4",
            "type": "fix",
            "p": 4
          },
          {
            "id": "k5",
            "type": "fix",
            "p": 5
          },
          {
            "id": "k6",
            "type": "fix",
            "p": 6
          }
        ],
        "counters": {
          "k": 6,
          "l": 6
        }
      }
    },
    {
      "id": 160,
      "name": "Revolve5",
      "suppressed": false,
      "body_names": [
        "Body5"
      ],
      "param_names": [
        "d250"
      ],
      "component": 157,
      "type": "revolve",
      "sketch": 159,
      "profiles": {
        "type": "all"
      },
      "axis": {
        "type": "sketch_axis",
        "axis": "y"
      },
      "angle": "360 deg",
      "operation": "new_body",
      "convention": "sketch_normal",
      "join_profile_arcs": true
    },
    {
      "id": 161,
      "name": "Sketch10",
      "suppressed": false,
      "param_names": [
        "d251"
      ],
      "component": 157,
      "type": "sketch",
      "plane": {
        "type": "offset",
        "base": {
          "type": "origin",
          "name": "XY"
        },
        "distance": "6 mm"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "p1",
            "pos": [-1.4433756729740637, 2.5],
            "fixed": false
          },
          {
            "id": "p2",
            "pos": [-2.8867513459481287, 3.5352507957496894e-16],
            "fixed": false
          },
          {
            "id": "p3",
            "pos": [-1.4433756729740657, -2.4999999999999996],
            "fixed": false
          },
          {
            "id": "p4",
            "pos": [1.4433756729740623, -2.500000000000001],
            "fixed": false
          },
          {
            "id": "p5",
            "pos": [2.8867513459481287, -7.070501591499379e-16],
            "fixed": false
          },
          {
            "id": "p6",
            "pos": [1.4433756729740634, 2.5000000000000004],
            "fixed": false
          },
          {
            "id": "c1.center",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "c2.center",
            "pos": [0.0, 0.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l5",
            "type": "line",
            "a": 5,
            "b": 6,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l6",
            "type": "line",
            "a": 6,
            "b": 1,
            "construction": false,
            "fixed": true
          },
          {
            "id": "c1",
            "type": "circle",
            "c": 7,
            "r": 2.5,
            "construction": true,
            "fixed": true
          },
          {
            "id": "c2",
            "type": "circle",
            "c": 8,
            "r": 2.8867513459481287,
            "construction": true,
            "fixed": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "equal",
            "a": 0,
            "b": 1
          },
          {
            "id": "k2",
            "type": "equal",
            "a": 1,
            "b": 2
          },
          {
            "id": "k3",
            "type": "equal",
            "a": 2,
            "b": 3
          },
          {
            "id": "k4",
            "type": "equal",
            "a": 3,
            "b": 4
          },
          {
            "id": "k5",
            "type": "equal",
            "a": 4,
            "b": 5
          },
          {
            "id": "k6",
            "type": "concentric",
            "a": 6,
            "b": 7
          },
          {
            "id": "k7",
            "type": "point_on_curve",
            "p": 1,
            "c": 7
          },
          {
            "id": "k8",
            "type": "point_on_curve",
            "p": 2,
            "c": 7
          },
          {
            "id": "k9",
            "type": "point_on_curve",
            "p": 3,
            "c": 7
          },
          {
            "id": "k10",
            "type": "point_on_curve",
            "p": 4,
            "c": 7
          },
          {
            "id": "k11",
            "type": "point_on_curve",
            "p": 5,
            "c": 7
          },
          {
            "id": "k12",
            "type": "point_on_curve",
            "p": 6,
            "c": 7
          },
          {
            "id": "k13",
            "type": "tangent",
            "a": 0,
            "b": 6
          },
          {
            "id": "k14",
            "type": "coincident",
            "p": 0,
            "q": 8
          },
          {
            "id": "k15",
            "type": "coincident",
            "p": 0,
            "q": 7
          },
          {
            "id": "k16",
            "type": "fix",
            "p": 1
          },
          {
            "id": "k17",
            "type": "fix",
            "p": 2
          },
          {
            "id": "k18",
            "type": "fix",
            "p": 3
          },
          {
            "id": "k19",
            "type": "fix",
            "p": 4
          },
          {
            "id": "k20",
            "type": "fix",
            "p": 5
          },
          {
            "id": "k21",
            "type": "fix",
            "p": 6
          },
          {
            "id": "k22",
            "type": "fix",
            "p": 7
          },
          {
            "id": "k23",
            "type": "fix",
            "p": 8
          }
        ],
        "counters": {
          "c": 2,
          "k": 23,
          "l": 6,
          "p": 6
        }
      }
    },
    {
      "id": 162,
      "name": "Extrude8",
      "suppressed": false,
      "param_names": [
        "d252"
      ],
      "component": 157,
      "type": "extrude",
      "sketch": 161,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "3 mm",
        "convention": "total_distance",
        "direction": "negative"
      },
      "operation": "cut"
    },
    {
      "id": 163,
      "name": "Thread5",
      "suppressed": false,
      "component": 157,
      "face_names": [
        "F160:side:l2"
      ],
      "type": "thread",
      "face": [3.0, 0.0, -10.0],
      "designation": "M6x1",
      "continuous_flanks": true
    },
    {
      "id": 166,
      "name": "Sketch11",
      "suppressed": false,
      "component": 164,
      "type": "sketch",
      "plane": {
        "type": "origin",
        "name": "XZ"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "l1.start",
            "pos": [0.0, 12.0],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [1.5, 12.0],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [1.5, -0.0],
            "fixed": false
          },
          {
            "id": "l3.end",
            "pos": [2.75, -0.0],
            "fixed": false
          },
          {
            "id": "l4.end",
            "pos": [2.75, -3.0],
            "fixed": false
          },
          {
            "id": "l5.end",
            "pos": [0.0, -3.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l5",
            "type": "line",
            "a": 5,
            "b": 6,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l6",
            "type": "line",
            "a": 6,
            "b": 1,
            "construction": false,
            "fixed": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "fix",
            "p": 1
          },
          {
            "id": "k2",
            "type": "fix",
            "p": 2
          },
          {
            "id": "k3",
            "type": "fix",
            "p": 3
          },
          {
            "id": "k4",
            "type": "fix",
            "p": 4
          },
          {
            "id": "k5",
            "type": "fix",
            "p": 5
          },
          {
            "id": "k6",
            "type": "fix",
            "p": 6
          }
        ],
        "counters": {
          "k": 6,
          "l": 6
        }
      }
    },
    {
      "id": 167,
      "name": "Revolve6",
      "suppressed": false,
      "body_names": [
        "Body6"
      ],
      "param_names": [
        "d253"
      ],
      "component": 164,
      "type": "revolve",
      "sketch": 166,
      "profiles": {
        "type": "all"
      },
      "axis": {
        "type": "sketch_axis",
        "axis": "y"
      },
      "angle": "360 deg",
      "operation": "new_body",
      "convention": "sketch_normal",
      "join_profile_arcs": true
    },
    {
      "id": 168,
      "name": "Sketch12",
      "suppressed": false,
      "param_names": [
        "d254"
      ],
      "component": 164,
      "type": "sketch",
      "plane": {
        "type": "offset",
        "base": {
          "type": "origin",
          "name": "XY"
        },
        "distance": "3 mm"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "p1",
            "pos": [-0.7216878364870318, 1.25],
            "fixed": false
          },
          {
            "id": "p2",
            "pos": [-1.4433756729740643, 1.7676253978748447e-16],
            "fixed": false
          },
          {
            "id": "p3",
            "pos": [-0.7216878364870328, -1.2499999999999998],
            "fixed": false
          },
          {
            "id": "p4",
            "pos": [0.7216878364870312, -1.2500000000000004],
            "fixed": false
          },
          {
            "id": "p5",
            "pos": [1.4433756729740643, -3.5352507957496894e-16],
            "fixed": false
          },
          {
            "id": "p6",
            "pos": [0.7216878364870317, 1.2500000000000002],
            "fixed": false
          },
          {
            "id": "c1.center",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "c2.center",
            "pos": [0.0, 0.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l5",
            "type": "line",
            "a": 5,
            "b": 6,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l6",
            "type": "line",
            "a": 6,
            "b": 1,
            "construction": false,
            "fixed": true
          },
          {
            "id": "c1",
            "type": "circle",
            "c": 7,
            "r": 1.25,
            "construction": true,
            "fixed": true
          },
          {
            "id": "c2",
            "type": "circle",
            "c": 8,
            "r": 1.4433756729740643,
            "construction": true,
            "fixed": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "equal",
            "a": 0,
            "b": 1
          },
          {
            "id": "k2",
            "type": "equal",
            "a": 1,
            "b": 2
          },
          {
            "id": "k3",
            "type": "equal",
            "a": 2,
            "b": 3
          },
          {
            "id": "k4",
            "type": "equal",
            "a": 3,
            "b": 4
          },
          {
            "id": "k5",
            "type": "equal",
            "a": 4,
            "b": 5
          },
          {
            "id": "k6",
            "type": "concentric",
            "a": 6,
            "b": 7
          },
          {
            "id": "k7",
            "type": "point_on_curve",
            "p": 1,
            "c": 7
          },
          {
            "id": "k8",
            "type": "point_on_curve",
            "p": 2,
            "c": 7
          },
          {
            "id": "k9",
            "type": "point_on_curve",
            "p": 3,
            "c": 7
          },
          {
            "id": "k10",
            "type": "point_on_curve",
            "p": 4,
            "c": 7
          },
          {
            "id": "k11",
            "type": "point_on_curve",
            "p": 5,
            "c": 7
          },
          {
            "id": "k12",
            "type": "point_on_curve",
            "p": 6,
            "c": 7
          },
          {
            "id": "k13",
            "type": "tangent",
            "a": 0,
            "b": 6
          },
          {
            "id": "k14",
            "type": "coincident",
            "p": 0,
            "q": 8
          },
          {
            "id": "k15",
            "type": "coincident",
            "p": 0,
            "q": 7
          },
          {
            "id": "k16",
            "type": "fix",
            "p": 1
          },
          {
            "id": "k17",
            "type": "fix",
            "p": 2
          },
          {
            "id": "k18",
            "type": "fix",
            "p": 3
          },
          {
            "id": "k19",
            "type": "fix",
            "p": 4
          },
          {
            "id": "k20",
            "type": "fix",
            "p": 5
          },
          {
            "id": "k21",
            "type": "fix",
            "p": 6
          },
          {
            "id": "k22",
            "type": "fix",
            "p": 7
          },
          {
            "id": "k23",
            "type": "fix",
            "p": 8
          }
        ],
        "counters": {
          "c": 2,
          "k": 23,
          "l": 6,
          "p": 6
        }
      }
    },
    {
      "id": 169,
      "name": "Extrude9",
      "suppressed": false,
      "param_names": [
        "d255"
      ],
      "component": 164,
      "type": "extrude",
      "sketch": 168,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "1.3 mm",
        "convention": "total_distance",
        "direction": "negative"
      },
      "operation": "cut"
    },
    {
      "id": 170,
      "name": "Thread6",
      "suppressed": false,
      "component": 164,
      "face_names": [
        "F167:side:l2"
      ],
      "type": "thread",
      "face": [1.5, 0.0, -6.0],
      "designation": "M3x0.5",
      "continuous_flanks": true
    },
    {
      "id": 173,
      "name": "Sketch13",
      "suppressed": false,
      "component": 171,
      "type": "sketch",
      "plane": {
        "type": "origin",
        "name": "XZ"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "l1.start",
            "pos": [0.0, 12.0],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [1.5, 12.0],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [1.5, -0.0],
            "fixed": false
          },
          {
            "id": "l3.end",
            "pos": [2.75, -0.0],
            "fixed": false
          },
          {
            "id": "l4.end",
            "pos": [2.75, -3.0],
            "fixed": false
          },
          {
            "id": "l5.end",
            "pos": [0.0, -3.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l5",
            "type": "line",
            "a": 5,
            "b": 6,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l6",
            "type": "line",
            "a": 6,
            "b": 1,
            "construction": false,
            "fixed": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "fix",
            "p": 1
          },
          {
            "id": "k2",
            "type": "fix",
            "p": 2
          },
          {
            "id": "k3",
            "type": "fix",
            "p": 3
          },
          {
            "id": "k4",
            "type": "fix",
            "p": 4
          },
          {
            "id": "k5",
            "type": "fix",
            "p": 5
          },
          {
            "id": "k6",
            "type": "fix",
            "p": 6
          }
        ],
        "counters": {
          "k": 6,
          "l": 6
        }
      }
    },
    {
      "id": 174,
      "name": "Revolve7",
      "suppressed": false,
      "body_names": [
        "Body7"
      ],
      "param_names": [
        "d256"
      ],
      "component": 171,
      "type": "revolve",
      "sketch": 173,
      "profiles": {
        "type": "all"
      },
      "axis": {
        "type": "sketch_axis",
        "axis": "y"
      },
      "angle": "360 deg",
      "operation": "new_body",
      "convention": "sketch_normal",
      "join_profile_arcs": true
    },
    {
      "id": 175,
      "name": "Sketch14",
      "suppressed": false,
      "param_names": [
        "d257"
      ],
      "component": 171,
      "type": "sketch",
      "plane": {
        "type": "offset",
        "base": {
          "type": "origin",
          "name": "XY"
        },
        "distance": "3 mm"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "p1",
            "pos": [-0.7216878364870318, 1.25],
            "fixed": false
          },
          {
            "id": "p2",
            "pos": [-1.4433756729740643, 1.7676253978748447e-16],
            "fixed": false
          },
          {
            "id": "p3",
            "pos": [-0.7216878364870328, -1.2499999999999998],
            "fixed": false
          },
          {
            "id": "p4",
            "pos": [0.7216878364870312, -1.2500000000000004],
            "fixed": false
          },
          {
            "id": "p5",
            "pos": [1.4433756729740643, -3.5352507957496894e-16],
            "fixed": false
          },
          {
            "id": "p6",
            "pos": [0.7216878364870317, 1.2500000000000002],
            "fixed": false
          },
          {
            "id": "c1.center",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "c2.center",
            "pos": [0.0, 0.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l5",
            "type": "line",
            "a": 5,
            "b": 6,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l6",
            "type": "line",
            "a": 6,
            "b": 1,
            "construction": false,
            "fixed": true
          },
          {
            "id": "c1",
            "type": "circle",
            "c": 7,
            "r": 1.25,
            "construction": true,
            "fixed": true
          },
          {
            "id": "c2",
            "type": "circle",
            "c": 8,
            "r": 1.4433756729740643,
            "construction": true,
            "fixed": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "equal",
            "a": 0,
            "b": 1
          },
          {
            "id": "k2",
            "type": "equal",
            "a": 1,
            "b": 2
          },
          {
            "id": "k3",
            "type": "equal",
            "a": 2,
            "b": 3
          },
          {
            "id": "k4",
            "type": "equal",
            "a": 3,
            "b": 4
          },
          {
            "id": "k5",
            "type": "equal",
            "a": 4,
            "b": 5
          },
          {
            "id": "k6",
            "type": "concentric",
            "a": 6,
            "b": 7
          },
          {
            "id": "k7",
            "type": "point_on_curve",
            "p": 1,
            "c": 7
          },
          {
            "id": "k8",
            "type": "point_on_curve",
            "p": 2,
            "c": 7
          },
          {
            "id": "k9",
            "type": "point_on_curve",
            "p": 3,
            "c": 7
          },
          {
            "id": "k10",
            "type": "point_on_curve",
            "p": 4,
            "c": 7
          },
          {
            "id": "k11",
            "type": "point_on_curve",
            "p": 5,
            "c": 7
          },
          {
            "id": "k12",
            "type": "point_on_curve",
            "p": 6,
            "c": 7
          },
          {
            "id": "k13",
            "type": "tangent",
            "a": 0,
            "b": 6
          },
          {
            "id": "k14",
            "type": "coincident",
            "p": 0,
            "q": 8
          },
          {
            "id": "k15",
            "type": "coincident",
            "p": 0,
            "q": 7
          },
          {
            "id": "k16",
            "type": "fix",
            "p": 1
          },
          {
            "id": "k17",
            "type": "fix",
            "p": 2
          },
          {
            "id": "k18",
            "type": "fix",
            "p": 3
          },
          {
            "id": "k19",
            "type": "fix",
            "p": 4
          },
          {
            "id": "k20",
            "type": "fix",
            "p": 5
          },
          {
            "id": "k21",
            "type": "fix",
            "p": 6
          },
          {
            "id": "k22",
            "type": "fix",
            "p": 7
          },
          {
            "id": "k23",
            "type": "fix",
            "p": 8
          }
        ],
        "counters": {
          "c": 2,
          "k": 23,
          "l": 6,
          "p": 6
        }
      }
    },
    {
      "id": 176,
      "name": "Extrude10",
      "suppressed": false,
      "param_names": [
        "d258"
      ],
      "component": 171,
      "type": "extrude",
      "sketch": 175,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "1.3 mm",
        "convention": "total_distance",
        "direction": "negative"
      },
      "operation": "cut"
    },
    {
      "id": 177,
      "name": "Thread7",
      "suppressed": false,
      "component": 171,
      "face_names": [
        "F174:side:l2"
      ],
      "type": "thread",
      "face": [1.5, 0.0, -6.0],
      "designation": "M3x0.5",
      "continuous_flanks": true
    },
    {
      "id": 180,
      "name": "Sketch15",
      "suppressed": false,
      "component": 178,
      "type": "sketch",
      "plane": {
        "type": "origin",
        "name": "XZ"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "l1.start",
            "pos": [0.0, 12.0],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [2.5, 12.0],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [2.5, -0.0],
            "fixed": false
          },
          {
            "id": "l3.end",
            "pos": [4.25, -0.0],
            "fixed": false
          },
          {
            "id": "l4.end",
            "pos": [4.25, -5.0],
            "fixed": false
          },
          {
            "id": "l5.end",
            "pos": [0.0, -5.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l5",
            "type": "line",
            "a": 5,
            "b": 6,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l6",
            "type": "line",
            "a": 6,
            "b": 1,
            "construction": false,
            "fixed": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "fix",
            "p": 1
          },
          {
            "id": "k2",
            "type": "fix",
            "p": 2
          },
          {
            "id": "k3",
            "type": "fix",
            "p": 3
          },
          {
            "id": "k4",
            "type": "fix",
            "p": 4
          },
          {
            "id": "k5",
            "type": "fix",
            "p": 5
          },
          {
            "id": "k6",
            "type": "fix",
            "p": 6
          }
        ],
        "counters": {
          "k": 6,
          "l": 6
        }
      }
    },
    {
      "id": 181,
      "name": "Revolve8",
      "suppressed": false,
      "body_names": [
        "Body8"
      ],
      "param_names": [
        "d259"
      ],
      "component": 178,
      "type": "revolve",
      "sketch": 180,
      "profiles": {
        "type": "all"
      },
      "axis": {
        "type": "sketch_axis",
        "axis": "y"
      },
      "angle": "360 deg",
      "operation": "new_body",
      "convention": "sketch_normal",
      "join_profile_arcs": true
    },
    {
      "id": 182,
      "name": "Sketch16",
      "suppressed": false,
      "param_names": [
        "d260"
      ],
      "component": 178,
      "type": "sketch",
      "plane": {
        "type": "offset",
        "base": {
          "type": "origin",
          "name": "XY"
        },
        "distance": "5 mm"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "p1",
            "pos": [-1.154700538379251, 2.0],
            "fixed": false
          },
          {
            "id": "p2",
            "pos": [-2.309401076758503, 2.8282006365997516e-16],
            "fixed": false
          },
          {
            "id": "p3",
            "pos": [-1.1547005383792526, -1.9999999999999996],
            "fixed": false
          },
          {
            "id": "p4",
            "pos": [1.15470053837925, -2.000000000000001],
            "fixed": false
          },
          {
            "id": "p5",
            "pos": [2.309401076758503, -5.656401273199503e-16],
            "fixed": false
          },
          {
            "id": "p6",
            "pos": [1.1547005383792508, 2.0000000000000004],
            "fixed": false
          },
          {
            "id": "c1.center",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "c2.center",
            "pos": [0.0, 0.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l5",
            "type": "line",
            "a": 5,
            "b": 6,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l6",
            "type": "line",
            "a": 6,
            "b": 1,
            "construction": false,
            "fixed": true
          },
          {
            "id": "c1",
            "type": "circle",
            "c": 7,
            "r": 2.0,
            "construction": true,
            "fixed": true
          },
          {
            "id": "c2",
            "type": "circle",
            "c": 8,
            "r": 2.309401076758503,
            "construction": true,
            "fixed": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "equal",
            "a": 0,
            "b": 1
          },
          {
            "id": "k2",
            "type": "equal",
            "a": 1,
            "b": 2
          },
          {
            "id": "k3",
            "type": "equal",
            "a": 2,
            "b": 3
          },
          {
            "id": "k4",
            "type": "equal",
            "a": 3,
            "b": 4
          },
          {
            "id": "k5",
            "type": "equal",
            "a": 4,
            "b": 5
          },
          {
            "id": "k6",
            "type": "concentric",
            "a": 6,
            "b": 7
          },
          {
            "id": "k7",
            "type": "point_on_curve",
            "p": 1,
            "c": 7
          },
          {
            "id": "k8",
            "type": "point_on_curve",
            "p": 2,
            "c": 7
          },
          {
            "id": "k9",
            "type": "point_on_curve",
            "p": 3,
            "c": 7
          },
          {
            "id": "k10",
            "type": "point_on_curve",
            "p": 4,
            "c": 7
          },
          {
            "id": "k11",
            "type": "point_on_curve",
            "p": 5,
            "c": 7
          },
          {
            "id": "k12",
            "type": "point_on_curve",
            "p": 6,
            "c": 7
          },
          {
            "id": "k13",
            "type": "tangent",
            "a": 0,
            "b": 6
          },
          {
            "id": "k14",
            "type": "coincident",
            "p": 0,
            "q": 8
          },
          {
            "id": "k15",
            "type": "coincident",
            "p": 0,
            "q": 7
          },
          {
            "id": "k16",
            "type": "fix",
            "p": 1
          },
          {
            "id": "k17",
            "type": "fix",
            "p": 2
          },
          {
            "id": "k18",
            "type": "fix",
            "p": 3
          },
          {
            "id": "k19",
            "type": "fix",
            "p": 4
          },
          {
            "id": "k20",
            "type": "fix",
            "p": 5
          },
          {
            "id": "k21",
            "type": "fix",
            "p": 6
          },
          {
            "id": "k22",
            "type": "fix",
            "p": 7
          },
          {
            "id": "k23",
            "type": "fix",
            "p": 8
          }
        ],
        "counters": {
          "c": 2,
          "k": 23,
          "l": 6,
          "p": 6
        }
      }
    },
    {
      "id": 183,
      "name": "Extrude11",
      "suppressed": false,
      "param_names": [
        "d261"
      ],
      "component": 178,
      "type": "extrude",
      "sketch": 182,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "2.5 mm",
        "convention": "total_distance",
        "direction": "negative"
      },
      "operation": "cut"
    },
    {
      "id": 184,
      "name": "Thread8",
      "suppressed": false,
      "component": 178,
      "face_names": [
        "F181:side:l2"
      ],
      "type": "thread",
      "face": [2.5, 0.0, -6.0],
      "designation": "M5x0.8",
      "continuous_flanks": true
    },
    {
      "id": 187,
      "name": "Sketch17",
      "suppressed": false,
      "component": 185,
      "type": "sketch",
      "plane": {
        "type": "origin",
        "name": "XZ"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "l1.start",
            "pos": [0.0, 12.0],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [2.5, 12.0],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [2.5, -0.0],
            "fixed": false
          },
          {
            "id": "l3.end",
            "pos": [4.25, -0.0],
            "fixed": false
          },
          {
            "id": "l4.end",
            "pos": [4.25, -5.0],
            "fixed": false
          },
          {
            "id": "l5.end",
            "pos": [0.0, -5.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l5",
            "type": "line",
            "a": 5,
            "b": 6,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l6",
            "type": "line",
            "a": 6,
            "b": 1,
            "construction": false,
            "fixed": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "fix",
            "p": 1
          },
          {
            "id": "k2",
            "type": "fix",
            "p": 2
          },
          {
            "id": "k3",
            "type": "fix",
            "p": 3
          },
          {
            "id": "k4",
            "type": "fix",
            "p": 4
          },
          {
            "id": "k5",
            "type": "fix",
            "p": 5
          },
          {
            "id": "k6",
            "type": "fix",
            "p": 6
          }
        ],
        "counters": {
          "k": 6,
          "l": 6
        }
      }
    },
    {
      "id": 188,
      "name": "Revolve9",
      "suppressed": false,
      "body_names": [
        "Body9"
      ],
      "param_names": [
        "d262"
      ],
      "component": 185,
      "type": "revolve",
      "sketch": 187,
      "profiles": {
        "type": "all"
      },
      "axis": {
        "type": "sketch_axis",
        "axis": "y"
      },
      "angle": "360 deg",
      "operation": "new_body",
      "convention": "sketch_normal",
      "join_profile_arcs": true
    },
    {
      "id": 189,
      "name": "Sketch18",
      "suppressed": false,
      "param_names": [
        "d263"
      ],
      "component": 185,
      "type": "sketch",
      "plane": {
        "type": "offset",
        "base": {
          "type": "origin",
          "name": "XY"
        },
        "distance": "5 mm"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "p1",
            "pos": [-1.154700538379251, 2.0],
            "fixed": false
          },
          {
            "id": "p2",
            "pos": [-2.309401076758503, 2.8282006365997516e-16],
            "fixed": false
          },
          {
            "id": "p3",
            "pos": [-1.1547005383792526, -1.9999999999999996],
            "fixed": false
          },
          {
            "id": "p4",
            "pos": [1.15470053837925, -2.000000000000001],
            "fixed": false
          },
          {
            "id": "p5",
            "pos": [2.309401076758503, -5.656401273199503e-16],
            "fixed": false
          },
          {
            "id": "p6",
            "pos": [1.1547005383792508, 2.0000000000000004],
            "fixed": false
          },
          {
            "id": "c1.center",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "c2.center",
            "pos": [0.0, 0.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l5",
            "type": "line",
            "a": 5,
            "b": 6,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l6",
            "type": "line",
            "a": 6,
            "b": 1,
            "construction": false,
            "fixed": true
          },
          {
            "id": "c1",
            "type": "circle",
            "c": 7,
            "r": 2.0,
            "construction": true,
            "fixed": true
          },
          {
            "id": "c2",
            "type": "circle",
            "c": 8,
            "r": 2.309401076758503,
            "construction": true,
            "fixed": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "equal",
            "a": 0,
            "b": 1
          },
          {
            "id": "k2",
            "type": "equal",
            "a": 1,
            "b": 2
          },
          {
            "id": "k3",
            "type": "equal",
            "a": 2,
            "b": 3
          },
          {
            "id": "k4",
            "type": "equal",
            "a": 3,
            "b": 4
          },
          {
            "id": "k5",
            "type": "equal",
            "a": 4,
            "b": 5
          },
          {
            "id": "k6",
            "type": "concentric",
            "a": 6,
            "b": 7
          },
          {
            "id": "k7",
            "type": "point_on_curve",
            "p": 1,
            "c": 7
          },
          {
            "id": "k8",
            "type": "point_on_curve",
            "p": 2,
            "c": 7
          },
          {
            "id": "k9",
            "type": "point_on_curve",
            "p": 3,
            "c": 7
          },
          {
            "id": "k10",
            "type": "point_on_curve",
            "p": 4,
            "c": 7
          },
          {
            "id": "k11",
            "type": "point_on_curve",
            "p": 5,
            "c": 7
          },
          {
            "id": "k12",
            "type": "point_on_curve",
            "p": 6,
            "c": 7
          },
          {
            "id": "k13",
            "type": "tangent",
            "a": 0,
            "b": 6
          },
          {
            "id": "k14",
            "type": "coincident",
            "p": 0,
            "q": 8
          },
          {
            "id": "k15",
            "type": "coincident",
            "p": 0,
            "q": 7
          },
          {
            "id": "k16",
            "type": "fix",
            "p": 1
          },
          {
            "id": "k17",
            "type": "fix",
            "p": 2
          },
          {
            "id": "k18",
            "type": "fix",
            "p": 3
          },
          {
            "id": "k19",
            "type": "fix",
            "p": 4
          },
          {
            "id": "k20",
            "type": "fix",
            "p": 5
          },
          {
            "id": "k21",
            "type": "fix",
            "p": 6
          },
          {
            "id": "k22",
            "type": "fix",
            "p": 7
          },
          {
            "id": "k23",
            "type": "fix",
            "p": 8
          }
        ],
        "counters": {
          "c": 2,
          "k": 23,
          "l": 6,
          "p": 6
        }
      }
    },
    {
      "id": 190,
      "name": "Extrude12",
      "suppressed": false,
      "param_names": [
        "d264"
      ],
      "component": 185,
      "type": "extrude",
      "sketch": 189,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "2.5 mm",
        "convention": "total_distance",
        "direction": "negative"
      },
      "operation": "cut"
    },
    {
      "id": 191,
      "name": "Thread9",
      "suppressed": false,
      "component": 185,
      "face_names": [
        "F188:side:l2"
      ],
      "type": "thread",
      "face": [2.5, 0.0, -6.0],
      "designation": "M5x0.8",
      "continuous_flanks": true
    },
    {
      "id": 194,
      "name": "Sketch19",
      "suppressed": false,
      "component": 192,
      "type": "sketch",
      "plane": {
        "type": "origin",
        "name": "XZ"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "l1.start",
            "pos": [0.0, 12.0],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [2.5, 12.0],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [2.5, -0.0],
            "fixed": false
          },
          {
            "id": "l3.end",
            "pos": [4.25, -0.0],
            "fixed": false
          },
          {
            "id": "l4.end",
            "pos": [4.25, -5.0],
            "fixed": false
          },
          {
            "id": "l5.end",
            "pos": [0.0, -5.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l5",
            "type": "line",
            "a": 5,
            "b": 6,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l6",
            "type": "line",
            "a": 6,
            "b": 1,
            "construction": false,
            "fixed": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "fix",
            "p": 1
          },
          {
            "id": "k2",
            "type": "fix",
            "p": 2
          },
          {
            "id": "k3",
            "type": "fix",
            "p": 3
          },
          {
            "id": "k4",
            "type": "fix",
            "p": 4
          },
          {
            "id": "k5",
            "type": "fix",
            "p": 5
          },
          {
            "id": "k6",
            "type": "fix",
            "p": 6
          }
        ],
        "counters": {
          "k": 6,
          "l": 6
        }
      }
    },
    {
      "id": 195,
      "name": "Revolve10",
      "suppressed": false,
      "body_names": [
        "Body10"
      ],
      "param_names": [
        "d265"
      ],
      "component": 192,
      "type": "revolve",
      "sketch": 194,
      "profiles": {
        "type": "all"
      },
      "axis": {
        "type": "sketch_axis",
        "axis": "y"
      },
      "angle": "360 deg",
      "operation": "new_body",
      "convention": "sketch_normal",
      "join_profile_arcs": true
    },
    {
      "id": 196,
      "name": "Sketch20",
      "suppressed": false,
      "param_names": [
        "d266"
      ],
      "component": 192,
      "type": "sketch",
      "plane": {
        "type": "offset",
        "base": {
          "type": "origin",
          "name": "XY"
        },
        "distance": "5 mm"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "p1",
            "pos": [-1.154700538379251, 2.0],
            "fixed": false
          },
          {
            "id": "p2",
            "pos": [-2.309401076758503, 2.8282006365997516e-16],
            "fixed": false
          },
          {
            "id": "p3",
            "pos": [-1.1547005383792526, -1.9999999999999996],
            "fixed": false
          },
          {
            "id": "p4",
            "pos": [1.15470053837925, -2.000000000000001],
            "fixed": false
          },
          {
            "id": "p5",
            "pos": [2.309401076758503, -5.656401273199503e-16],
            "fixed": false
          },
          {
            "id": "p6",
            "pos": [1.1547005383792508, 2.0000000000000004],
            "fixed": false
          },
          {
            "id": "c1.center",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "c2.center",
            "pos": [0.0, 0.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l5",
            "type": "line",
            "a": 5,
            "b": 6,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l6",
            "type": "line",
            "a": 6,
            "b": 1,
            "construction": false,
            "fixed": true
          },
          {
            "id": "c1",
            "type": "circle",
            "c": 7,
            "r": 2.0,
            "construction": true,
            "fixed": true
          },
          {
            "id": "c2",
            "type": "circle",
            "c": 8,
            "r": 2.309401076758503,
            "construction": true,
            "fixed": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "equal",
            "a": 0,
            "b": 1
          },
          {
            "id": "k2",
            "type": "equal",
            "a": 1,
            "b": 2
          },
          {
            "id": "k3",
            "type": "equal",
            "a": 2,
            "b": 3
          },
          {
            "id": "k4",
            "type": "equal",
            "a": 3,
            "b": 4
          },
          {
            "id": "k5",
            "type": "equal",
            "a": 4,
            "b": 5
          },
          {
            "id": "k6",
            "type": "concentric",
            "a": 6,
            "b": 7
          },
          {
            "id": "k7",
            "type": "point_on_curve",
            "p": 1,
            "c": 7
          },
          {
            "id": "k8",
            "type": "point_on_curve",
            "p": 2,
            "c": 7
          },
          {
            "id": "k9",
            "type": "point_on_curve",
            "p": 3,
            "c": 7
          },
          {
            "id": "k10",
            "type": "point_on_curve",
            "p": 4,
            "c": 7
          },
          {
            "id": "k11",
            "type": "point_on_curve",
            "p": 5,
            "c": 7
          },
          {
            "id": "k12",
            "type": "point_on_curve",
            "p": 6,
            "c": 7
          },
          {
            "id": "k13",
            "type": "tangent",
            "a": 0,
            "b": 6
          },
          {
            "id": "k14",
            "type": "coincident",
            "p": 0,
            "q": 8
          },
          {
            "id": "k15",
            "type": "coincident",
            "p": 0,
            "q": 7
          },
          {
            "id": "k16",
            "type": "fix",
            "p": 1
          },
          {
            "id": "k17",
            "type": "fix",
            "p": 2
          },
          {
            "id": "k18",
            "type": "fix",
            "p": 3
          },
          {
            "id": "k19",
            "type": "fix",
            "p": 4
          },
          {
            "id": "k20",
            "type": "fix",
            "p": 5
          },
          {
            "id": "k21",
            "type": "fix",
            "p": 6
          },
          {
            "id": "k22",
            "type": "fix",
            "p": 7
          },
          {
            "id": "k23",
            "type": "fix",
            "p": 8
          }
        ],
        "counters": {
          "c": 2,
          "k": 23,
          "l": 6,
          "p": 6
        }
      }
    },
    {
      "id": 197,
      "name": "Extrude13",
      "suppressed": false,
      "param_names": [
        "d267"
      ],
      "component": 192,
      "type": "extrude",
      "sketch": 196,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "2.5 mm",
        "convention": "total_distance",
        "direction": "negative"
      },
      "operation": "cut"
    },
    {
      "id": 198,
      "name": "Thread10",
      "suppressed": false,
      "component": 192,
      "face_names": [
        "F195:side:l2"
      ],
      "type": "thread",
      "face": [2.5, 0.0, -6.0],
      "designation": "M5x0.8",
      "continuous_flanks": true
    },
    {
      "id": 201,
      "name": "Sketch21",
      "suppressed": false,
      "component": 199,
      "type": "sketch",
      "plane": {
        "type": "origin",
        "name": "XZ"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "l1.start",
            "pos": [0.0, 12.0],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [2.5, 12.0],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [2.5, -0.0],
            "fixed": false
          },
          {
            "id": "l3.end",
            "pos": [4.25, -0.0],
            "fixed": false
          },
          {
            "id": "l4.end",
            "pos": [4.25, -5.0],
            "fixed": false
          },
          {
            "id": "l5.end",
            "pos": [0.0, -5.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l5",
            "type": "line",
            "a": 5,
            "b": 6,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l6",
            "type": "line",
            "a": 6,
            "b": 1,
            "construction": false,
            "fixed": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "fix",
            "p": 1
          },
          {
            "id": "k2",
            "type": "fix",
            "p": 2
          },
          {
            "id": "k3",
            "type": "fix",
            "p": 3
          },
          {
            "id": "k4",
            "type": "fix",
            "p": 4
          },
          {
            "id": "k5",
            "type": "fix",
            "p": 5
          },
          {
            "id": "k6",
            "type": "fix",
            "p": 6
          }
        ],
        "counters": {
          "k": 6,
          "l": 6
        }
      }
    },
    {
      "id": 202,
      "name": "Revolve11",
      "suppressed": false,
      "body_names": [
        "Body11"
      ],
      "param_names": [
        "d268"
      ],
      "component": 199,
      "type": "revolve",
      "sketch": 201,
      "profiles": {
        "type": "all"
      },
      "axis": {
        "type": "sketch_axis",
        "axis": "y"
      },
      "angle": "360 deg",
      "operation": "new_body",
      "convention": "sketch_normal",
      "join_profile_arcs": true
    },
    {
      "id": 203,
      "name": "Sketch22",
      "suppressed": false,
      "param_names": [
        "d269"
      ],
      "component": 199,
      "type": "sketch",
      "plane": {
        "type": "offset",
        "base": {
          "type": "origin",
          "name": "XY"
        },
        "distance": "5 mm"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "p1",
            "pos": [-1.154700538379251, 2.0],
            "fixed": false
          },
          {
            "id": "p2",
            "pos": [-2.309401076758503, 2.8282006365997516e-16],
            "fixed": false
          },
          {
            "id": "p3",
            "pos": [-1.1547005383792526, -1.9999999999999996],
            "fixed": false
          },
          {
            "id": "p4",
            "pos": [1.15470053837925, -2.000000000000001],
            "fixed": false
          },
          {
            "id": "p5",
            "pos": [2.309401076758503, -5.656401273199503e-16],
            "fixed": false
          },
          {
            "id": "p6",
            "pos": [1.1547005383792508, 2.0000000000000004],
            "fixed": false
          },
          {
            "id": "c1.center",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "c2.center",
            "pos": [0.0, 0.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l5",
            "type": "line",
            "a": 5,
            "b": 6,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l6",
            "type": "line",
            "a": 6,
            "b": 1,
            "construction": false,
            "fixed": true
          },
          {
            "id": "c1",
            "type": "circle",
            "c": 7,
            "r": 2.0,
            "construction": true,
            "fixed": true
          },
          {
            "id": "c2",
            "type": "circle",
            "c": 8,
            "r": 2.309401076758503,
            "construction": true,
            "fixed": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "equal",
            "a": 0,
            "b": 1
          },
          {
            "id": "k2",
            "type": "equal",
            "a": 1,
            "b": 2
          },
          {
            "id": "k3",
            "type": "equal",
            "a": 2,
            "b": 3
          },
          {
            "id": "k4",
            "type": "equal",
            "a": 3,
            "b": 4
          },
          {
            "id": "k5",
            "type": "equal",
            "a": 4,
            "b": 5
          },
          {
            "id": "k6",
            "type": "concentric",
            "a": 6,
            "b": 7
          },
          {
            "id": "k7",
            "type": "point_on_curve",
            "p": 1,
            "c": 7
          },
          {
            "id": "k8",
            "type": "point_on_curve",
            "p": 2,
            "c": 7
          },
          {
            "id": "k9",
            "type": "point_on_curve",
            "p": 3,
            "c": 7
          },
          {
            "id": "k10",
            "type": "point_on_curve",
            "p": 4,
            "c": 7
          },
          {
            "id": "k11",
            "type": "point_on_curve",
            "p": 5,
            "c": 7
          },
          {
            "id": "k12",
            "type": "point_on_curve",
            "p": 6,
            "c": 7
          },
          {
            "id": "k13",
            "type": "tangent",
            "a": 0,
            "b": 6
          },
          {
            "id": "k14",
            "type": "coincident",
            "p": 0,
            "q": 8
          },
          {
            "id": "k15",
            "type": "coincident",
            "p": 0,
            "q": 7
          },
          {
            "id": "k16",
            "type": "fix",
            "p": 1
          },
          {
            "id": "k17",
            "type": "fix",
            "p": 2
          },
          {
            "id": "k18",
            "type": "fix",
            "p": 3
          },
          {
            "id": "k19",
            "type": "fix",
            "p": 4
          },
          {
            "id": "k20",
            "type": "fix",
            "p": 5
          },
          {
            "id": "k21",
            "type": "fix",
            "p": 6
          },
          {
            "id": "k22",
            "type": "fix",
            "p": 7
          },
          {
            "id": "k23",
            "type": "fix",
            "p": 8
          }
        ],
        "counters": {
          "c": 2,
          "k": 23,
          "l": 6,
          "p": 6
        }
      }
    },
    {
      "id": 204,
      "name": "Extrude14",
      "suppressed": false,
      "param_names": [
        "d270"
      ],
      "component": 199,
      "type": "extrude",
      "sketch": 203,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "2.5 mm",
        "convention": "total_distance",
        "direction": "negative"
      },
      "operation": "cut"
    },
    {
      "id": 205,
      "name": "Thread11",
      "suppressed": false,
      "component": 199,
      "face_names": [
        "F202:side:l2"
      ],
      "type": "thread",
      "face": [2.5, 0.0, -6.0],
      "designation": "M5x0.8",
      "continuous_flanks": true
    },
    {
      "id": 208,
      "name": "Sketch23",
      "suppressed": false,
      "component": 206,
      "type": "sketch",
      "plane": {
        "type": "origin",
        "name": "XZ"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "l1.start",
            "pos": [2.8, -3.3],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [0.0, -3.3],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [0.0, 10.0],
            "fixed": false
          },
          {
            "id": "l3.end",
            "pos": [3.0, 10.0],
            "fixed": false
          },
          {
            "id": "l4.end",
            "pos": [3.0, -0.0],
            "fixed": false
          },
          {
            "id": "l5.end",
            "pos": [5.25, -0.0],
            "fixed": false
          },
          {
            "id": "l6.end",
            "pos": [5.25, -0.49499999999999994],
            "fixed": false
          },
          {
            "id": "a1.center",
            "pos": [-3.0269840889596492e-15, 1.6180971479500912],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l5",
            "type": "line",
            "a": 5,
            "b": 6,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l6",
            "type": "line",
            "a": 6,
            "b": 7,
            "construction": false,
            "fixed": true
          },
          {
            "id": "a1",
            "type": "arc",
            "c": 8,
            "a": 1,
            "b": 7,
            "construction": false,
            "reversed": true,
            "fixed": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "fix",
            "p": 1
          },
          {
            "id": "k2",
            "type": "fix",
            "p": 2
          },
          {
            "id": "k3",
            "type": "fix",
            "p": 3
          },
          {
            "id": "k4",
            "type": "fix",
            "p": 4
          },
          {
            "id": "k5",
            "type": "fix",
            "p": 5
          },
          {
            "id": "k6",
            "type": "fix",
            "p": 6
          },
          {
            "id": "k7",
            "type": "fix",
            "p": 7
          },
          {
            "id": "k8",
            "type": "fix",
            "p": 8
          }
        ],
        "counters": {
          "a": 1,
          "k": 8,
          "l": 6
        }
      }
    },
    {
      "id": 209,
      "name": "Revolve12",
      "suppressed": false,
      "body_names": [
        "Body12"
      ],
      "param_names": [
        "d271"
      ],
      "component": 206,
      "type": "revolve",
      "sketch": 208,
      "profiles": {
        "type": "all"
      },
      "axis": {
        "type": "sketch_axis",
        "axis": "y"
      },
      "angle": "360 deg",
      "operation": "new_body",
      "convention": "sketch_normal",
      "join_profile_arcs": true
    },
    {
      "id": 210,
      "name": "Sketch24",
      "suppressed": false,
      "param_names": [
        "d272"
      ],
      "component": 206,
      "type": "sketch",
      "plane": {
        "type": "offset",
        "base": {
          "type": "origin",
          "name": "XY"
        },
        "distance": "3.3 mm"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "p1",
            "pos": [-1.154700538379251, 2.0],
            "fixed": false
          },
          {
            "id": "p2",
            "pos": [-2.309401076758503, 2.8282006365997516e-16],
            "fixed": false
          },
          {
            "id": "p3",
            "pos": [-1.1547005383792526, -1.9999999999999996],
            "fixed": false
          },
          {
            "id": "p4",
            "pos": [1.15470053837925, -2.000000000000001],
            "fixed": false
          },
          {
            "id": "p5",
            "pos": [2.309401076758503, -5.656401273199503e-16],
            "fixed": false
          },
          {
            "id": "p6",
            "pos": [1.1547005383792508, 2.0000000000000004],
            "fixed": false
          },
          {
            "id": "c1.center",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "c2.center",
            "pos": [0.0, 0.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l5",
            "type": "line",
            "a": 5,
            "b": 6,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l6",
            "type": "line",
            "a": 6,
            "b": 1,
            "construction": false,
            "fixed": true
          },
          {
            "id": "c1",
            "type": "circle",
            "c": 7,
            "r": 2.0,
            "construction": true,
            "fixed": true
          },
          {
            "id": "c2",
            "type": "circle",
            "c": 8,
            "r": 2.309401076758503,
            "construction": true,
            "fixed": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "equal",
            "a": 0,
            "b": 1
          },
          {
            "id": "k2",
            "type": "equal",
            "a": 1,
            "b": 2
          },
          {
            "id": "k3",
            "type": "equal",
            "a": 2,
            "b": 3
          },
          {
            "id": "k4",
            "type": "equal",
            "a": 3,
            "b": 4
          },
          {
            "id": "k5",
            "type": "equal",
            "a": 4,
            "b": 5
          },
          {
            "id": "k6",
            "type": "concentric",
            "a": 6,
            "b": 7
          },
          {
            "id": "k7",
            "type": "point_on_curve",
            "p": 1,
            "c": 7
          },
          {
            "id": "k8",
            "type": "point_on_curve",
            "p": 2,
            "c": 7
          },
          {
            "id": "k9",
            "type": "point_on_curve",
            "p": 3,
            "c": 7
          },
          {
            "id": "k10",
            "type": "point_on_curve",
            "p": 4,
            "c": 7
          },
          {
            "id": "k11",
            "type": "point_on_curve",
            "p": 5,
            "c": 7
          },
          {
            "id": "k12",
            "type": "point_on_curve",
            "p": 6,
            "c": 7
          },
          {
            "id": "k13",
            "type": "tangent",
            "a": 0,
            "b": 6
          },
          {
            "id": "k14",
            "type": "coincident",
            "p": 0,
            "q": 8
          },
          {
            "id": "k15",
            "type": "coincident",
            "p": 0,
            "q": 7
          },
          {
            "id": "k16",
            "type": "fix",
            "p": 1
          },
          {
            "id": "k17",
            "type": "fix",
            "p": 2
          },
          {
            "id": "k18",
            "type": "fix",
            "p": 3
          },
          {
            "id": "k19",
            "type": "fix",
            "p": 4
          },
          {
            "id": "k20",
            "type": "fix",
            "p": 5
          },
          {
            "id": "k21",
            "type": "fix",
            "p": 6
          },
          {
            "id": "k22",
            "type": "fix",
            "p": 7
          },
          {
            "id": "k23",
            "type": "fix",
            "p": 8
          }
        ],
        "counters": {
          "c": 2,
          "k": 23,
          "l": 6,
          "p": 6
        }
      }
    },
    {
      "id": 211,
      "name": "Extrude15",
      "suppressed": false,
      "param_names": [
        "d273"
      ],
      "component": 206,
      "type": "extrude",
      "sketch": 210,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "2.08 mm",
        "convention": "total_distance",
        "direction": "negative"
      },
      "operation": "cut"
    },
    {
      "id": 212,
      "name": "Thread12",
      "suppressed": false,
      "component": 206,
      "face_names": [
        "F209:side:l4"
      ],
      "type": "thread",
      "face": [3.0, 0.0, -5.0],
      "designation": "M6x1",
      "continuous_flanks": true
    },
    {
      "id": 215,
      "name": "Sketch25",
      "suppressed": false,
      "component": 213,
      "type": "sketch",
      "plane": {
        "type": "origin",
        "name": "XZ"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "l1.start",
            "pos": [2.8, -3.3],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [0.0, -3.3],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [0.0, 10.0],
            "fixed": false
          },
          {
            "id": "l3.end",
            "pos": [3.0, 10.0],
            "fixed": false
          },
          {
            "id": "l4.end",
            "pos": [3.0, -0.0],
            "fixed": false
          },
          {
            "id": "l5.end",
            "pos": [5.25, -0.0],
            "fixed": false
          },
          {
            "id": "l6.end",
            "pos": [5.25, -0.49499999999999994],
            "fixed": false
          },
          {
            "id": "a1.center",
            "pos": [-3.0269840889596492e-15, 1.6180971479500912],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l5",
            "type": "line",
            "a": 5,
            "b": 6,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l6",
            "type": "line",
            "a": 6,
            "b": 7,
            "construction": false,
            "fixed": true
          },
          {
            "id": "a1",
            "type": "arc",
            "c": 8,
            "a": 1,
            "b": 7,
            "construction": false,
            "reversed": true,
            "fixed": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "fix",
            "p": 1
          },
          {
            "id": "k2",
            "type": "fix",
            "p": 2
          },
          {
            "id": "k3",
            "type": "fix",
            "p": 3
          },
          {
            "id": "k4",
            "type": "fix",
            "p": 4
          },
          {
            "id": "k5",
            "type": "fix",
            "p": 5
          },
          {
            "id": "k6",
            "type": "fix",
            "p": 6
          },
          {
            "id": "k7",
            "type": "fix",
            "p": 7
          },
          {
            "id": "k8",
            "type": "fix",
            "p": 8
          }
        ],
        "counters": {
          "a": 1,
          "k": 8,
          "l": 6
        }
      }
    },
    {
      "id": 216,
      "name": "Revolve13",
      "suppressed": false,
      "body_names": [
        "Body13"
      ],
      "param_names": [
        "d274"
      ],
      "component": 213,
      "type": "revolve",
      "sketch": 215,
      "profiles": {
        "type": "all"
      },
      "axis": {
        "type": "sketch_axis",
        "axis": "y"
      },
      "angle": "360 deg",
      "operation": "new_body",
      "convention": "sketch_normal",
      "join_profile_arcs": true
    },
    {
      "id": 217,
      "name": "Sketch26",
      "suppressed": false,
      "param_names": [
        "d275"
      ],
      "component": 213,
      "type": "sketch",
      "plane": {
        "type": "offset",
        "base": {
          "type": "origin",
          "name": "XY"
        },
        "distance": "3.3 mm"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "p1",
            "pos": [-1.154700538379251, 2.0],
            "fixed": false
          },
          {
            "id": "p2",
            "pos": [-2.309401076758503, 2.8282006365997516e-16],
            "fixed": false
          },
          {
            "id": "p3",
            "pos": [-1.1547005383792526, -1.9999999999999996],
            "fixed": false
          },
          {
            "id": "p4",
            "pos": [1.15470053837925, -2.000000000000001],
            "fixed": false
          },
          {
            "id": "p5",
            "pos": [2.309401076758503, -5.656401273199503e-16],
            "fixed": false
          },
          {
            "id": "p6",
            "pos": [1.1547005383792508, 2.0000000000000004],
            "fixed": false
          },
          {
            "id": "c1.center",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "c2.center",
            "pos": [0.0, 0.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l5",
            "type": "line",
            "a": 5,
            "b": 6,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l6",
            "type": "line",
            "a": 6,
            "b": 1,
            "construction": false,
            "fixed": true
          },
          {
            "id": "c1",
            "type": "circle",
            "c": 7,
            "r": 2.0,
            "construction": true,
            "fixed": true
          },
          {
            "id": "c2",
            "type": "circle",
            "c": 8,
            "r": 2.309401076758503,
            "construction": true,
            "fixed": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "equal",
            "a": 0,
            "b": 1
          },
          {
            "id": "k2",
            "type": "equal",
            "a": 1,
            "b": 2
          },
          {
            "id": "k3",
            "type": "equal",
            "a": 2,
            "b": 3
          },
          {
            "id": "k4",
            "type": "equal",
            "a": 3,
            "b": 4
          },
          {
            "id": "k5",
            "type": "equal",
            "a": 4,
            "b": 5
          },
          {
            "id": "k6",
            "type": "concentric",
            "a": 6,
            "b": 7
          },
          {
            "id": "k7",
            "type": "point_on_curve",
            "p": 1,
            "c": 7
          },
          {
            "id": "k8",
            "type": "point_on_curve",
            "p": 2,
            "c": 7
          },
          {
            "id": "k9",
            "type": "point_on_curve",
            "p": 3,
            "c": 7
          },
          {
            "id": "k10",
            "type": "point_on_curve",
            "p": 4,
            "c": 7
          },
          {
            "id": "k11",
            "type": "point_on_curve",
            "p": 5,
            "c": 7
          },
          {
            "id": "k12",
            "type": "point_on_curve",
            "p": 6,
            "c": 7
          },
          {
            "id": "k13",
            "type": "tangent",
            "a": 0,
            "b": 6
          },
          {
            "id": "k14",
            "type": "coincident",
            "p": 0,
            "q": 8
          },
          {
            "id": "k15",
            "type": "coincident",
            "p": 0,
            "q": 7
          },
          {
            "id": "k16",
            "type": "fix",
            "p": 1
          },
          {
            "id": "k17",
            "type": "fix",
            "p": 2
          },
          {
            "id": "k18",
            "type": "fix",
            "p": 3
          },
          {
            "id": "k19",
            "type": "fix",
            "p": 4
          },
          {
            "id": "k20",
            "type": "fix",
            "p": 5
          },
          {
            "id": "k21",
            "type": "fix",
            "p": 6
          },
          {
            "id": "k22",
            "type": "fix",
            "p": 7
          },
          {
            "id": "k23",
            "type": "fix",
            "p": 8
          }
        ],
        "counters": {
          "c": 2,
          "k": 23,
          "l": 6,
          "p": 6
        }
      }
    },
    {
      "id": 218,
      "name": "Extrude16",
      "suppressed": false,
      "param_names": [
        "d276"
      ],
      "component": 213,
      "type": "extrude",
      "sketch": 217,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "2.08 mm",
        "convention": "total_distance",
        "direction": "negative"
      },
      "operation": "cut"
    },
    {
      "id": 219,
      "name": "Thread13",
      "suppressed": false,
      "component": 213,
      "face_names": [
        "F216:side:l4"
      ],
      "type": "thread",
      "face": [3.0, 0.0, -5.0],
      "designation": "M6x1",
      "continuous_flanks": true
    },
    {
      "id": 222,
      "name": "Sketch27",
      "suppressed": false,
      "component": 220,
      "type": "sketch",
      "plane": {
        "type": "origin",
        "name": "XZ"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "l1.start",
            "pos": [2.8, -3.3],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [0.0, -3.3],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [0.0, 10.0],
            "fixed": false
          },
          {
            "id": "l3.end",
            "pos": [3.0, 10.0],
            "fixed": false
          },
          {
            "id": "l4.end",
            "pos": [3.0, -0.0],
            "fixed": false
          },
          {
            "id": "l5.end",
            "pos": [5.25, -0.0],
            "fixed": false
          },
          {
            "id": "l6.end",
            "pos": [5.25, -0.49499999999999994],
            "fixed": false
          },
          {
            "id": "a1.center",
            "pos": [-3.0269840889596492e-15, 1.6180971479500912],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l5",
            "type": "line",
            "a": 5,
            "b": 6,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l6",
            "type": "line",
            "a": 6,
            "b": 7,
            "construction": false,
            "fixed": true
          },
          {
            "id": "a1",
            "type": "arc",
            "c": 8,
            "a": 1,
            "b": 7,
            "construction": false,
            "reversed": true,
            "fixed": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "fix",
            "p": 1
          },
          {
            "id": "k2",
            "type": "fix",
            "p": 2
          },
          {
            "id": "k3",
            "type": "fix",
            "p": 3
          },
          {
            "id": "k4",
            "type": "fix",
            "p": 4
          },
          {
            "id": "k5",
            "type": "fix",
            "p": 5
          },
          {
            "id": "k6",
            "type": "fix",
            "p": 6
          },
          {
            "id": "k7",
            "type": "fix",
            "p": 7
          },
          {
            "id": "k8",
            "type": "fix",
            "p": 8
          }
        ],
        "counters": {
          "a": 1,
          "k": 8,
          "l": 6
        }
      }
    },
    {
      "id": 223,
      "name": "Revolve14",
      "suppressed": false,
      "body_names": [
        "Body14"
      ],
      "param_names": [
        "d277"
      ],
      "component": 220,
      "type": "revolve",
      "sketch": 222,
      "profiles": {
        "type": "all"
      },
      "axis": {
        "type": "sketch_axis",
        "axis": "y"
      },
      "angle": "360 deg",
      "operation": "new_body",
      "convention": "sketch_normal",
      "join_profile_arcs": true
    },
    {
      "id": 224,
      "name": "Sketch28",
      "suppressed": false,
      "param_names": [
        "d278"
      ],
      "component": 220,
      "type": "sketch",
      "plane": {
        "type": "offset",
        "base": {
          "type": "origin",
          "name": "XY"
        },
        "distance": "3.3 mm"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "p1",
            "pos": [-1.154700538379251, 2.0],
            "fixed": false
          },
          {
            "id": "p2",
            "pos": [-2.309401076758503, 2.8282006365997516e-16],
            "fixed": false
          },
          {
            "id": "p3",
            "pos": [-1.1547005383792526, -1.9999999999999996],
            "fixed": false
          },
          {
            "id": "p4",
            "pos": [1.15470053837925, -2.000000000000001],
            "fixed": false
          },
          {
            "id": "p5",
            "pos": [2.309401076758503, -5.656401273199503e-16],
            "fixed": false
          },
          {
            "id": "p6",
            "pos": [1.1547005383792508, 2.0000000000000004],
            "fixed": false
          },
          {
            "id": "c1.center",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "c2.center",
            "pos": [0.0, 0.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l5",
            "type": "line",
            "a": 5,
            "b": 6,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l6",
            "type": "line",
            "a": 6,
            "b": 1,
            "construction": false,
            "fixed": true
          },
          {
            "id": "c1",
            "type": "circle",
            "c": 7,
            "r": 2.0,
            "construction": true,
            "fixed": true
          },
          {
            "id": "c2",
            "type": "circle",
            "c": 8,
            "r": 2.309401076758503,
            "construction": true,
            "fixed": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "equal",
            "a": 0,
            "b": 1
          },
          {
            "id": "k2",
            "type": "equal",
            "a": 1,
            "b": 2
          },
          {
            "id": "k3",
            "type": "equal",
            "a": 2,
            "b": 3
          },
          {
            "id": "k4",
            "type": "equal",
            "a": 3,
            "b": 4
          },
          {
            "id": "k5",
            "type": "equal",
            "a": 4,
            "b": 5
          },
          {
            "id": "k6",
            "type": "concentric",
            "a": 6,
            "b": 7
          },
          {
            "id": "k7",
            "type": "point_on_curve",
            "p": 1,
            "c": 7
          },
          {
            "id": "k8",
            "type": "point_on_curve",
            "p": 2,
            "c": 7
          },
          {
            "id": "k9",
            "type": "point_on_curve",
            "p": 3,
            "c": 7
          },
          {
            "id": "k10",
            "type": "point_on_curve",
            "p": 4,
            "c": 7
          },
          {
            "id": "k11",
            "type": "point_on_curve",
            "p": 5,
            "c": 7
          },
          {
            "id": "k12",
            "type": "point_on_curve",
            "p": 6,
            "c": 7
          },
          {
            "id": "k13",
            "type": "tangent",
            "a": 0,
            "b": 6
          },
          {
            "id": "k14",
            "type": "coincident",
            "p": 0,
            "q": 8
          },
          {
            "id": "k15",
            "type": "coincident",
            "p": 0,
            "q": 7
          },
          {
            "id": "k16",
            "type": "fix",
            "p": 1
          },
          {
            "id": "k17",
            "type": "fix",
            "p": 2
          },
          {
            "id": "k18",
            "type": "fix",
            "p": 3
          },
          {
            "id": "k19",
            "type": "fix",
            "p": 4
          },
          {
            "id": "k20",
            "type": "fix",
            "p": 5
          },
          {
            "id": "k21",
            "type": "fix",
            "p": 6
          },
          {
            "id": "k22",
            "type": "fix",
            "p": 7
          },
          {
            "id": "k23",
            "type": "fix",
            "p": 8
          }
        ],
        "counters": {
          "c": 2,
          "k": 23,
          "l": 6,
          "p": 6
        }
      }
    },
    {
      "id": 225,
      "name": "Extrude17",
      "suppressed": false,
      "param_names": [
        "d279"
      ],
      "component": 220,
      "type": "extrude",
      "sketch": 224,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "2.08 mm",
        "convention": "total_distance",
        "direction": "negative"
      },
      "operation": "cut"
    },
    {
      "id": 226,
      "name": "Thread14",
      "suppressed": false,
      "component": 220,
      "face_names": [
        "F223:side:l4"
      ],
      "type": "thread",
      "face": [3.0, 0.0, -5.0],
      "designation": "M6x1",
      "continuous_flanks": true
    },
    {
      "id": 229,
      "name": "Sketch29",
      "suppressed": false,
      "component": 227,
      "type": "sketch",
      "plane": {
        "type": "origin",
        "name": "XZ"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "l1.start",
            "pos": [0.0, 10.0],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [2.5, 10.0],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [2.5, 3.1],
            "fixed": false
          },
          {
            "id": "l3.end",
            "pos": [5.6, -0.0],
            "fixed": false
          },
          {
            "id": "l4.end",
            "pos": [0.0, 0.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l5",
            "type": "line",
            "a": 5,
            "b": 1,
            "construction": false,
            "fixed": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "coincident",
            "p": 0,
            "q": 5
          },
          {
            "id": "k2",
            "type": "fix",
            "p": 1
          },
          {
            "id": "k3",
            "type": "fix",
            "p": 2
          },
          {
            "id": "k4",
            "type": "fix",
            "p": 3
          },
          {
            "id": "k5",
            "type": "fix",
            "p": 4
          },
          {
            "id": "k6",
            "type": "fix",
            "p": 5
          }
        ],
        "counters": {
          "k": 6,
          "l": 5
        }
      }
    },
    {
      "id": 230,
      "name": "Revolve15",
      "suppressed": false,
      "body_names": [
        "Body15"
      ],
      "param_names": [
        "d280"
      ],
      "component": 227,
      "type": "revolve",
      "sketch": 229,
      "profiles": {
        "type": "all"
      },
      "axis": {
        "type": "sketch_axis",
        "axis": "y"
      },
      "angle": "360 deg",
      "operation": "new_body",
      "convention": "sketch_normal",
      "join_profile_arcs": true
    },
    {
      "id": 231,
      "name": "Sketch30",
      "suppressed": false,
      "param_names": [
        "d281"
      ],
      "component": 227,
      "type": "sketch",
      "plane": {
        "type": "offset",
        "base": {
          "type": "origin",
          "name": "XY"
        },
        "distance": "0 mm"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "p1",
            "pos": [-0.8660254037844383, 1.5],
            "fixed": false
          },
          {
            "id": "p2",
            "pos": [-1.7320508075688772, 2.1211504774498136e-16],
            "fixed": false
          },
          {
            "id": "p3",
            "pos": [-0.8660254037844394, -1.4999999999999996],
            "fixed": false
          },
          {
            "id": "p4",
            "pos": [0.8660254037844375, -1.5000000000000007],
            "fixed": false
          },
          {
            "id": "p5",
            "pos": [1.7320508075688772, -4.242300954899627e-16],
            "fixed": false
          },
          {
            "id": "p6",
            "pos": [0.8660254037844382, 1.5000000000000002],
            "fixed": false
          },
          {
            "id": "c1.center",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "c2.center",
            "pos": [0.0, 0.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l5",
            "type": "line",
            "a": 5,
            "b": 6,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l6",
            "type": "line",
            "a": 6,
            "b": 1,
            "construction": false,
            "fixed": true
          },
          {
            "id": "c1",
            "type": "circle",
            "c": 7,
            "r": 1.5,
            "construction": true,
            "fixed": true
          },
          {
            "id": "c2",
            "type": "circle",
            "c": 8,
            "r": 1.7320508075688772,
            "construction": true,
            "fixed": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "equal",
            "a": 0,
            "b": 1
          },
          {
            "id": "k2",
            "type": "equal",
            "a": 1,
            "b": 2
          },
          {
            "id": "k3",
            "type": "equal",
            "a": 2,
            "b": 3
          },
          {
            "id": "k4",
            "type": "equal",
            "a": 3,
            "b": 4
          },
          {
            "id": "k5",
            "type": "equal",
            "a": 4,
            "b": 5
          },
          {
            "id": "k6",
            "type": "concentric",
            "a": 6,
            "b": 7
          },
          {
            "id": "k7",
            "type": "point_on_curve",
            "p": 1,
            "c": 7
          },
          {
            "id": "k8",
            "type": "point_on_curve",
            "p": 2,
            "c": 7
          },
          {
            "id": "k9",
            "type": "point_on_curve",
            "p": 3,
            "c": 7
          },
          {
            "id": "k10",
            "type": "point_on_curve",
            "p": 4,
            "c": 7
          },
          {
            "id": "k11",
            "type": "point_on_curve",
            "p": 5,
            "c": 7
          },
          {
            "id": "k12",
            "type": "point_on_curve",
            "p": 6,
            "c": 7
          },
          {
            "id": "k13",
            "type": "tangent",
            "a": 0,
            "b": 6
          },
          {
            "id": "k14",
            "type": "coincident",
            "p": 0,
            "q": 8
          },
          {
            "id": "k15",
            "type": "coincident",
            "p": 0,
            "q": 7
          },
          {
            "id": "k16",
            "type": "fix",
            "p": 1
          },
          {
            "id": "k17",
            "type": "fix",
            "p": 2
          },
          {
            "id": "k18",
            "type": "fix",
            "p": 3
          },
          {
            "id": "k19",
            "type": "fix",
            "p": 4
          },
          {
            "id": "k20",
            "type": "fix",
            "p": 5
          },
          {
            "id": "k21",
            "type": "fix",
            "p": 6
          },
          {
            "id": "k22",
            "type": "fix",
            "p": 7
          },
          {
            "id": "k23",
            "type": "fix",
            "p": 8
          }
        ],
        "counters": {
          "c": 2,
          "k": 23,
          "l": 6,
          "p": 6
        }
      }
    },
    {
      "id": 232,
      "name": "Extrude18",
      "suppressed": false,
      "param_names": [
        "d282"
      ],
      "component": 227,
      "type": "extrude",
      "sketch": 231,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "1.75 mm",
        "convention": "total_distance",
        "direction": "negative"
      },
      "operation": "cut"
    },
    {
      "id": 233,
      "name": "Thread15",
      "suppressed": false,
      "component": 227,
      "face_names": [
        "F230:side:l2"
      ],
      "type": "thread",
      "face": [2.5, 0.0, -6.55],
      "designation": "M5x0.8",
      "continuous_flanks": true
    },
    {
      "id": 236,
      "name": "Sketch31",
      "suppressed": false,
      "component": 234,
      "type": "sketch",
      "plane": {
        "type": "origin",
        "name": "XZ"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "l1.start",
            "pos": [0.0, 10.0],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [2.5, 10.0],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [2.5, 3.1],
            "fixed": false
          },
          {
            "id": "l3.end",
            "pos": [5.6, -0.0],
            "fixed": false
          },
          {
            "id": "l4.end",
            "pos": [0.0, 0.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l5",
            "type": "line",
            "a": 5,
            "b": 1,
            "construction": false,
            "fixed": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "coincident",
            "p": 0,
            "q": 5
          },
          {
            "id": "k2",
            "type": "fix",
            "p": 1
          },
          {
            "id": "k3",
            "type": "fix",
            "p": 2
          },
          {
            "id": "k4",
            "type": "fix",
            "p": 3
          },
          {
            "id": "k5",
            "type": "fix",
            "p": 4
          },
          {
            "id": "k6",
            "type": "fix",
            "p": 5
          }
        ],
        "counters": {
          "k": 6,
          "l": 5
        }
      }
    },
    {
      "id": 237,
      "name": "Revolve16",
      "suppressed": false,
      "body_names": [
        "Body16"
      ],
      "param_names": [
        "d283"
      ],
      "component": 234,
      "type": "revolve",
      "sketch": 236,
      "profiles": {
        "type": "all"
      },
      "axis": {
        "type": "sketch_axis",
        "axis": "y"
      },
      "angle": "360 deg",
      "operation": "new_body",
      "convention": "sketch_normal",
      "join_profile_arcs": true
    },
    {
      "id": 238,
      "name": "Sketch32",
      "suppressed": false,
      "param_names": [
        "d284"
      ],
      "component": 234,
      "type": "sketch",
      "plane": {
        "type": "offset",
        "base": {
          "type": "origin",
          "name": "XY"
        },
        "distance": "0 mm"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "p1",
            "pos": [-0.8660254037844383, 1.5],
            "fixed": false
          },
          {
            "id": "p2",
            "pos": [-1.7320508075688772, 2.1211504774498136e-16],
            "fixed": false
          },
          {
            "id": "p3",
            "pos": [-0.8660254037844394, -1.4999999999999996],
            "fixed": false
          },
          {
            "id": "p4",
            "pos": [0.8660254037844375, -1.5000000000000007],
            "fixed": false
          },
          {
            "id": "p5",
            "pos": [1.7320508075688772, -4.242300954899627e-16],
            "fixed": false
          },
          {
            "id": "p6",
            "pos": [0.8660254037844382, 1.5000000000000002],
            "fixed": false
          },
          {
            "id": "c1.center",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "c2.center",
            "pos": [0.0, 0.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l5",
            "type": "line",
            "a": 5,
            "b": 6,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l6",
            "type": "line",
            "a": 6,
            "b": 1,
            "construction": false,
            "fixed": true
          },
          {
            "id": "c1",
            "type": "circle",
            "c": 7,
            "r": 1.5,
            "construction": true,
            "fixed": true
          },
          {
            "id": "c2",
            "type": "circle",
            "c": 8,
            "r": 1.7320508075688772,
            "construction": true,
            "fixed": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "equal",
            "a": 0,
            "b": 1
          },
          {
            "id": "k2",
            "type": "equal",
            "a": 1,
            "b": 2
          },
          {
            "id": "k3",
            "type": "equal",
            "a": 2,
            "b": 3
          },
          {
            "id": "k4",
            "type": "equal",
            "a": 3,
            "b": 4
          },
          {
            "id": "k5",
            "type": "equal",
            "a": 4,
            "b": 5
          },
          {
            "id": "k6",
            "type": "concentric",
            "a": 6,
            "b": 7
          },
          {
            "id": "k7",
            "type": "point_on_curve",
            "p": 1,
            "c": 7
          },
          {
            "id": "k8",
            "type": "point_on_curve",
            "p": 2,
            "c": 7
          },
          {
            "id": "k9",
            "type": "point_on_curve",
            "p": 3,
            "c": 7
          },
          {
            "id": "k10",
            "type": "point_on_curve",
            "p": 4,
            "c": 7
          },
          {
            "id": "k11",
            "type": "point_on_curve",
            "p": 5,
            "c": 7
          },
          {
            "id": "k12",
            "type": "point_on_curve",
            "p": 6,
            "c": 7
          },
          {
            "id": "k13",
            "type": "tangent",
            "a": 0,
            "b": 6
          },
          {
            "id": "k14",
            "type": "coincident",
            "p": 0,
            "q": 8
          },
          {
            "id": "k15",
            "type": "coincident",
            "p": 0,
            "q": 7
          },
          {
            "id": "k16",
            "type": "fix",
            "p": 1
          },
          {
            "id": "k17",
            "type": "fix",
            "p": 2
          },
          {
            "id": "k18",
            "type": "fix",
            "p": 3
          },
          {
            "id": "k19",
            "type": "fix",
            "p": 4
          },
          {
            "id": "k20",
            "type": "fix",
            "p": 5
          },
          {
            "id": "k21",
            "type": "fix",
            "p": 6
          },
          {
            "id": "k22",
            "type": "fix",
            "p": 7
          },
          {
            "id": "k23",
            "type": "fix",
            "p": 8
          }
        ],
        "counters": {
          "c": 2,
          "k": 23,
          "l": 6,
          "p": 6
        }
      }
    },
    {
      "id": 239,
      "name": "Extrude19",
      "suppressed": false,
      "param_names": [
        "d285"
      ],
      "component": 234,
      "type": "extrude",
      "sketch": 238,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "1.75 mm",
        "convention": "total_distance",
        "direction": "negative"
      },
      "operation": "cut"
    },
    {
      "id": 240,
      "name": "Thread16",
      "suppressed": false,
      "component": 234,
      "face_names": [
        "F237:side:l2"
      ],
      "type": "thread",
      "face": [2.5, 0.0, -6.55],
      "designation": "M5x0.8",
      "continuous_flanks": true
    },
    {
      "id": 243,
      "name": "Sketch33",
      "suppressed": false,
      "component": 241,
      "type": "sketch",
      "plane": {
        "type": "origin",
        "name": "XZ"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "l1.start",
            "pos": [0.0, 10.0],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [2.5, 10.0],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [2.5, 3.1],
            "fixed": false
          },
          {
            "id": "l3.end",
            "pos": [5.6, -0.0],
            "fixed": false
          },
          {
            "id": "l4.end",
            "pos": [0.0, 0.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l5",
            "type": "line",
            "a": 5,
            "b": 1,
            "construction": false,
            "fixed": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "coincident",
            "p": 0,
            "q": 5
          },
          {
            "id": "k2",
            "type": "fix",
            "p": 1
          },
          {
            "id": "k3",
            "type": "fix",
            "p": 2
          },
          {
            "id": "k4",
            "type": "fix",
            "p": 3
          },
          {
            "id": "k5",
            "type": "fix",
            "p": 4
          },
          {
            "id": "k6",
            "type": "fix",
            "p": 5
          }
        ],
        "counters": {
          "k": 6,
          "l": 5
        }
      }
    },
    {
      "id": 244,
      "name": "Revolve17",
      "suppressed": false,
      "body_names": [
        "Body17"
      ],
      "param_names": [
        "d286"
      ],
      "component": 241,
      "type": "revolve",
      "sketch": 243,
      "profiles": {
        "type": "all"
      },
      "axis": {
        "type": "sketch_axis",
        "axis": "y"
      },
      "angle": "360 deg",
      "operation": "new_body",
      "convention": "sketch_normal",
      "join_profile_arcs": true
    },
    {
      "id": 245,
      "name": "Sketch34",
      "suppressed": false,
      "param_names": [
        "d287"
      ],
      "component": 241,
      "type": "sketch",
      "plane": {
        "type": "offset",
        "base": {
          "type": "origin",
          "name": "XY"
        },
        "distance": "0 mm"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "p1",
            "pos": [-0.8660254037844383, 1.5],
            "fixed": false
          },
          {
            "id": "p2",
            "pos": [-1.7320508075688772, 2.1211504774498136e-16],
            "fixed": false
          },
          {
            "id": "p3",
            "pos": [-0.8660254037844394, -1.4999999999999996],
            "fixed": false
          },
          {
            "id": "p4",
            "pos": [0.8660254037844375, -1.5000000000000007],
            "fixed": false
          },
          {
            "id": "p5",
            "pos": [1.7320508075688772, -4.242300954899627e-16],
            "fixed": false
          },
          {
            "id": "p6",
            "pos": [0.8660254037844382, 1.5000000000000002],
            "fixed": false
          },
          {
            "id": "c1.center",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "c2.center",
            "pos": [0.0, 0.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l5",
            "type": "line",
            "a": 5,
            "b": 6,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l6",
            "type": "line",
            "a": 6,
            "b": 1,
            "construction": false,
            "fixed": true
          },
          {
            "id": "c1",
            "type": "circle",
            "c": 7,
            "r": 1.5,
            "construction": true,
            "fixed": true
          },
          {
            "id": "c2",
            "type": "circle",
            "c": 8,
            "r": 1.7320508075688772,
            "construction": true,
            "fixed": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "equal",
            "a": 0,
            "b": 1
          },
          {
            "id": "k2",
            "type": "equal",
            "a": 1,
            "b": 2
          },
          {
            "id": "k3",
            "type": "equal",
            "a": 2,
            "b": 3
          },
          {
            "id": "k4",
            "type": "equal",
            "a": 3,
            "b": 4
          },
          {
            "id": "k5",
            "type": "equal",
            "a": 4,
            "b": 5
          },
          {
            "id": "k6",
            "type": "concentric",
            "a": 6,
            "b": 7
          },
          {
            "id": "k7",
            "type": "point_on_curve",
            "p": 1,
            "c": 7
          },
          {
            "id": "k8",
            "type": "point_on_curve",
            "p": 2,
            "c": 7
          },
          {
            "id": "k9",
            "type": "point_on_curve",
            "p": 3,
            "c": 7
          },
          {
            "id": "k10",
            "type": "point_on_curve",
            "p": 4,
            "c": 7
          },
          {
            "id": "k11",
            "type": "point_on_curve",
            "p": 5,
            "c": 7
          },
          {
            "id": "k12",
            "type": "point_on_curve",
            "p": 6,
            "c": 7
          },
          {
            "id": "k13",
            "type": "tangent",
            "a": 0,
            "b": 6
          },
          {
            "id": "k14",
            "type": "coincident",
            "p": 0,
            "q": 8
          },
          {
            "id": "k15",
            "type": "coincident",
            "p": 0,
            "q": 7
          },
          {
            "id": "k16",
            "type": "fix",
            "p": 1
          },
          {
            "id": "k17",
            "type": "fix",
            "p": 2
          },
          {
            "id": "k18",
            "type": "fix",
            "p": 3
          },
          {
            "id": "k19",
            "type": "fix",
            "p": 4
          },
          {
            "id": "k20",
            "type": "fix",
            "p": 5
          },
          {
            "id": "k21",
            "type": "fix",
            "p": 6
          },
          {
            "id": "k22",
            "type": "fix",
            "p": 7
          },
          {
            "id": "k23",
            "type": "fix",
            "p": 8
          }
        ],
        "counters": {
          "c": 2,
          "k": 23,
          "l": 6,
          "p": 6
        }
      }
    },
    {
      "id": 246,
      "name": "Extrude20",
      "suppressed": false,
      "param_names": [
        "d288"
      ],
      "component": 241,
      "type": "extrude",
      "sketch": 245,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "1.75 mm",
        "convention": "total_distance",
        "direction": "negative"
      },
      "operation": "cut"
    },
    {
      "id": 247,
      "name": "Thread17",
      "suppressed": false,
      "component": 241,
      "face_names": [
        "F244:side:l2"
      ],
      "type": "thread",
      "face": [2.5, 0.0, -6.55],
      "designation": "M5x0.8",
      "continuous_flanks": true
    },
    {
      "id": 250,
      "name": "Sketch35",
      "suppressed": false,
      "component": 248,
      "type": "sketch",
      "plane": {
        "type": "origin",
        "name": "XZ"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "l1.start",
            "pos": [0.0, 10.0],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [2.5, 10.0],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [2.5, 3.1],
            "fixed": false
          },
          {
            "id": "l3.end",
            "pos": [5.6, -0.0],
            "fixed": false
          },
          {
            "id": "l4.end",
            "pos": [0.0, 0.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l5",
            "type": "line",
            "a": 5,
            "b": 1,
            "construction": false,
            "fixed": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "coincident",
            "p": 0,
            "q": 5
          },
          {
            "id": "k2",
            "type": "fix",
            "p": 1
          },
          {
            "id": "k3",
            "type": "fix",
            "p": 2
          },
          {
            "id": "k4",
            "type": "fix",
            "p": 3
          },
          {
            "id": "k5",
            "type": "fix",
            "p": 4
          },
          {
            "id": "k6",
            "type": "fix",
            "p": 5
          }
        ],
        "counters": {
          "k": 6,
          "l": 5
        }
      }
    },
    {
      "id": 251,
      "name": "Revolve18",
      "suppressed": false,
      "body_names": [
        "Body18"
      ],
      "param_names": [
        "d289"
      ],
      "component": 248,
      "type": "revolve",
      "sketch": 250,
      "profiles": {
        "type": "all"
      },
      "axis": {
        "type": "sketch_axis",
        "axis": "y"
      },
      "angle": "360 deg",
      "operation": "new_body",
      "convention": "sketch_normal",
      "join_profile_arcs": true
    },
    {
      "id": 252,
      "name": "Sketch36",
      "suppressed": false,
      "param_names": [
        "d290"
      ],
      "component": 248,
      "type": "sketch",
      "plane": {
        "type": "offset",
        "base": {
          "type": "origin",
          "name": "XY"
        },
        "distance": "0 mm"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "p1",
            "pos": [-0.8660254037844383, 1.5],
            "fixed": false
          },
          {
            "id": "p2",
            "pos": [-1.7320508075688772, 2.1211504774498136e-16],
            "fixed": false
          },
          {
            "id": "p3",
            "pos": [-0.8660254037844394, -1.4999999999999996],
            "fixed": false
          },
          {
            "id": "p4",
            "pos": [0.8660254037844375, -1.5000000000000007],
            "fixed": false
          },
          {
            "id": "p5",
            "pos": [1.7320508075688772, -4.242300954899627e-16],
            "fixed": false
          },
          {
            "id": "p6",
            "pos": [0.8660254037844382, 1.5000000000000002],
            "fixed": false
          },
          {
            "id": "c1.center",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "c2.center",
            "pos": [0.0, 0.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l5",
            "type": "line",
            "a": 5,
            "b": 6,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l6",
            "type": "line",
            "a": 6,
            "b": 1,
            "construction": false,
            "fixed": true
          },
          {
            "id": "c1",
            "type": "circle",
            "c": 7,
            "r": 1.5,
            "construction": true,
            "fixed": true
          },
          {
            "id": "c2",
            "type": "circle",
            "c": 8,
            "r": 1.7320508075688772,
            "construction": true,
            "fixed": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "equal",
            "a": 0,
            "b": 1
          },
          {
            "id": "k2",
            "type": "equal",
            "a": 1,
            "b": 2
          },
          {
            "id": "k3",
            "type": "equal",
            "a": 2,
            "b": 3
          },
          {
            "id": "k4",
            "type": "equal",
            "a": 3,
            "b": 4
          },
          {
            "id": "k5",
            "type": "equal",
            "a": 4,
            "b": 5
          },
          {
            "id": "k6",
            "type": "concentric",
            "a": 6,
            "b": 7
          },
          {
            "id": "k7",
            "type": "point_on_curve",
            "p": 1,
            "c": 7
          },
          {
            "id": "k8",
            "type": "point_on_curve",
            "p": 2,
            "c": 7
          },
          {
            "id": "k9",
            "type": "point_on_curve",
            "p": 3,
            "c": 7
          },
          {
            "id": "k10",
            "type": "point_on_curve",
            "p": 4,
            "c": 7
          },
          {
            "id": "k11",
            "type": "point_on_curve",
            "p": 5,
            "c": 7
          },
          {
            "id": "k12",
            "type": "point_on_curve",
            "p": 6,
            "c": 7
          },
          {
            "id": "k13",
            "type": "tangent",
            "a": 0,
            "b": 6
          },
          {
            "id": "k14",
            "type": "coincident",
            "p": 0,
            "q": 8
          },
          {
            "id": "k15",
            "type": "coincident",
            "p": 0,
            "q": 7
          },
          {
            "id": "k16",
            "type": "fix",
            "p": 1
          },
          {
            "id": "k17",
            "type": "fix",
            "p": 2
          },
          {
            "id": "k18",
            "type": "fix",
            "p": 3
          },
          {
            "id": "k19",
            "type": "fix",
            "p": 4
          },
          {
            "id": "k20",
            "type": "fix",
            "p": 5
          },
          {
            "id": "k21",
            "type": "fix",
            "p": 6
          },
          {
            "id": "k22",
            "type": "fix",
            "p": 7
          },
          {
            "id": "k23",
            "type": "fix",
            "p": 8
          }
        ],
        "counters": {
          "c": 2,
          "k": 23,
          "l": 6,
          "p": 6
        }
      }
    },
    {
      "id": 253,
      "name": "Extrude21",
      "suppressed": false,
      "param_names": [
        "d291"
      ],
      "component": 248,
      "type": "extrude",
      "sketch": 252,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "1.75 mm",
        "convention": "total_distance",
        "direction": "negative"
      },
      "operation": "cut"
    },
    {
      "id": 254,
      "name": "Thread18",
      "suppressed": false,
      "component": 248,
      "face_names": [
        "F251:side:l2"
      ],
      "type": "thread",
      "face": [2.5, 0.0, -6.55],
      "designation": "M5x0.8",
      "continuous_flanks": true
    },
    {
      "id": 257,
      "name": "Sketch37",
      "suppressed": false,
      "component": 255,
      "type": "sketch",
      "plane": {
        "type": "origin",
        "name": "XZ"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "l1.start",
            "pos": [0.0, 10.0],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [2.5, 10.0],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [2.5, 3.1],
            "fixed": false
          },
          {
            "id": "l3.end",
            "pos": [5.6, -0.0],
            "fixed": false
          },
          {
            "id": "l4.end",
            "pos": [0.0, 0.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l5",
            "type": "line",
            "a": 5,
            "b": 1,
            "construction": false,
            "fixed": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "coincident",
            "p": 0,
            "q": 5
          },
          {
            "id": "k2",
            "type": "fix",
            "p": 1
          },
          {
            "id": "k3",
            "type": "fix",
            "p": 2
          },
          {
            "id": "k4",
            "type": "fix",
            "p": 3
          },
          {
            "id": "k5",
            "type": "fix",
            "p": 4
          },
          {
            "id": "k6",
            "type": "fix",
            "p": 5
          }
        ],
        "counters": {
          "k": 6,
          "l": 5
        }
      }
    },
    {
      "id": 258,
      "name": "Revolve19",
      "suppressed": false,
      "body_names": [
        "Body19"
      ],
      "param_names": [
        "d292"
      ],
      "component": 255,
      "type": "revolve",
      "sketch": 257,
      "profiles": {
        "type": "all"
      },
      "axis": {
        "type": "sketch_axis",
        "axis": "y"
      },
      "angle": "360 deg",
      "operation": "new_body",
      "convention": "sketch_normal",
      "join_profile_arcs": true
    },
    {
      "id": 259,
      "name": "Sketch38",
      "suppressed": false,
      "param_names": [
        "d293"
      ],
      "component": 255,
      "type": "sketch",
      "plane": {
        "type": "offset",
        "base": {
          "type": "origin",
          "name": "XY"
        },
        "distance": "0 mm"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "p1",
            "pos": [-0.8660254037844383, 1.5],
            "fixed": false
          },
          {
            "id": "p2",
            "pos": [-1.7320508075688772, 2.1211504774498136e-16],
            "fixed": false
          },
          {
            "id": "p3",
            "pos": [-0.8660254037844394, -1.4999999999999996],
            "fixed": false
          },
          {
            "id": "p4",
            "pos": [0.8660254037844375, -1.5000000000000007],
            "fixed": false
          },
          {
            "id": "p5",
            "pos": [1.7320508075688772, -4.242300954899627e-16],
            "fixed": false
          },
          {
            "id": "p6",
            "pos": [0.8660254037844382, 1.5000000000000002],
            "fixed": false
          },
          {
            "id": "c1.center",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "c2.center",
            "pos": [0.0, 0.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l5",
            "type": "line",
            "a": 5,
            "b": 6,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l6",
            "type": "line",
            "a": 6,
            "b": 1,
            "construction": false,
            "fixed": true
          },
          {
            "id": "c1",
            "type": "circle",
            "c": 7,
            "r": 1.5,
            "construction": true,
            "fixed": true
          },
          {
            "id": "c2",
            "type": "circle",
            "c": 8,
            "r": 1.7320508075688772,
            "construction": true,
            "fixed": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "equal",
            "a": 0,
            "b": 1
          },
          {
            "id": "k2",
            "type": "equal",
            "a": 1,
            "b": 2
          },
          {
            "id": "k3",
            "type": "equal",
            "a": 2,
            "b": 3
          },
          {
            "id": "k4",
            "type": "equal",
            "a": 3,
            "b": 4
          },
          {
            "id": "k5",
            "type": "equal",
            "a": 4,
            "b": 5
          },
          {
            "id": "k6",
            "type": "concentric",
            "a": 6,
            "b": 7
          },
          {
            "id": "k7",
            "type": "point_on_curve",
            "p": 1,
            "c": 7
          },
          {
            "id": "k8",
            "type": "point_on_curve",
            "p": 2,
            "c": 7
          },
          {
            "id": "k9",
            "type": "point_on_curve",
            "p": 3,
            "c": 7
          },
          {
            "id": "k10",
            "type": "point_on_curve",
            "p": 4,
            "c": 7
          },
          {
            "id": "k11",
            "type": "point_on_curve",
            "p": 5,
            "c": 7
          },
          {
            "id": "k12",
            "type": "point_on_curve",
            "p": 6,
            "c": 7
          },
          {
            "id": "k13",
            "type": "tangent",
            "a": 0,
            "b": 6
          },
          {
            "id": "k14",
            "type": "coincident",
            "p": 0,
            "q": 8
          },
          {
            "id": "k15",
            "type": "coincident",
            "p": 0,
            "q": 7
          },
          {
            "id": "k16",
            "type": "fix",
            "p": 1
          },
          {
            "id": "k17",
            "type": "fix",
            "p": 2
          },
          {
            "id": "k18",
            "type": "fix",
            "p": 3
          },
          {
            "id": "k19",
            "type": "fix",
            "p": 4
          },
          {
            "id": "k20",
            "type": "fix",
            "p": 5
          },
          {
            "id": "k21",
            "type": "fix",
            "p": 6
          },
          {
            "id": "k22",
            "type": "fix",
            "p": 7
          },
          {
            "id": "k23",
            "type": "fix",
            "p": 8
          }
        ],
        "counters": {
          "c": 2,
          "k": 23,
          "l": 6,
          "p": 6
        }
      }
    },
    {
      "id": 260,
      "name": "Extrude22",
      "suppressed": false,
      "param_names": [
        "d294"
      ],
      "component": 255,
      "type": "extrude",
      "sketch": 259,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "1.75 mm",
        "convention": "total_distance",
        "direction": "negative"
      },
      "operation": "cut"
    },
    {
      "id": 261,
      "name": "Thread19",
      "suppressed": false,
      "component": 255,
      "face_names": [
        "F258:side:l2"
      ],
      "type": "thread",
      "face": [2.5, 0.0, -6.55],
      "designation": "M5x0.8",
      "continuous_flanks": true
    },
    {
      "id": 264,
      "name": "Sketch39",
      "suppressed": false,
      "component": 262,
      "type": "sketch",
      "plane": {
        "type": "origin",
        "name": "XZ"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "l1.start",
            "pos": [0.0, 10.0],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [2.5, 10.0],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [2.5, 3.1],
            "fixed": false
          },
          {
            "id": "l3.end",
            "pos": [5.6, -0.0],
            "fixed": false
          },
          {
            "id": "l4.end",
            "pos": [0.0, 0.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l5",
            "type": "line",
            "a": 5,
            "b": 1,
            "construction": false,
            "fixed": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "coincident",
            "p": 0,
            "q": 5
          },
          {
            "id": "k2",
            "type": "fix",
            "p": 1
          },
          {
            "id": "k3",
            "type": "fix",
            "p": 2
          },
          {
            "id": "k4",
            "type": "fix",
            "p": 3
          },
          {
            "id": "k5",
            "type": "fix",
            "p": 4
          },
          {
            "id": "k6",
            "type": "fix",
            "p": 5
          }
        ],
        "counters": {
          "k": 6,
          "l": 5
        }
      }
    },
    {
      "id": 265,
      "name": "Revolve20",
      "suppressed": false,
      "body_names": [
        "Body20"
      ],
      "param_names": [
        "d295"
      ],
      "component": 262,
      "type": "revolve",
      "sketch": 264,
      "profiles": {
        "type": "all"
      },
      "axis": {
        "type": "sketch_axis",
        "axis": "y"
      },
      "angle": "360 deg",
      "operation": "new_body",
      "convention": "sketch_normal",
      "join_profile_arcs": true
    },
    {
      "id": 266,
      "name": "Sketch40",
      "suppressed": false,
      "param_names": [
        "d296"
      ],
      "component": 262,
      "type": "sketch",
      "plane": {
        "type": "offset",
        "base": {
          "type": "origin",
          "name": "XY"
        },
        "distance": "0 mm"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "p1",
            "pos": [-0.8660254037844383, 1.5],
            "fixed": false
          },
          {
            "id": "p2",
            "pos": [-1.7320508075688772, 2.1211504774498136e-16],
            "fixed": false
          },
          {
            "id": "p3",
            "pos": [-0.8660254037844394, -1.4999999999999996],
            "fixed": false
          },
          {
            "id": "p4",
            "pos": [0.8660254037844375, -1.5000000000000007],
            "fixed": false
          },
          {
            "id": "p5",
            "pos": [1.7320508075688772, -4.242300954899627e-16],
            "fixed": false
          },
          {
            "id": "p6",
            "pos": [0.8660254037844382, 1.5000000000000002],
            "fixed": false
          },
          {
            "id": "c1.center",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "c2.center",
            "pos": [0.0, 0.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l5",
            "type": "line",
            "a": 5,
            "b": 6,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l6",
            "type": "line",
            "a": 6,
            "b": 1,
            "construction": false,
            "fixed": true
          },
          {
            "id": "c1",
            "type": "circle",
            "c": 7,
            "r": 1.5,
            "construction": true,
            "fixed": true
          },
          {
            "id": "c2",
            "type": "circle",
            "c": 8,
            "r": 1.7320508075688772,
            "construction": true,
            "fixed": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "equal",
            "a": 0,
            "b": 1
          },
          {
            "id": "k2",
            "type": "equal",
            "a": 1,
            "b": 2
          },
          {
            "id": "k3",
            "type": "equal",
            "a": 2,
            "b": 3
          },
          {
            "id": "k4",
            "type": "equal",
            "a": 3,
            "b": 4
          },
          {
            "id": "k5",
            "type": "equal",
            "a": 4,
            "b": 5
          },
          {
            "id": "k6",
            "type": "concentric",
            "a": 6,
            "b": 7
          },
          {
            "id": "k7",
            "type": "point_on_curve",
            "p": 1,
            "c": 7
          },
          {
            "id": "k8",
            "type": "point_on_curve",
            "p": 2,
            "c": 7
          },
          {
            "id": "k9",
            "type": "point_on_curve",
            "p": 3,
            "c": 7
          },
          {
            "id": "k10",
            "type": "point_on_curve",
            "p": 4,
            "c": 7
          },
          {
            "id": "k11",
            "type": "point_on_curve",
            "p": 5,
            "c": 7
          },
          {
            "id": "k12",
            "type": "point_on_curve",
            "p": 6,
            "c": 7
          },
          {
            "id": "k13",
            "type": "tangent",
            "a": 0,
            "b": 6
          },
          {
            "id": "k14",
            "type": "coincident",
            "p": 0,
            "q": 8
          },
          {
            "id": "k15",
            "type": "coincident",
            "p": 0,
            "q": 7
          },
          {
            "id": "k16",
            "type": "fix",
            "p": 1
          },
          {
            "id": "k17",
            "type": "fix",
            "p": 2
          },
          {
            "id": "k18",
            "type": "fix",
            "p": 3
          },
          {
            "id": "k19",
            "type": "fix",
            "p": 4
          },
          {
            "id": "k20",
            "type": "fix",
            "p": 5
          },
          {
            "id": "k21",
            "type": "fix",
            "p": 6
          },
          {
            "id": "k22",
            "type": "fix",
            "p": 7
          },
          {
            "id": "k23",
            "type": "fix",
            "p": 8
          }
        ],
        "counters": {
          "c": 2,
          "k": 23,
          "l": 6,
          "p": 6
        }
      }
    },
    {
      "id": 267,
      "name": "Extrude23",
      "suppressed": false,
      "param_names": [
        "d297"
      ],
      "component": 262,
      "type": "extrude",
      "sketch": 266,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "1.75 mm",
        "convention": "total_distance",
        "direction": "negative"
      },
      "operation": "cut"
    },
    {
      "id": 268,
      "name": "Thread20",
      "suppressed": false,
      "component": 262,
      "face_names": [
        "F265:side:l2"
      ],
      "type": "thread",
      "face": [2.5, 0.0, -6.55],
      "designation": "M5x0.8",
      "continuous_flanks": true
    },
    {
      "id": 271,
      "name": "Sketch41",
      "suppressed": false,
      "param_names": [
        "d298"
      ],
      "component": 269,
      "type": "sketch",
      "plane": {
        "type": "offset",
        "base": {
          "type": "origin",
          "name": "XY"
        },
        "distance": "0 mm"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "p1",
            "pos": [-3.7527767497325653, 6.5],
            "fixed": false
          },
          {
            "id": "p2",
            "pos": [-7.505553499465134, 9.191652068949192e-16],
            "fixed": false
          },
          {
            "id": "p3",
            "pos": [-3.7527767497325706, -6.499999999999998],
            "fixed": false
          },
          {
            "id": "p4",
            "pos": [3.752776749732562, -6.500000000000002],
            "fixed": false
          },
          {
            "id": "p5",
            "pos": [7.505553499465134, -1.8383304137898384e-15],
            "fixed": false
          },
          {
            "id": "p6",
            "pos": [3.752776749732565, 6.500000000000001],
            "fixed": false
          },
          {
            "id": "c1.center",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "c2.center",
            "pos": [0.0, 0.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l5",
            "type": "line",
            "a": 5,
            "b": 6,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l6",
            "type": "line",
            "a": 6,
            "b": 1,
            "construction": false,
            "fixed": true
          },
          {
            "id": "c1",
            "type": "circle",
            "c": 7,
            "r": 6.5,
            "construction": true,
            "fixed": true
          },
          {
            "id": "c2",
            "type": "circle",
            "c": 8,
            "r": 7.505553499465134,
            "construction": true,
            "fixed": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "equal",
            "a": 0,
            "b": 1
          },
          {
            "id": "k2",
            "type": "equal",
            "a": 1,
            "b": 2
          },
          {
            "id": "k3",
            "type": "equal",
            "a": 2,
            "b": 3
          },
          {
            "id": "k4",
            "type": "equal",
            "a": 3,
            "b": 4
          },
          {
            "id": "k5",
            "type": "equal",
            "a": 4,
            "b": 5
          },
          {
            "id": "k6",
            "type": "concentric",
            "a": 6,
            "b": 7
          },
          {
            "id": "k7",
            "type": "point_on_curve",
            "p": 1,
            "c": 7
          },
          {
            "id": "k8",
            "type": "point_on_curve",
            "p": 2,
            "c": 7
          },
          {
            "id": "k9",
            "type": "point_on_curve",
            "p": 3,
            "c": 7
          },
          {
            "id": "k10",
            "type": "point_on_curve",
            "p": 4,
            "c": 7
          },
          {
            "id": "k11",
            "type": "point_on_curve",
            "p": 5,
            "c": 7
          },
          {
            "id": "k12",
            "type": "point_on_curve",
            "p": 6,
            "c": 7
          },
          {
            "id": "k13",
            "type": "tangent",
            "a": 0,
            "b": 6
          },
          {
            "id": "k14",
            "type": "coincident",
            "p": 0,
            "q": 8
          },
          {
            "id": "k15",
            "type": "coincident",
            "p": 0,
            "q": 7
          },
          {
            "id": "k16",
            "type": "fix",
            "p": 1
          },
          {
            "id": "k17",
            "type": "fix",
            "p": 2
          },
          {
            "id": "k18",
            "type": "fix",
            "p": 3
          },
          {
            "id": "k19",
            "type": "fix",
            "p": 4
          },
          {
            "id": "k20",
            "type": "fix",
            "p": 5
          },
          {
            "id": "k21",
            "type": "fix",
            "p": 6
          },
          {
            "id": "k22",
            "type": "fix",
            "p": 7
          },
          {
            "id": "k23",
            "type": "fix",
            "p": 8
          }
        ],
        "counters": {
          "c": 2,
          "k": 23,
          "l": 6,
          "p": 6
        }
      }
    },
    {
      "id": 272,
      "name": "Extrude24",
      "suppressed": false,
      "body_names": [
        "Body21"
      ],
      "param_names": [
        "d299"
      ],
      "component": 269,
      "type": "extrude",
      "sketch": 271,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "5.3 mm",
        "convention": "total_distance",
        "direction": "positive"
      },
      "operation": "new_body"
    },
    {
      "id": 273,
      "name": "Sketch42",
      "suppressed": false,
      "component": 269,
      "type": "sketch",
      "plane": {
        "type": "origin",
        "name": "XZ"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "l1.start",
            "pos": [0.0, 20.0],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [4.0, 20.0],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [4.0, -2.65],
            "fixed": false
          },
          {
            "id": "l3.end",
            "pos": [0.0, -2.65],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 1,
            "construction": false,
            "fixed": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "fix",
            "p": 1
          },
          {
            "id": "k2",
            "type": "fix",
            "p": 2
          },
          {
            "id": "k3",
            "type": "fix",
            "p": 3
          },
          {
            "id": "k4",
            "type": "fix",
            "p": 4
          }
        ],
        "counters": {
          "k": 4,
          "l": 4
        }
      }
    },
    {
      "id": 274,
      "name": "Revolve21",
      "suppressed": false,
      "param_names": [
        "d300"
      ],
      "component": 269,
      "type": "revolve",
      "sketch": 273,
      "profiles": {
        "type": "all"
      },
      "axis": {
        "type": "sketch_axis",
        "axis": "y"
      },
      "angle": "360 deg",
      "operation": "join",
      "convention": "sketch_normal",
      "join_profile_arcs": true
    },
    {
      "id": 275,
      "name": "Thread21",
      "suppressed": false,
      "component": 269,
      "face_names": [
        "F274:side:l2"
      ],
      "type": "thread",
      "face": [4.0, 0.0, -10.0],
      "designation": "M8x1.25",
      "continuous_flanks": true
    },
    {
      "id": 278,
      "name": "Sketch43",
      "suppressed": false,
      "param_names": [
        "d301"
      ],
      "component": 276,
      "type": "sketch",
      "plane": {
        "type": "offset",
        "base": {
          "type": "origin",
          "name": "XY"
        },
        "distance": "0 mm"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "p1",
            "pos": [-3.7527767497325653, 6.5],
            "fixed": false
          },
          {
            "id": "p2",
            "pos": [-7.505553499465134, 9.191652068949192e-16],
            "fixed": false
          },
          {
            "id": "p3",
            "pos": [-3.7527767497325706, -6.499999999999998],
            "fixed": false
          },
          {
            "id": "p4",
            "pos": [3.752776749732562, -6.500000000000002],
            "fixed": false
          },
          {
            "id": "p5",
            "pos": [7.505553499465134, -1.8383304137898384e-15],
            "fixed": false
          },
          {
            "id": "p6",
            "pos": [3.752776749732565, 6.500000000000001],
            "fixed": false
          },
          {
            "id": "c1.center",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "c2.center",
            "pos": [0.0, 0.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l5",
            "type": "line",
            "a": 5,
            "b": 6,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l6",
            "type": "line",
            "a": 6,
            "b": 1,
            "construction": false,
            "fixed": true
          },
          {
            "id": "c1",
            "type": "circle",
            "c": 7,
            "r": 6.5,
            "construction": true,
            "fixed": true
          },
          {
            "id": "c2",
            "type": "circle",
            "c": 8,
            "r": 7.505553499465134,
            "construction": true,
            "fixed": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "equal",
            "a": 0,
            "b": 1
          },
          {
            "id": "k2",
            "type": "equal",
            "a": 1,
            "b": 2
          },
          {
            "id": "k3",
            "type": "equal",
            "a": 2,
            "b": 3
          },
          {
            "id": "k4",
            "type": "equal",
            "a": 3,
            "b": 4
          },
          {
            "id": "k5",
            "type": "equal",
            "a": 4,
            "b": 5
          },
          {
            "id": "k6",
            "type": "concentric",
            "a": 6,
            "b": 7
          },
          {
            "id": "k7",
            "type": "point_on_curve",
            "p": 1,
            "c": 7
          },
          {
            "id": "k8",
            "type": "point_on_curve",
            "p": 2,
            "c": 7
          },
          {
            "id": "k9",
            "type": "point_on_curve",
            "p": 3,
            "c": 7
          },
          {
            "id": "k10",
            "type": "point_on_curve",
            "p": 4,
            "c": 7
          },
          {
            "id": "k11",
            "type": "point_on_curve",
            "p": 5,
            "c": 7
          },
          {
            "id": "k12",
            "type": "point_on_curve",
            "p": 6,
            "c": 7
          },
          {
            "id": "k13",
            "type": "tangent",
            "a": 0,
            "b": 6
          },
          {
            "id": "k14",
            "type": "coincident",
            "p": 0,
            "q": 8
          },
          {
            "id": "k15",
            "type": "coincident",
            "p": 0,
            "q": 7
          },
          {
            "id": "k16",
            "type": "fix",
            "p": 1
          },
          {
            "id": "k17",
            "type": "fix",
            "p": 2
          },
          {
            "id": "k18",
            "type": "fix",
            "p": 3
          },
          {
            "id": "k19",
            "type": "fix",
            "p": 4
          },
          {
            "id": "k20",
            "type": "fix",
            "p": 5
          },
          {
            "id": "k21",
            "type": "fix",
            "p": 6
          },
          {
            "id": "k22",
            "type": "fix",
            "p": 7
          },
          {
            "id": "k23",
            "type": "fix",
            "p": 8
          }
        ],
        "counters": {
          "c": 2,
          "k": 23,
          "l": 6,
          "p": 6
        }
      }
    },
    {
      "id": 279,
      "name": "Extrude25",
      "suppressed": false,
      "body_names": [
        "Body22"
      ],
      "param_names": [
        "d302"
      ],
      "component": 276,
      "type": "extrude",
      "sketch": 278,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "5.3 mm",
        "convention": "total_distance",
        "direction": "positive"
      },
      "operation": "new_body"
    },
    {
      "id": 280,
      "name": "Sketch44",
      "suppressed": false,
      "component": 276,
      "type": "sketch",
      "plane": {
        "type": "origin",
        "name": "XZ"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "l1.start",
            "pos": [0.0, 20.0],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [4.0, 20.0],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [4.0, -2.65],
            "fixed": false
          },
          {
            "id": "l3.end",
            "pos": [0.0, -2.65],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 1,
            "construction": false,
            "fixed": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "fix",
            "p": 1
          },
          {
            "id": "k2",
            "type": "fix",
            "p": 2
          },
          {
            "id": "k3",
            "type": "fix",
            "p": 3
          },
          {
            "id": "k4",
            "type": "fix",
            "p": 4
          }
        ],
        "counters": {
          "k": 4,
          "l": 4
        }
      }
    },
    {
      "id": 281,
      "name": "Revolve22",
      "suppressed": false,
      "param_names": [
        "d303"
      ],
      "component": 276,
      "type": "revolve",
      "sketch": 280,
      "profiles": {
        "type": "all"
      },
      "axis": {
        "type": "sketch_axis",
        "axis": "y"
      },
      "angle": "360 deg",
      "operation": "join",
      "convention": "sketch_normal",
      "join_profile_arcs": true
    },
    {
      "id": 282,
      "name": "Thread22",
      "suppressed": false,
      "component": 276,
      "face_names": [
        "F281:side:l2"
      ],
      "type": "thread",
      "face": [4.0, 0.0, -10.0],
      "designation": "M8x1.25",
      "continuous_flanks": true
    },
    {
      "id": 285,
      "name": "Sketch45",
      "suppressed": false,
      "param_names": [
        "d304"
      ],
      "component": 283,
      "type": "sketch",
      "plane": {
        "type": "offset",
        "base": {
          "type": "origin",
          "name": "XY"
        },
        "distance": "0 mm"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "p1",
            "pos": [-2.8867513459481273, 5.0],
            "fixed": false
          },
          {
            "id": "p2",
            "pos": [-5.773502691896257, 7.070501591499379e-16],
            "fixed": false
          },
          {
            "id": "p3",
            "pos": [-2.8867513459481313, -4.999999999999999],
            "fixed": false
          },
          {
            "id": "p4",
            "pos": [2.8867513459481247, -5.000000000000002],
            "fixed": false
          },
          {
            "id": "p5",
            "pos": [5.773502691896257, -1.4141003182998758e-15],
            "fixed": false
          },
          {
            "id": "p6",
            "pos": [2.886751345948127, 5.000000000000001],
            "fixed": false
          },
          {
            "id": "c1.center",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "c2.center",
            "pos": [0.0, 0.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l5",
            "type": "line",
            "a": 5,
            "b": 6,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l6",
            "type": "line",
            "a": 6,
            "b": 1,
            "construction": false,
            "fixed": true
          },
          {
            "id": "c1",
            "type": "circle",
            "c": 7,
            "r": 5.0,
            "construction": true,
            "fixed": true
          },
          {
            "id": "c2",
            "type": "circle",
            "c": 8,
            "r": 5.773502691896257,
            "construction": true,
            "fixed": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "equal",
            "a": 0,
            "b": 1
          },
          {
            "id": "k2",
            "type": "equal",
            "a": 1,
            "b": 2
          },
          {
            "id": "k3",
            "type": "equal",
            "a": 2,
            "b": 3
          },
          {
            "id": "k4",
            "type": "equal",
            "a": 3,
            "b": 4
          },
          {
            "id": "k5",
            "type": "equal",
            "a": 4,
            "b": 5
          },
          {
            "id": "k6",
            "type": "concentric",
            "a": 6,
            "b": 7
          },
          {
            "id": "k7",
            "type": "point_on_curve",
            "p": 1,
            "c": 7
          },
          {
            "id": "k8",
            "type": "point_on_curve",
            "p": 2,
            "c": 7
          },
          {
            "id": "k9",
            "type": "point_on_curve",
            "p": 3,
            "c": 7
          },
          {
            "id": "k10",
            "type": "point_on_curve",
            "p": 4,
            "c": 7
          },
          {
            "id": "k11",
            "type": "point_on_curve",
            "p": 5,
            "c": 7
          },
          {
            "id": "k12",
            "type": "point_on_curve",
            "p": 6,
            "c": 7
          },
          {
            "id": "k13",
            "type": "tangent",
            "a": 0,
            "b": 6
          },
          {
            "id": "k14",
            "type": "coincident",
            "p": 0,
            "q": 8
          },
          {
            "id": "k15",
            "type": "coincident",
            "p": 0,
            "q": 7
          },
          {
            "id": "k16",
            "type": "fix",
            "p": 1
          },
          {
            "id": "k17",
            "type": "fix",
            "p": 2
          },
          {
            "id": "k18",
            "type": "fix",
            "p": 3
          },
          {
            "id": "k19",
            "type": "fix",
            "p": 4
          },
          {
            "id": "k20",
            "type": "fix",
            "p": 5
          },
          {
            "id": "k21",
            "type": "fix",
            "p": 6
          },
          {
            "id": "k22",
            "type": "fix",
            "p": 7
          },
          {
            "id": "k23",
            "type": "fix",
            "p": 8
          }
        ],
        "counters": {
          "c": 2,
          "k": 23,
          "l": 6,
          "p": 6
        }
      }
    },
    {
      "id": 286,
      "name": "Extrude26",
      "suppressed": false,
      "body_names": [
        "Body23"
      ],
      "param_names": [
        "d305"
      ],
      "component": 283,
      "type": "extrude",
      "sketch": 285,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "4 mm",
        "convention": "total_distance",
        "direction": "positive"
      },
      "operation": "new_body"
    },
    {
      "id": 287,
      "name": "Sketch46",
      "suppressed": false,
      "component": 283,
      "type": "sketch",
      "plane": {
        "type": "origin",
        "name": "XZ"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "l1.start",
            "pos": [0.0, 16.0],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [3.0, 16.0],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [3.0, -2.0],
            "fixed": false
          },
          {
            "id": "l3.end",
            "pos": [0.0, -2.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 1,
            "construction": false,
            "fixed": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "fix",
            "p": 1
          },
          {
            "id": "k2",
            "type": "fix",
            "p": 2
          },
          {
            "id": "k3",
            "type": "fix",
            "p": 3
          },
          {
            "id": "k4",
            "type": "fix",
            "p": 4
          }
        ],
        "counters": {
          "k": 4,
          "l": 4
        }
      }
    },
    {
      "id": 288,
      "name": "Revolve23",
      "suppressed": false,
      "param_names": [
        "d306"
      ],
      "component": 283,
      "type": "revolve",
      "sketch": 287,
      "profiles": {
        "type": "all"
      },
      "axis": {
        "type": "sketch_axis",
        "axis": "y"
      },
      "angle": "360 deg",
      "operation": "join",
      "convention": "sketch_normal",
      "join_profile_arcs": true
    },
    {
      "id": 289,
      "name": "Thread23",
      "suppressed": false,
      "component": 283,
      "face_names": [
        "F288:side:l2"
      ],
      "type": "thread",
      "face": [3.0, 0.0, -8.0],
      "designation": "M6x1",
      "continuous_flanks": true
    },
    {
      "id": 292,
      "name": "Sketch47",
      "suppressed": false,
      "param_names": [
        "d307"
      ],
      "component": 290,
      "type": "sketch",
      "plane": {
        "type": "offset",
        "base": {
          "type": "origin",
          "name": "XY"
        },
        "distance": "0 mm"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "p1",
            "pos": [-2.8867513459481273, 5.0],
            "fixed": false
          },
          {
            "id": "p2",
            "pos": [-5.773502691896257, 7.070501591499379e-16],
            "fixed": false
          },
          {
            "id": "p3",
            "pos": [-2.8867513459481313, -4.999999999999999],
            "fixed": false
          },
          {
            "id": "p4",
            "pos": [2.8867513459481247, -5.000000000000002],
            "fixed": false
          },
          {
            "id": "p5",
            "pos": [5.773502691896257, -1.4141003182998758e-15],
            "fixed": false
          },
          {
            "id": "p6",
            "pos": [2.886751345948127, 5.000000000000001],
            "fixed": false
          },
          {
            "id": "c1.center",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "c2.center",
            "pos": [0.0, 0.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 5,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l5",
            "type": "line",
            "a": 5,
            "b": 6,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l6",
            "type": "line",
            "a": 6,
            "b": 1,
            "construction": false,
            "fixed": true
          },
          {
            "id": "c1",
            "type": "circle",
            "c": 7,
            "r": 5.0,
            "construction": true,
            "fixed": true
          },
          {
            "id": "c2",
            "type": "circle",
            "c": 8,
            "r": 5.773502691896257,
            "construction": true,
            "fixed": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "equal",
            "a": 0,
            "b": 1
          },
          {
            "id": "k2",
            "type": "equal",
            "a": 1,
            "b": 2
          },
          {
            "id": "k3",
            "type": "equal",
            "a": 2,
            "b": 3
          },
          {
            "id": "k4",
            "type": "equal",
            "a": 3,
            "b": 4
          },
          {
            "id": "k5",
            "type": "equal",
            "a": 4,
            "b": 5
          },
          {
            "id": "k6",
            "type": "concentric",
            "a": 6,
            "b": 7
          },
          {
            "id": "k7",
            "type": "point_on_curve",
            "p": 1,
            "c": 7
          },
          {
            "id": "k8",
            "type": "point_on_curve",
            "p": 2,
            "c": 7
          },
          {
            "id": "k9",
            "type": "point_on_curve",
            "p": 3,
            "c": 7
          },
          {
            "id": "k10",
            "type": "point_on_curve",
            "p": 4,
            "c": 7
          },
          {
            "id": "k11",
            "type": "point_on_curve",
            "p": 5,
            "c": 7
          },
          {
            "id": "k12",
            "type": "point_on_curve",
            "p": 6,
            "c": 7
          },
          {
            "id": "k13",
            "type": "tangent",
            "a": 0,
            "b": 6
          },
          {
            "id": "k14",
            "type": "coincident",
            "p": 0,
            "q": 8
          },
          {
            "id": "k15",
            "type": "coincident",
            "p": 0,
            "q": 7
          },
          {
            "id": "k16",
            "type": "fix",
            "p": 1
          },
          {
            "id": "k17",
            "type": "fix",
            "p": 2
          },
          {
            "id": "k18",
            "type": "fix",
            "p": 3
          },
          {
            "id": "k19",
            "type": "fix",
            "p": 4
          },
          {
            "id": "k20",
            "type": "fix",
            "p": 5
          },
          {
            "id": "k21",
            "type": "fix",
            "p": 6
          },
          {
            "id": "k22",
            "type": "fix",
            "p": 7
          },
          {
            "id": "k23",
            "type": "fix",
            "p": 8
          }
        ],
        "counters": {
          "c": 2,
          "k": 23,
          "l": 6,
          "p": 6
        }
      }
    },
    {
      "id": 293,
      "name": "Extrude27",
      "suppressed": false,
      "body_names": [
        "Body24"
      ],
      "param_names": [
        "d308"
      ],
      "component": 290,
      "type": "extrude",
      "sketch": 292,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "4 mm",
        "convention": "total_distance",
        "direction": "positive"
      },
      "operation": "new_body"
    },
    {
      "id": 294,
      "name": "Sketch48",
      "suppressed": false,
      "component": 290,
      "type": "sketch",
      "plane": {
        "type": "origin",
        "name": "XZ"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "l1.start",
            "pos": [0.0, 16.0],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [3.0, 16.0],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [3.0, -2.0],
            "fixed": false
          },
          {
            "id": "l3.end",
            "pos": [0.0, -2.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 1,
            "construction": false,
            "fixed": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "fix",
            "p": 1
          },
          {
            "id": "k2",
            "type": "fix",
            "p": 2
          },
          {
            "id": "k3",
            "type": "fix",
            "p": 3
          },
          {
            "id": "k4",
            "type": "fix",
            "p": 4
          }
        ],
        "counters": {
          "k": 4,
          "l": 4
        }
      }
    },
    {
      "id": 295,
      "name": "Revolve24",
      "suppressed": false,
      "param_names": [
        "d309"
      ],
      "component": 290,
      "type": "revolve",
      "sketch": 294,
      "profiles": {
        "type": "all"
      },
      "axis": {
        "type": "sketch_axis",
        "axis": "y"
      },
      "angle": "360 deg",
      "operation": "join",
      "convention": "sketch_normal",
      "join_profile_arcs": true
    },
    {
      "id": 296,
      "name": "Thread24",
      "suppressed": false,
      "component": 290,
      "face_names": [
        "F295:side:l2"
      ],
      "type": "thread",
      "face": [3.0, 0.0, -8.0],
      "designation": "M6x1",
      "continuous_flanks": true
    }
  ],
  "next_id": 330,
  "reserved_body_names": [
    "Body1",
    "Body10",
    "Body11",
    "Body12",
    "Body13",
    "Body14",
    "Body15",
    "Body16",
    "Body17",
    "Body18",
    "Body19",
    "Body2",
    "Body20",
    "Body21",
    "Body22",
    "Body23",
    "Body24",
    "Body3",
    "Body4",
    "Body5",
    "Body6",
    "Body7",
    "Body8",
    "Body9"
  ],
  "components": [
    {
      "id": 1,
      "identification_color_index": 0,
      "name": "01_Mounting_Frame_Rail",
      "parent": 0
    },
    {
      "id": 24,
      "identification_color_index": 1,
      "name": "02_Aozoom_W5_Pod",
      "parent": 0
    },
    {
      "id": 50,
      "identification_color_index": 2,
      "name": "03_U_Cradle_Bracket",
      "parent": 0
    },
    {
      "id": 69,
      "identification_color_index": 3,
      "name": "04A_Door_Hinge_Fixed",
      "parent": 0
    },
    {
      "id": 77,
      "identification_color_index": 4,
      "name": "04B_Door_Hinge_Moving",
      "parent": 0
    },
    {
      "id": 88,
      "identification_color_index": 5,
      "name": "05_Servo_25kg_DS3225",
      "parent": 0
    },
    {
      "id": 97,
      "identification_color_index": 6,
      "name": "06_Servo_Horn_25T",
      "parent": 0
    },
    {
      "id": 106,
      "identification_color_index": 7,
      "name": "07_Pushrod_SI3TK_52mm",
      "parent": 0
    },
    {
      "id": 119,
      "identification_color_index": 8,
      "name": "08_Preload_Tension_Spring",
      "parent": 0
    },
    {
      "id": 129,
      "identification_color_index": 9,
      "name": "Bolt_Servo_M4_1",
      "parent": 0,
      "metadata": {
        "description": "Socket head cap screw M4x12",
        "part_number": "ISO 4762 M4x12"
      }
    },
    {
      "id": 136,
      "identification_color_index": 10,
      "name": "Bolt_Servo_M4_2",
      "parent": 0,
      "metadata": {
        "description": "Socket head cap screw M4x12",
        "part_number": "ISO 4762 M4x12"
      }
    },
    {
      "id": 143,
      "identification_color_index": 11,
      "name": "Bolt_Servo_M4_3",
      "parent": 0,
      "metadata": {
        "description": "Socket head cap screw M4x12",
        "part_number": "ISO 4762 M4x12"
      }
    },
    {
      "id": 150,
      "identification_color_index": 12,
      "name": "Bolt_Servo_M4_4",
      "parent": 0,
      "metadata": {
        "description": "Socket head cap screw M4x12",
        "part_number": "ISO 4762 M4x12"
      }
    },
    {
      "id": 157,
      "identification_color_index": 13,
      "name": "Bolt_Pivot_M6",
      "parent": 0,
      "metadata": {
        "description": "Socket head cap screw M6x20",
        "part_number": "ISO 4762 M6x20"
      }
    },
    {
      "id": 164,
      "identification_color_index": 14,
      "name": "Bolt_PushrodA_M3",
      "parent": 0,
      "metadata": {
        "description": "Socket head cap screw M3x12",
        "part_number": "ISO 4762 M3x12"
      }
    },
    {
      "id": 171,
      "identification_color_index": 15,
      "name": "Bolt_PushrodB_M3",
      "parent": 0,
      "metadata": {
        "description": "Socket head cap screw M3x12",
        "part_number": "ISO 4762 M3x12"
      }
    },
    {
      "id": 178,
      "identification_color_index": 16,
      "name": "Bolt_CradleSide_M5_1",
      "parent": 0,
      "metadata": {
        "description": "Socket head cap screw M5x12",
        "part_number": "ISO 4762 M5x12"
      }
    },
    {
      "id": 185,
      "identification_color_index": 17,
      "name": "Bolt_CradleSide_M5_2",
      "parent": 0,
      "metadata": {
        "description": "Socket head cap screw M5x12",
        "part_number": "ISO 4762 M5x12"
      }
    },
    {
      "id": 192,
      "identification_color_index": 18,
      "name": "Bolt_CradleSide_M5_3",
      "parent": 0,
      "metadata": {
        "description": "Socket head cap screw M5x12",
        "part_number": "ISO 4762 M5x12"
      }
    },
    {
      "id": 199,
      "identification_color_index": 19,
      "name": "Bolt_CradleSide_M5_4",
      "parent": 0,
      "metadata": {
        "description": "Socket head cap screw M5x12",
        "part_number": "ISO 4762 M5x12"
      }
    },
    {
      "id": 206,
      "identification_color_index": 20,
      "name": "Bolt_CradleBot_M6_1",
      "parent": 0,
      "metadata": {
        "description": "Button head cap screw M6x10",
        "part_number": "ISO 7380-1 M6x10"
      }
    },
    {
      "id": 213,
      "identification_color_index": 21,
      "name": "Bolt_CradleBot_M6_2",
      "parent": 0,
      "metadata": {
        "description": "Button head cap screw M6x10",
        "part_number": "ISO 7380-1 M6x10"
      }
    },
    {
      "id": 220,
      "identification_color_index": 22,
      "name": "Bolt_CradleBot_M6_3",
      "parent": 0,
      "metadata": {
        "description": "Button head cap screw M6x10",
        "part_number": "ISO 7380-1 M6x10"
      }
    },
    {
      "id": 227,
      "identification_color_index": 23,
      "name": "Screw_HingeFixed_M5_1",
      "parent": 0,
      "metadata": {
        "description": "Countersunk socket screw M5x10",
        "part_number": "ISO 10642 M5x10"
      }
    },
    {
      "id": 234,
      "identification_color_index": 24,
      "name": "Screw_HingeFixed_M5_2",
      "parent": 0,
      "metadata": {
        "description": "Countersunk socket screw M5x10",
        "part_number": "ISO 10642 M5x10"
      }
    },
    {
      "id": 241,
      "identification_color_index": 25,
      "name": "Screw_HingeFixed_M5_3",
      "parent": 0,
      "metadata": {
        "description": "Countersunk socket screw M5x10",
        "part_number": "ISO 10642 M5x10"
      }
    },
    {
      "id": 248,
      "identification_color_index": 26,
      "name": "Screw_HingeMove_M5_1",
      "parent": 0,
      "metadata": {
        "description": "Countersunk socket screw M5x10",
        "part_number": "ISO 10642 M5x10"
      }
    },
    {
      "id": 255,
      "identification_color_index": 27,
      "name": "Screw_HingeMove_M5_2",
      "parent": 0,
      "metadata": {
        "description": "Countersunk socket screw M5x10",
        "part_number": "ISO 10642 M5x10"
      }
    },
    {
      "id": 262,
      "identification_color_index": 28,
      "name": "Screw_HingeMove_M5_3",
      "parent": 0,
      "metadata": {
        "description": "Countersunk socket screw M5x10",
        "part_number": "ISO 10642 M5x10"
      }
    },
    {
      "id": 269,
      "identification_color_index": 29,
      "name": "Bolt_CrashBar_M8_1",
      "parent": 0,
      "metadata": {
        "description": "Hex head bolt / screw M8x20",
        "part_number": "ISO 4017 M8x20"
      }
    },
    {
      "id": 276,
      "identification_color_index": 30,
      "name": "Bolt_CrashBar_M8_2",
      "parent": 0,
      "metadata": {
        "description": "Hex head bolt / screw M8x20",
        "part_number": "ISO 4017 M8x20"
      }
    },
    {
      "id": 283,
      "identification_color_index": 31,
      "name": "Bolt_Bumper_M6_1",
      "parent": 0,
      "metadata": {
        "description": "Hex head bolt / screw M6x16",
        "part_number": "ISO 4017 M6x16"
      }
    },
    {
      "id": 290,
      "identification_color_index": 32,
      "name": "Bolt_Bumper_M6_2",
      "parent": 0,
      "metadata": {
        "description": "Hex head bolt / screw M6x16",
        "part_number": "ISO 4017 M6x16"
      }
    }
  ],
  "next_component_color_index": 33,
  "occurrences": [
    {
      "id": 2,
      "component": 1,
      "parent": 0,
      "name": "01_Mounting_Frame_Rail:1",
      "transform": [
        [1.0, 0.0, 0.0, 0.0],
        [0.0, 1.0, 0.0, 0.0],
        [0.0, 0.0, 1.0, 0.0],
        [0.0, 0.0, 0.0, 1.0]
      ],
      "grounded": true
    },
    {
      "id": 25,
      "component": 24,
      "parent": 0,
      "name": "02_Aozoom_W5_Pod:1",
      "transform": [
        [1.0, 0.0, 0.0, 0.0],
        [0.0, 1.0, 0.0, 0.0],
        [0.0, 0.0, 1.0, 0.0],
        [0.0, 0.0, 0.0, 1.0]
      ],
      "grounded": false
    },
    {
      "id": 51,
      "component": 50,
      "parent": 0,
      "name": "03_U_Cradle_Bracket:1",
      "transform": [
        [1.0, 0.0, 0.0, 0.0],
        [0.0, 1.0, 0.0, 0.0],
        [0.0, 0.0, 1.0, 0.0],
        [0.0, 0.0, 0.0, 1.0]
      ],
      "grounded": false
    },
    {
      "id": 70,
      "component": 69,
      "parent": 0,
      "name": "04A_Door_Hinge_Fixed:1",
      "transform": [
        [1.0, 0.0, 0.0, 0.0],
        [0.0, 1.0, 0.0, 0.0],
        [0.0, 0.0, 1.0, 0.0],
        [0.0, 0.0, 0.0, 1.0]
      ],
      "grounded": false
    },
    {
      "id": 78,
      "component": 77,
      "parent": 0,
      "name": "04B_Door_Hinge_Moving:1",
      "transform": [
        [1.0, 0.0, 0.0, 0.0],
        [0.0, 1.0, 0.0, 0.0],
        [0.0, 0.0, 1.0, 0.0],
        [0.0, 0.0, 0.0, 1.0]
      ],
      "grounded": false
    },
    {
      "id": 89,
      "component": 88,
      "parent": 0,
      "name": "05_Servo_25kg_DS3225:1",
      "transform": [
        [1.0, 0.0, 0.0, 0.0],
        [0.0, 1.0, 0.0, 0.0],
        [0.0, 0.0, 1.0, 0.0],
        [0.0, 0.0, 0.0, 1.0]
      ],
      "grounded": false
    },
    {
      "id": 98,
      "component": 97,
      "parent": 0,
      "name": "06_Servo_Horn_25T:1",
      "transform": [
        [1.0, 0.0, 0.0, 0.0],
        [0.0, 1.0, 0.0, 0.0],
        [0.0, 0.0, 1.0, 0.0],
        [0.0, 0.0, 0.0, 1.0]
      ],
      "grounded": false
    },
    {
      "id": 107,
      "component": 106,
      "parent": 0,
      "name": "07_Pushrod_SI3TK_52mm:1",
      "transform": [
        [1.0, 0.0, 0.0, 0.0],
        [0.0, 1.0, 0.0, 0.0],
        [0.0, 0.0, 1.0, 0.0],
        [0.0, 0.0, 0.0, 1.0]
      ],
      "grounded": false
    },
    {
      "id": 120,
      "component": 119,
      "parent": 0,
      "name": "08_Preload_Tension_Spring:1",
      "transform": [
        [1.0, 0.0, 0.0, 0.0],
        [0.0, 1.0, 0.0, 0.0],
        [0.0, 0.0, 1.0, 0.0],
        [0.0, 0.0, 0.0, 1.0]
      ],
      "grounded": false
    },
    {
      "id": 130,
      "component": 129,
      "parent": 0,
      "name": "Bolt_Servo_M4_1:1",
      "transform": [
        [1.0, 0.0, 0.0, 0.0],
        [0.0, 1.0, 0.0, 0.0],
        [0.0, 0.0, 1.0, 0.0],
        [-5.0, 84.0, -34.75, 1.0]
      ],
      "grounded": false
    },
    {
      "id": 137,
      "component": 136,
      "parent": 0,
      "name": "Bolt_Servo_M4_2:1",
      "transform": [
        [1.0, 0.0, 0.0, 0.0],
        [0.0, 1.0, 0.0, 0.0],
        [0.0, 0.0, 1.0, 0.0],
        [5.0, 84.0, -34.75, 1.0]
      ],
      "grounded": false
    },
    {
      "id": 144,
      "component": 143,
      "parent": 0,
      "name": "Bolt_Servo_M4_3:1",
      "transform": [
        [1.0, 0.0, 0.0, 0.0],
        [0.0, 1.0, 0.0, 0.0],
        [0.0, 0.0, 1.0, 0.0],
        [-5.0, 84.0, 14.75, 1.0]
      ],
      "grounded": false
    },
    {
      "id": 151,
      "component": 150,
      "parent": 0,
      "name": "Bolt_Servo_M4_4:1",
      "transform": [
        [1.0, 0.0, 0.0, 0.0],
        [0.0, 1.0, 0.0, 0.0],
        [0.0, 0.0, 1.0, 0.0],
        [5.0, 84.0, 14.75, 1.0]
      ],
      "grounded": false
    },
    {
      "id": 158,
      "component": 157,
      "parent": 0,
      "name": "Bolt_Pivot_M6:1",
      "transform": [
        [1.0, 0.0, 0.0, 0.0],
        [0.0, 1.0, 0.0, 0.0],
        [0.0, 0.0, 1.0, 0.0],
        [52.0, 80.0, 0.0, 1.0]
      ],
      "grounded": false
    },
    {
      "id": 165,
      "component": 164,
      "parent": 0,
      "name": "Bolt_PushrodA_M3:1",
      "transform": [
        [1.0, 0.0, 0.0, 0.0],
        [0.0, 1.0, 0.0, 0.0],
        [0.0, 0.0, 1.0, 0.0],
        [-10.0, 72.3, 17.32, 1.0]
      ],
      "grounded": false
    },
    {
      "id": 172,
      "component": 171,
      "parent": 0,
      "name": "Bolt_PushrodB_M3:1",
      "transform": [
        [1.0, 0.0, 0.0, 0.0],
        [0.0, 1.0, 0.0, 0.0],
        [0.0, 0.0, 1.0, 0.0],
        [42.0, 72.3, 17.32, 1.0]
      ],
      "grounded": false
    },
    {
      "id": 179,
      "component": 178,
      "parent": 0,
      "name": "Bolt_CradleSide_M5_1:1",
      "transform": [
        [1.0, 0.0, 0.0, 0.0],
        [0.0, 1.0, 0.0, 0.0],
        [0.0, 0.0, 1.0, 0.0],
        [52.0, -68.5, 0.0, 1.0]
      ],
      "grounded": false
    },
    {
      "id": 186,
      "component": 185,
      "parent": 0,
      "name": "Bolt_CradleSide_M5_2:1",
      "transform": [
        [1.0, 0.0, 0.0, 0.0],
        [0.0, 1.0, 0.0, 0.0],
        [0.0, 0.0, 1.0, 0.0],
        [38.0, -68.5, 0.0, 1.0]
      ],
      "grounded": false
    },
    {
      "id": 193,
      "component": 192,
      "parent": 0,
      "name": "Bolt_CradleSide_M5_3:1",
      "transform": [
        [1.0, 0.0, 0.0, 0.0],
        [0.0, 1.0, 0.0, 0.0],
        [0.0, 0.0, 1.0, 0.0],
        [38.0, 68.5, 0.0, 1.0]
      ],
      "grounded": false
    },
    {
      "id": 200,
      "component": 199,
      "parent": 0,
      "name": "Bolt_CradleSide_M5_4:1",
      "transform": [
        [1.0, 0.0, 0.0, 0.0],
        [0.0, 1.0, 0.0, 0.0],
        [0.0, 0.0, 1.0, 0.0],
        [58.0, 68.5, -10.0, 1.0]
      ],
      "grounded": false
    },
    {
      "id": 207,
      "component": 206,
      "parent": 0,
      "name": "Bolt_CradleBot_M6_1:1",
      "transform": [
        [1.0, 0.0, 0.0, 0.0],
        [0.0, 1.0, 0.0, 0.0],
        [0.0, 0.0, 1.0, 0.0],
        [52.0, -20.0, -23.5, 1.0]
      ],
      "grounded": false
    },
    {
      "id": 214,
      "component": 213,
      "parent": 0,
      "name": "Bolt_CradleBot_M6_2:1",
      "transform": [
        [1.0, 0.0, 0.0, 0.0],
        [0.0, 1.0, 0.0, 0.0],
        [0.0, 0.0, 1.0, 0.0],
        [52.0, 0.0, -23.5, 1.0]
      ],
      "grounded": false
    },
    {
      "id": 221,
      "component": 220,
      "parent": 0,
      "name": "Bolt_CradleBot_M6_3:1",
      "transform": [
        [1.0, 0.0, 0.0, 0.0],
        [0.0, 1.0, 0.0, 0.0],
        [0.0, 0.0, 1.0, 0.0],
        [52.0, 20.0, -23.5, 1.0]
      ],
      "grounded": false
    },
    {
      "id": 228,
      "component": 227,
      "parent": 0,
      "name": "Screw_HingeFixed_M5_1:1",
      "transform": [
        [1.0, 0.0, 0.0, 0.0],
        [0.0, 1.0, 0.0, 0.0],
        [0.0, 0.0, 1.0, 0.0],
        [34.0, -94.0, 0.0, 1.0]
      ],
      "grounded": false
    },
    {
      "id": 235,
      "component": 234,
      "parent": 0,
      "name": "Screw_HingeFixed_M5_2:1",
      "transform": [
        [1.0, 0.0, 0.0, 0.0],
        [0.0, 1.0, 0.0, 0.0],
        [0.0, 0.0, 1.0, 0.0],
        [34.0, -84.0, 0.0, 1.0]
      ],
      "grounded": false
    },
    {
      "id": 242,
      "component": 241,
      "parent": 0,
      "name": "Screw_HingeFixed_M5_3:1",
      "transform": [
        [1.0, 0.0, 0.0, 0.0],
        [0.0, 1.0, 0.0, 0.0],
        [0.0, 0.0, 1.0, 0.0],
        [34.0, -74.0, 0.0, 1.0]
      ],
      "grounded": false
    },
    {
      "id": 249,
      "component": 248,
      "parent": 0,
      "name": "Screw_HingeMove_M5_1:1",
      "transform": [
        [1.0, 0.0, 0.0, 0.0],
        [0.0, 1.0, 0.0, 0.0],
        [0.0, 0.0, 1.0, 0.0],
        [63.5506, -94.0, -4.4255, 1.0]
      ],
      "grounded": false
    },
    {
      "id": 256,
      "component": 255,
      "parent": 0,
      "name": "Screw_HingeMove_M5_2:1",
      "transform": [
        [1.0, 0.0, 0.0, 0.0],
        [0.0, 1.0, 0.0, 0.0],
        [0.0, 0.0, 1.0, 0.0],
        [63.5506, -84.0, -4.4255, 1.0]
      ],
      "grounded": false
    },
    {
      "id": 263,
      "component": 262,
      "parent": 0,
      "name": "Screw_HingeMove_M5_3:1",
      "transform": [
        [1.0, 0.0, 0.0, 0.0],
        [0.0, 1.0, 0.0, 0.0],
        [0.0, 0.0, 1.0, 0.0],
        [63.5506, -74.0, -4.4255, 1.0]
      ],
      "grounded": false
    },
    {
      "id": 270,
      "component": 269,
      "parent": 0,
      "name": "Bolt_CrashBar_M8_1:1",
      "transform": [
        [1.0, 0.0, 0.0, 0.0],
        [0.0, 1.0, 0.0, 0.0],
        [0.0, 0.0, 1.0, 0.0],
        [-18.0, -40.0, -10.0, 1.0]
      ],
      "grounded": false
    },
    {
      "id": 277,
      "component": 276,
      "parent": 0,
      "name": "Bolt_CrashBar_M8_2:1",
      "transform": [
        [1.0, 0.0, 0.0, 0.0],
        [0.0, 1.0, 0.0, 0.0],
        [0.0, 0.0, 1.0, 0.0],
        [-18.0, 40.0, -10.0, 1.0]
      ],
      "grounded": false
    },
    {
      "id": 284,
      "component": 283,
      "parent": 0,
      "name": "Bolt_Bumper_M6_1:1",
      "transform": [
        [1.0, 0.0, 0.0, 0.0],
        [0.0, 1.0, 0.0, 0.0],
        [0.0, 0.0, 1.0, 0.0],
        [10.0, -76.0, -13.0, 1.0]
      ],
      "grounded": false
    },
    {
      "id": 291,
      "component": 290,
      "parent": 0,
      "name": "Bolt_Bumper_M6_2:1",
      "transform": [
        [1.0, 0.0, 0.0, 0.0],
        [0.0, 1.0, 0.0, 0.0],
        [0.0, 0.0, 1.0, 0.0],
        [59.0, -76.0, -13.0, 1.0]
      ],
      "grounded": false
    }
  ],
  "assembly": {
    "joints": [
      {
        "id": 297,
        "name": "Mount_Hinge_Fixed",
        "kind": "rigid",
        "a": {
          "occurrence": 2,
          "snap": {
            "type": "point",
            "point": [34.0, -84.0, -3.0]
          }
        },
        "b": {
          "occurrence": 70,
          "snap": {
            "type": "point",
            "point": [34.0, -84.0, -3.0]
          }
        },
        "values": [],
        "limits": [],
        "flip": true,
        "offset": 0.0,
        "offset_xy": [0.0, 0.0],
        "angle": 0.0
      },
      {
        "id": 298,
        "name": "Mount_Servo",
        "kind": "rigid",
        "a": {
          "occurrence": 2,
          "snap": {
            "type": "point",
            "point": [0.0, 80.0, 0.0]
          }
        },
        "b": {
          "occurrence": 89,
          "snap": {
            "type": "point",
            "point": [0.0, 80.0, 0.0]
          }
        },
        "values": [],
        "limits": [],
        "flip": true,
        "offset": 0.0,
        "offset_xy": [0.0, 0.0],
        "angle": 0.0
      },
      {
        "id": 299,
        "name": "Mount_Spring",
        "kind": "rigid",
        "a": {
          "occurrence": 2,
          "snap": {
            "type": "point",
            "point": [20.0, -68.0, -18.0]
          }
        },
        "b": {
          "occurrence": 120,
          "snap": {
            "type": "point",
            "point": [20.0, -68.0, -18.0]
          }
        },
        "values": [],
        "limits": [],
        "flip": true,
        "offset": 0.0,
        "offset_xy": [0.0, 0.0],
        "angle": 0.0
      },
      {
        "id": 300,
        "name": "Pivot_Light_O4",
        "kind": "revolute",
        "a": {
          "occurrence": 2,
          "snap": {
            "type": "point",
            "point": [52.0, 74.0, 0.0],
            "z": [0.0, 1.0, 0.0],
            "x": [1.0, 0.0, 0.0]
          }
        },
        "b": {
          "occurrence": 51,
          "snap": {
            "type": "point",
            "point": [52.0, 74.0, 0.0],
            "z": [0.0, 1.0, 0.0],
            "x": [1.0, 0.0, 0.0]
          }
        },
        "values": [0.0],
        "limits": [
          [-0.5235987755982988, 1.5707963267948966]
        ],
        "flip": true,
        "offset": 0.0,
        "offset_xy": [0.0, 0.0],
        "angle": 0.0
      },
      {
        "id": 301,
        "name": "Pod_In_Cradle",
        "kind": "rigid",
        "a": {
          "occurrence": 51,
          "snap": {
            "type": "point",
            "point": [52.0, 0.0, -19.5]
          }
        },
        "b": {
          "occurrence": 25,
          "snap": {
            "type": "point",
            "point": [52.0, 0.0, -19.5]
          }
        },
        "values": [],
        "limits": [],
        "flip": true,
        "offset": 0.0,
        "offset_xy": [0.0, 0.0],
        "angle": 0.0
      },
      {
        "id": 302,
        "name": "Hinge_On_Cradle",
        "kind": "rigid",
        "a": {
          "occurrence": 51,
          "snap": {
            "type": "point",
            "point": [52.0, -68.5, 0.0]
          }
        },
        "b": {
          "occurrence": 78,
          "snap": {
            "type": "point",
            "point": [52.0, -68.5, 0.0]
          }
        },
        "values": [],
        "limits": [],
        "flip": true,
        "offset": 0.0,
        "offset_xy": [0.0, 0.0],
        "angle": 0.0
      },
      {
        "id": 303,
        "name": "Pivot_Servo_O2",
        "kind": "revolute",
        "a": {
          "occurrence": 89,
          "snap": {
            "type": "point",
            "point": [0.0, 71.5, 0.0],
            "z": [0.0, 1.0, 0.0],
            "x": [1.0, 0.0, 0.0]
          }
        },
        "b": {
          "occurrence": 98,
          "snap": {
            "type": "point",
            "point": [0.0, 71.5, 0.0],
            "z": [0.0, 1.0, 0.0],
            "x": [1.0, 0.0, 0.0]
          }
        },
        "values": [0.0],
        "limits": [
          [-0.5235987755982988, 1.5707963267948966]
        ],
        "flip": true,
        "offset": 0.0,
        "offset_xy": [0.0, 0.0],
        "angle": 0.0
      },
      {
        "id": 304,
        "name": "Pin_Horn_A",
        "kind": "revolute",
        "a": {
          "occurrence": 98,
          "snap": {
            "type": "point",
            "point": [-10.0, 70.0, 17.32],
            "z": [0.0, 1.0, 0.0],
            "x": [1.0, 0.0, 0.0]
          }
        },
        "b": {
          "occurrence": 107,
          "snap": {
            "type": "point",
            "point": [-10.0, 70.0, 17.32],
            "z": [0.0, 1.0, 0.0],
            "x": [1.0, 0.0, 0.0]
          }
        },
        "values": [0.0],
        "limits": [
          null
        ],
        "flip": true,
        "offset": 0.0,
        "offset_xy": [0.0, 0.0],
        "angle": 0.0
      },
      {
        "id": 305,
        "name": "Pin_Lever_B",
        "kind": "revolute",
        "a": {
          "occurrence": 51,
          "snap": {
            "type": "point",
            "point": [42.0, 70.0, 17.32],
            "z": [0.0, 1.0, 0.0],
            "x": [1.0, 0.0, 0.0]
          }
        },
        "b": {
          "occurrence": 107,
          "snap": {
            "type": "point",
            "point": [42.0, 70.0, 17.32],
            "z": [0.0, 1.0, 0.0],
            "x": [1.0, 0.0, 0.0]
          }
        },
        "values": [0.0],
        "limits": [
          null
        ],
        "flip": true,
        "offset": 0.0,
        "offset_xy": [0.0, 0.0],
        "angle": 0.0
      },
      {
        "id": 306,
        "name": "Tie_Bolt_0",
        "kind": "rigid",
        "a": {
          "occurrence": 89,
          "snap": {
            "type": "point",
            "point": [-5.0, 84.0, -34.75]
          }
        },
        "b": {
          "occurrence": 130,
          "snap": {
            "type": "point",
            "point": [0.0, 0.0, 0.0]
          }
        },
        "values": [],
        "limits": [],
        "flip": true,
        "offset": 0.0,
        "offset_xy": [0.0, 0.0],
        "angle": 0.0
      },
      {
        "id": 307,
        "name": "Tie_Bolt_1",
        "kind": "rigid",
        "a": {
          "occurrence": 89,
          "snap": {
            "type": "point",
            "point": [5.0, 84.0, -34.75]
          }
        },
        "b": {
          "occurrence": 137,
          "snap": {
            "type": "point",
            "point": [0.0, 0.0, 0.0]
          }
        },
        "values": [],
        "limits": [],
        "flip": true,
        "offset": 0.0,
        "offset_xy": [0.0, 0.0],
        "angle": 0.0
      },
      {
        "id": 308,
        "name": "Tie_Bolt_2",
        "kind": "rigid",
        "a": {
          "occurrence": 89,
          "snap": {
            "type": "point",
            "point": [-5.0, 84.0, 14.75]
          }
        },
        "b": {
          "occurrence": 144,
          "snap": {
            "type": "point",
            "point": [0.0, 0.0, 0.0]
          }
        },
        "values": [],
        "limits": [],
        "flip": true,
        "offset": 0.0,
        "offset_xy": [0.0, 0.0],
        "angle": 0.0
      },
      {
        "id": 309,
        "name": "Tie_Bolt_3",
        "kind": "rigid",
        "a": {
          "occurrence": 89,
          "snap": {
            "type": "point",
            "point": [5.0, 84.0, 14.75]
          }
        },
        "b": {
          "occurrence": 151,
          "snap": {
            "type": "point",
            "point": [0.0, 0.0, 0.0]
          }
        },
        "values": [],
        "limits": [],
        "flip": true,
        "offset": 0.0,
        "offset_xy": [0.0, 0.0],
        "angle": 0.0
      },
      {
        "id": 310,
        "name": "Tie_Bolt_4",
        "kind": "rigid",
        "a": {
          "occurrence": 2,
          "snap": {
            "type": "point",
            "point": [52.0, 80.0, 0.0]
          }
        },
        "b": {
          "occurrence": 158,
          "snap": {
            "type": "point",
            "point": [0.0, 0.0, 0.0]
          }
        },
        "values": [],
        "limits": [],
        "flip": true,
        "offset": 0.0,
        "offset_xy": [0.0, 0.0],
        "angle": 0.0
      },
      {
        "id": 311,
        "name": "Tie_Bolt_5",
        "kind": "rigid",
        "a": {
          "occurrence": 98,
          "snap": {
            "type": "point",
            "point": [-10.0, 72.3, 17.32]
          }
        },
        "b": {
          "occurrence": 165,
          "snap": {
            "type": "point",
            "point": [0.0, 0.0, 0.0]
          }
        },
        "values": [],
        "limits": [],
        "flip": true,
        "offset": 0.0,
        "offset_xy": [0.0, 0.0],
        "angle": 0.0
      },
      {
        "id": 312,
        "name": "Tie_Bolt_6",
        "kind": "rigid",
        "a": {
          "occurrence": 51,
          "snap": {
            "type": "point",
            "point": [42.0, 72.3, 17.32]
          }
        },
        "b": {
          "occurrence": 172,
          "snap": {
            "type": "point",
            "point": [0.0, 0.0, 0.0]
          }
        },
        "values": [],
        "limits": [],
        "flip": true,
        "offset": 0.0,
        "offset_xy": [0.0, 0.0],
        "angle": 0.0
      },
      {
        "id": 313,
        "name": "Tie_Bolt_7",
        "kind": "rigid",
        "a": {
          "occurrence": 51,
          "snap": {
            "type": "point",
            "point": [52.0, -68.5, 0.0]
          }
        },
        "b": {
          "occurrence": 179,
          "snap": {
            "type": "point",
            "point": [0.0, 0.0, 0.0]
          }
        },
        "values": [],
        "limits": [],
        "flip": true,
        "offset": 0.0,
        "offset_xy": [0.0, 0.0],
        "angle": 0.0
      },
      {
        "id": 314,
        "name": "Tie_Bolt_8",
        "kind": "rigid",
        "a": {
          "occurrence": 51,
          "snap": {
            "type": "point",
            "point": [38.0, -68.5, 0.0]
          }
        },
        "b": {
          "occurrence": 186,
          "snap": {
            "type": "point",
            "point": [0.0, 0.0, 0.0]
          }
        },
        "values": [],
        "limits": [],
        "flip": true,
        "offset": 0.0,
        "offset_xy": [0.0, 0.0],
        "angle": 0.0
      },
      {
        "id": 315,
        "name": "Tie_Bolt_9",
        "kind": "rigid",
        "a": {
          "occurrence": 51,
          "snap": {
            "type": "point",
            "point": [38.0, 68.5, 0.0]
          }
        },
        "b": {
          "occurrence": 193,
          "snap": {
            "type": "point",
            "point": [0.0, 0.0, 0.0]
          }
        },
        "values": [],
        "limits": [],
        "flip": true,
        "offset": 0.0,
        "offset_xy": [0.0, 0.0],
        "angle": 0.0
      },
      {
        "id": 316,
        "name": "Tie_Bolt_10",
        "kind": "rigid",
        "a": {
          "occurrence": 51,
          "snap": {
            "type": "point",
            "point": [58.0, 68.5, -10.0]
          }
        },
        "b": {
          "occurrence": 200,
          "snap": {
            "type": "point",
            "point": [0.0, 0.0, 0.0]
          }
        },
        "values": [],
        "limits": [],
        "flip": true,
        "offset": 0.0,
        "offset_xy": [0.0, 0.0],
        "angle": 0.0
      },
      {
        "id": 317,
        "name": "Tie_Bolt_11",
        "kind": "rigid",
        "a": {
          "occurrence": 51,
          "snap": {
            "type": "point",
            "point": [52.0, -20.0, -23.5]
          }
        },
        "b": {
          "occurrence": 207,
          "snap": {
            "type": "point",
            "point": [0.0, 0.0, 0.0]
          }
        },
        "values": [],
        "limits": [],
        "flip": true,
        "offset": 0.0,
        "offset_xy": [0.0, 0.0],
        "angle": 0.0
      },
      {
        "id": 318,
        "name": "Tie_Bolt_12",
        "kind": "rigid",
        "a": {
          "occurrence": 51,
          "snap": {
            "type": "point",
            "point": [52.0, 0.0, -23.5]
          }
        },
        "b": {
          "occurrence": 214,
          "snap": {
            "type": "point",
            "point": [0.0, 0.0, 0.0]
          }
        },
        "values": [],
        "limits": [],
        "flip": true,
        "offset": 0.0,
        "offset_xy": [0.0, 0.0],
        "angle": 0.0
      },
      {
        "id": 319,
        "name": "Tie_Bolt_13",
        "kind": "rigid",
        "a": {
          "occurrence": 51,
          "snap": {
            "type": "point",
            "point": [52.0, 20.0, -23.5]
          }
        },
        "b": {
          "occurrence": 221,
          "snap": {
            "type": "point",
            "point": [0.0, 0.0, 0.0]
          }
        },
        "values": [],
        "limits": [],
        "flip": true,
        "offset": 0.0,
        "offset_xy": [0.0, 0.0],
        "angle": 0.0
      },
      {
        "id": 320,
        "name": "Tie_Bolt_14",
        "kind": "rigid",
        "a": {
          "occurrence": 70,
          "snap": {
            "type": "point",
            "point": [34.0, -94.0, 0.0]
          }
        },
        "b": {
          "occurrence": 228,
          "snap": {
            "type": "point",
            "point": [0.0, 0.0, 0.0]
          }
        },
        "values": [],
        "limits": [],
        "flip": true,
        "offset": 0.0,
        "offset_xy": [0.0, 0.0],
        "angle": 0.0
      },
      {
        "id": 321,
        "name": "Tie_Bolt_15",
        "kind": "rigid",
        "a": {
          "occurrence": 70,
          "snap": {
            "type": "point",
            "point": [34.0, -84.0, 0.0]
          }
        },
        "b": {
          "occurrence": 235,
          "snap": {
            "type": "point",
            "point": [0.0, 0.0, 0.0]
          }
        },
        "values": [],
        "limits": [],
        "flip": true,
        "offset": 0.0,
        "offset_xy": [0.0, 0.0],
        "angle": 0.0
      },
      {
        "id": 322,
        "name": "Tie_Bolt_16",
        "kind": "rigid",
        "a": {
          "occurrence": 70,
          "snap": {
            "type": "point",
            "point": [34.0, -74.0, 0.0]
          }
        },
        "b": {
          "occurrence": 242,
          "snap": {
            "type": "point",
            "point": [0.0, 0.0, 0.0]
          }
        },
        "values": [],
        "limits": [],
        "flip": true,
        "offset": 0.0,
        "offset_xy": [0.0, 0.0],
        "angle": 0.0
      },
      {
        "id": 323,
        "name": "Tie_Bolt_17",
        "kind": "rigid",
        "a": {
          "occurrence": 78,
          "snap": {
            "type": "point",
            "point": [63.5506, -94.0, -4.4255]
          }
        },
        "b": {
          "occurrence": 249,
          "snap": {
            "type": "point",
            "point": [0.0, 0.0, 0.0]
          }
        },
        "values": [],
        "limits": [],
        "flip": true,
        "offset": 0.0,
        "offset_xy": [0.0, 0.0],
        "angle": 0.0
      },
      {
        "id": 324,
        "name": "Tie_Bolt_18",
        "kind": "rigid",
        "a": {
          "occurrence": 78,
          "snap": {
            "type": "point",
            "point": [63.5506, -84.0, -4.4255]
          }
        },
        "b": {
          "occurrence": 256,
          "snap": {
            "type": "point",
            "point": [0.0, 0.0, 0.0]
          }
        },
        "values": [],
        "limits": [],
        "flip": true,
        "offset": 0.0,
        "offset_xy": [0.0, 0.0],
        "angle": 0.0
      },
      {
        "id": 325,
        "name": "Tie_Bolt_19",
        "kind": "rigid",
        "a": {
          "occurrence": 78,
          "snap": {
            "type": "point",
            "point": [63.5506, -74.0, -4.4255]
          }
        },
        "b": {
          "occurrence": 263,
          "snap": {
            "type": "point",
            "point": [0.0, 0.0, 0.0]
          }
        },
        "values": [],
        "limits": [],
        "flip": true,
        "offset": 0.0,
        "offset_xy": [0.0, 0.0],
        "angle": 0.0
      },
      {
        "id": 326,
        "name": "Tie_Bolt_20",
        "kind": "rigid",
        "a": {
          "occurrence": 2,
          "snap": {
            "type": "point",
            "point": [-18.0, -40.0, -10.0]
          }
        },
        "b": {
          "occurrence": 270,
          "snap": {
            "type": "point",
            "point": [0.0, 0.0, 0.0]
          }
        },
        "values": [],
        "limits": [],
        "flip": true,
        "offset": 0.0,
        "offset_xy": [0.0, 0.0],
        "angle": 0.0
      },
      {
        "id": 327,
        "name": "Tie_Bolt_21",
        "kind": "rigid",
        "a": {
          "occurrence": 2,
          "snap": {
            "type": "point",
            "point": [-18.0, 40.0, -10.0]
          }
        },
        "b": {
          "occurrence": 277,
          "snap": {
            "type": "point",
            "point": [0.0, 0.0, 0.0]
          }
        },
        "values": [],
        "limits": [],
        "flip": true,
        "offset": 0.0,
        "offset_xy": [0.0, 0.0],
        "angle": 0.0
      },
      {
        "id": 328,
        "name": "Tie_Bolt_22",
        "kind": "rigid",
        "a": {
          "occurrence": 2,
          "snap": {
            "type": "point",
            "point": [10.0, -76.0, -13.0]
          }
        },
        "b": {
          "occurrence": 284,
          "snap": {
            "type": "point",
            "point": [0.0, 0.0, 0.0]
          }
        },
        "values": [],
        "limits": [],
        "flip": true,
        "offset": 0.0,
        "offset_xy": [0.0, 0.0],
        "angle": 0.0
      },
      {
        "id": 329,
        "name": "Tie_Bolt_23",
        "kind": "rigid",
        "a": {
          "occurrence": 2,
          "snap": {
            "type": "point",
            "point": [59.0, -76.0, -13.0]
          }
        },
        "b": {
          "occurrence": 291,
          "snap": {
            "type": "point",
            "point": [0.0, 0.0, 0.0]
          }
        },
        "values": [],
        "limits": [],
        "flip": true,
        "offset": 0.0,
        "offset_xy": [0.0, 0.0],
        "angle": 0.0
      }
    ]
  },
  "parts": {
    "129": {
      "family": "socket_head_cap_screw",
      "size": "M4",
      "length": 12.0
    },
    "136": {
      "family": "socket_head_cap_screw",
      "size": "M4",
      "length": 12.0
    },
    "143": {
      "family": "socket_head_cap_screw",
      "size": "M4",
      "length": 12.0
    },
    "150": {
      "family": "socket_head_cap_screw",
      "size": "M4",
      "length": 12.0
    },
    "157": {
      "family": "socket_head_cap_screw",
      "size": "M6",
      "length": 20.0
    },
    "164": {
      "family": "socket_head_cap_screw",
      "size": "M3",
      "length": 12.0
    },
    "171": {
      "family": "socket_head_cap_screw",
      "size": "M3",
      "length": 12.0
    },
    "178": {
      "family": "socket_head_cap_screw",
      "size": "M5",
      "length": 12.0
    },
    "185": {
      "family": "socket_head_cap_screw",
      "size": "M5",
      "length": 12.0
    },
    "192": {
      "family": "socket_head_cap_screw",
      "size": "M5",
      "length": 12.0
    },
    "199": {
      "family": "socket_head_cap_screw",
      "size": "M5",
      "length": 12.0
    },
    "206": {
      "family": "button_head_cap_screw",
      "size": "M6",
      "length": 10.0
    },
    "213": {
      "family": "button_head_cap_screw",
      "size": "M6",
      "length": 10.0
    },
    "220": {
      "family": "button_head_cap_screw",
      "size": "M6",
      "length": 10.0
    },
    "227": {
      "family": "countersunk_socket_screw",
      "size": "M5",
      "length": 10.0
    },
    "234": {
      "family": "countersunk_socket_screw",
      "size": "M5",
      "length": 10.0
    },
    "241": {
      "family": "countersunk_socket_screw",
      "size": "M5",
      "length": 10.0
    },
    "248": {
      "family": "countersunk_socket_screw",
      "size": "M5",
      "length": 10.0
    },
    "255": {
      "family": "countersunk_socket_screw",
      "size": "M5",
      "length": 10.0
    },
    "262": {
      "family": "countersunk_socket_screw",
      "size": "M5",
      "length": 10.0
    },
    "269": {
      "family": "hex_bolt",
      "size": "M8",
      "length": 20.0
    },
    "276": {
      "family": "hex_bolt",
      "size": "M8",
      "length": 20.0
    },
    "283": {
      "family": "hex_bolt",
      "size": "M6",
      "length": 16.0
    },
    "290": {
      "family": "hex_bolt",
      "size": "M6",
      "length": 16.0
    }
  },
  "materials": {
    "Body1": "Steel",
    "Body10": "Steel",
    "Body11": "Steel",
    "Body12": "Steel",
    "Body13": "Steel",
    "Body14": "Steel",
    "Body15": "Steel",
    "Body16": "Steel",
    "Body17": "Steel",
    "Body18": "Steel",
    "Body19": "Steel",
    "Body2": "Steel",
    "Body20": "Steel",
    "Body21": "Steel",
    "Body22": "Steel",
    "Body23": "Steel",
    "Body24": "Steel",
    "Body3": "Steel",
    "Body4": "Steel",
    "Body5": "Steel",
    "Body6": "Steel",
    "Body7": "Steel",
    "Body8": "Steel",
    "Body9": "Steel"
  },
  "appearances": {
    "bodies": {
      "FanShroud_1": {
        "name": "Custom",
        "color": [51, 65, 85],
        "opacity": 1.0
      },
      "FanShroud_2": {
        "name": "Custom",
        "color": [51, 65, 85],
        "opacity": 1.0
      },
      "FrameRail": {
        "name": "Custom",
        "color": [71, 85, 105],
        "opacity": 1.0
      },
      "HeimBall_1": {
        "name": "Custom",
        "color": [251, 191, 36],
        "opacity": 1.0
      },
      "HeimBall_2": {
        "name": "Custom",
        "color": [251, 191, 36],
        "opacity": 1.0
      },
      "HingeFixed": {
        "name": "Custom",
        "color": [16, 185, 129],
        "opacity": 1.0
      },
      "HingeMoving": {
        "name": "Custom",
        "color": [52, 211, 153],
        "opacity": 1.0
      },
      "Lens_1": {
        "name": "Custom",
        "color": [254, 240, 138],
        "opacity": 1.0
      },
      "Lens_2": {
        "name": "Custom",
        "color": [254, 240, 138],
        "opacity": 1.0
      },
      "Lens_3": {
        "name": "Custom",
        "color": [254, 240, 138],
        "opacity": 1.0
      },
      "PodBody": {
        "name": "Custom",
        "color": [30, 41, 59],
        "opacity": 1.0
      },
      "PreloadSpring": {
        "name": "Custom",
        "color": [220, 38, 38],
        "opacity": 1.0
      },
      "PushrodStud": {
        "name": "Custom",
        "color": [226, 232, 240],
        "opacity": 1.0
      },
      "RubberStop_0deg": {
        "name": "Custom",
        "color": [17, 24, 39],
        "opacity": 1.0
      },
      "RubberStop_120deg": {
        "name": "Custom",
        "color": [17, 24, 39],
        "opacity": 1.0
      },
      "ServoBody": {
        "name": "Custom",
        "color": [2, 132, 199],
        "opacity": 1.0
      },
      "ServoHorn": {
        "name": "Custom",
        "color": [239, 68, 68],
        "opacity": 1.0
      },
      "ServoSpline": {
        "name": "Custom",
        "color": [245, 158, 11],
        "opacity": 1.0
      },
      "UCradle": {
        "name": "Custom",
        "color": [203, 213, 225],
        "opacity": 1.0
      },
      "WireGland": {
        "name": "Custom",
        "color": [15, 23, 42],
        "opacity": 1.0
      }
    }
  }
}
