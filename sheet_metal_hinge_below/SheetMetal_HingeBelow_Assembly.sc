{
  "format": "solidcraft/73",
  "name": "Untitled",
  "units": "mm",
  "params": [],
  "features": [
    {
      "id": 3,
      "name": "FrameBaseSketch",
      "suppressed": false,
      "component": 1,
      "type": "sketch",
      "plane": {
        "type": "custom",
        "plane": {
          "origin": [0.0, 0.0, -44.0],
          "x_dir": [1.0, 0.0, 0.0],
          "y_dir": [0.0, 1.0, 0.0]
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
            "pos": [-28.0, -40.0],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [49.0, -40.0],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [49.0, 40.0],
            "fixed": false
          },
          {
            "id": "l3.end",
            "pos": [49.0, 60.0],
            "fixed": false
          },
          {
            "id": "l4.end",
            "pos": [74.0, 60.0],
            "fixed": false
          },
          {
            "id": "l5.end",
            "pos": [74.0, 74.0],
            "fixed": false
          },
          {
            "id": "l6.end",
            "pos": [-28.0, 74.0],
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
            "b": 5,
            "construction": false
          },
          {
            "id": "l5",
            "type": "line",
            "a": 5,
            "b": 6,
            "construction": false
          },
          {
            "id": "l6",
            "type": "line",
            "a": 6,
            "b": 7,
            "construction": false
          },
          {
            "id": "l7",
            "type": "line",
            "a": 7,
            "b": 1,
            "construction": false
          }
        ],
        "constraints": [],
        "counters": {
          "l": 7
        }
      }
    },
    {
      "id": 4,
      "name": "BaseFlange1",
      "suppressed": false,
      "body_names": [
        "FrameSheet"
      ],
      "component": 1,
      "type": "sheet_base",
      "sketch": 3,
      "profiles": {
        "type": "all"
      },
      "rule": "Steel_2.5mm"
    },
    {
      "id": 5,
      "name": "EdgeFlange1",
      "suppressed": false,
      "param_names": [
        "d1",
        "d2"
      ],
      "component": 1,
      "edge_names": [
        "F4:side:l2|F4:top"
      ],
      "type": "sheet_flange",
      "edges": [
        [49.0, 0.0, -41.5]
      ],
      "height": "41.5",
      "angle": "90",
      "position": "inside",
      "body": "FrameSheet"
    },
    {
      "id": 6,
      "name": "EdgeFlange2",
      "suppressed": false,
      "param_names": [
        "d3",
        "d4"
      ],
      "component": 1,
      "edge_names": [
        "F4:side:l6|F4:top"
      ],
      "type": "sheet_flange",
      "edges": [
        [20.0, 74.0, -41.5]
      ],
      "height": "63.5",
      "angle": "90",
      "position": "inside",
      "body": "FrameSheet"
    },
    {
      "id": 7,
      "name": "Box1",
      "suppressed": false,
      "param_names": [
        "d5",
        "d6",
        "d7"
      ],
      "component": 1,
      "participants": [
        "FrameSheet"
      ],
      "type": "box",
      "corner": [0.0, 72.75, -10.0],
      "length": "20.4",
      "width": "10",
      "height": "40.4",
      "operation": "cut",
      "centred": true
    },
    {
      "id": 8,
      "name": "Hole1",
      "suppressed": false,
      "param_names": [
        "d8",
        "d9"
      ],
      "component": 1,
      "face_names": [
        "F6:bottom:F4:side:l6"
      ],
      "participants": [
        "FrameSheet"
      ],
      "type": "hole",
      "position": [-5.0, 74.0, -34.75],
      "direction": [0.0, -1.0, 0.0],
      "diameter": "4.4",
      "depth": "2.5",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 9,
      "name": "Hole2",
      "suppressed": false,
      "param_names": [
        "d10",
        "d11"
      ],
      "component": 1,
      "face_names": [
        "F6:bottom:F4:side:l6"
      ],
      "participants": [
        "FrameSheet"
      ],
      "type": "hole",
      "position": [-5.0, 74.0, 14.75],
      "direction": [0.0, -1.0, 0.0],
      "diameter": "4.4",
      "depth": "2.5",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 10,
      "name": "Hole3",
      "suppressed": false,
      "param_names": [
        "d12",
        "d13"
      ],
      "component": 1,
      "face_names": [
        "F6:bottom:F4:side:l6"
      ],
      "participants": [
        "FrameSheet"
      ],
      "type": "hole",
      "position": [5.0, 74.0, -34.75],
      "direction": [0.0, -1.0, 0.0],
      "diameter": "4.4",
      "depth": "2.5",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 11,
      "name": "Hole4",
      "suppressed": false,
      "param_names": [
        "d14",
        "d15"
      ],
      "component": 1,
      "face_names": [
        "F6:bottom:F4:side:l6"
      ],
      "participants": [
        "FrameSheet"
      ],
      "type": "hole",
      "position": [5.0, 74.0, 14.75],
      "direction": [0.0, -1.0, 0.0],
      "diameter": "4.4",
      "depth": "2.5",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 12,
      "name": "Hole5",
      "suppressed": false,
      "param_names": [
        "d16",
        "d17"
      ],
      "component": 1,
      "face_names": [
        "F5:bottom:F4:side:l3"
      ],
      "participants": [
        "FrameSheet"
      ],
      "type": "hole",
      "position": [49.0, -25.0, -13.0],
      "direction": [-1.0, 0.0, 0.0],
      "diameter": "5.3",
      "depth": "2.5",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 13,
      "name": "Hole6",
      "suppressed": false,
      "param_names": [
        "d18",
        "d19"
      ],
      "component": 1,
      "face_names": [
        "F5:bottom:F4:side:l3"
      ],
      "participants": [
        "FrameSheet"
      ],
      "type": "hole",
      "position": [49.0, 0.0, -13.0],
      "direction": [-1.0, 0.0, 0.0],
      "diameter": "5.3",
      "depth": "2.5",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 14,
      "name": "Hole7",
      "suppressed": false,
      "param_names": [
        "d20",
        "d21"
      ],
      "component": 1,
      "face_names": [
        "F5:bottom:F4:side:l3"
      ],
      "participants": [
        "FrameSheet"
      ],
      "type": "hole",
      "position": [49.0, 25.0, -13.0],
      "direction": [-1.0, 0.0, 0.0],
      "diameter": "5.3",
      "depth": "2.5",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 15,
      "name": "Hole8",
      "suppressed": false,
      "param_names": [
        "d22",
        "d23"
      ],
      "component": 1,
      "face_names": [
        "F4:top"
      ],
      "participants": [
        "FrameSheet"
      ],
      "type": "hole",
      "position": [-20.0, -24.0, -41.5],
      "direction": [0.0, 0.0, -1.0],
      "diameter": "8.5",
      "depth": "2.5",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 16,
      "name": "Hole9",
      "suppressed": false,
      "param_names": [
        "d24",
        "d25"
      ],
      "component": 1,
      "face_names": [
        "F4:top"
      ],
      "participants": [
        "FrameSheet"
      ],
      "type": "hole",
      "position": [-20.0, 24.0, -41.5],
      "direction": [0.0, 0.0, -1.0],
      "diameter": "8.5",
      "depth": "2.5",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 17,
      "name": "Box2",
      "suppressed": false,
      "body_names": [
        "Stop_Hidden_0deg"
      ],
      "param_names": [
        "d26",
        "d27",
        "d28"
      ],
      "component": 1,
      "type": "box",
      "corner": [70.0, 69.5, 4.0],
      "length": "6",
      "width": "4",
      "height": "6",
      "operation": "new_body",
      "centred": true
    },
    {
      "id": 18,
      "name": "Box3",
      "suppressed": false,
      "body_names": [
        "Stop_MaxUp_120deg"
      ],
      "param_names": [
        "d29",
        "d30",
        "d31"
      ],
      "component": 1,
      "type": "box",
      "corner": [31.0, 69.5, 4.0],
      "length": "6",
      "width": "4",
      "height": "6",
      "operation": "new_body",
      "centred": true
    },
    {
      "id": 21,
      "name": "CradleBaseSketch",
      "suppressed": false,
      "component": 19,
      "type": "sketch",
      "plane": {
        "type": "custom",
        "plane": {
          "origin": [0.0, 0.0, 3.0],
          "x_dir": [1.0, 0.0, 0.0],
          "y_dir": [0.0, 1.0, 0.0]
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
            "pos": [28.0, -67.0],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [74.0, -67.0],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [74.0, 67.0],
            "fixed": false
          },
          {
            "id": "l3.end",
            "pos": [28.0, 67.0],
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
      "id": 22,
      "name": "BaseFlange2",
      "suppressed": false,
      "body_names": [
        "CradleSheet"
      ],
      "component": 19,
      "type": "sheet_base",
      "sketch": 21,
      "profiles": {
        "type": "all"
      },
      "rule": "Steel_2.5mm"
    },
    {
      "id": 23,
      "name": "EdgeFlange3",
      "suppressed": false,
      "param_names": [
        "d32",
        "d33"
      ],
      "component": 19,
      "edge_names": [
        "F22:side:l1|F22:top",
        "F22:side:l3|F22:top"
      ],
      "type": "sheet_flange",
      "edges": [
        [51.0, -67.0, 5.5],
        [51.0, 67.0, 5.5]
      ],
      "height": "32",
      "angle": "90",
      "position": "inside",
      "body": "CradleSheet"
    },
    {
      "id": 24,
      "name": "Hole10",
      "suppressed": false,
      "param_names": [
        "d34",
        "d35"
      ],
      "component": 19,
      "face_names": [
        "F23:bottom:F22:side:l3"
      ],
      "participants": [
        "CradleSheet"
      ],
      "type": "hole",
      "position": [42.0, 67.0, 17.32],
      "direction": [0.0, -1.0, 0.0],
      "diameter": "3.2",
      "depth": "2.5",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 25,
      "name": "Hole11",
      "suppressed": false,
      "param_names": [
        "d36",
        "d37"
      ],
      "component": 19,
      "face_names": [
        "F23:bottom:F22:side:l1"
      ],
      "participants": [
        "CradleSheet"
      ],
      "type": "hole",
      "position": [38.0, -67.0, 25.0],
      "direction": [0.0, 1.0, 0.0],
      "diameter": "5.3",
      "depth": "2.5",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 26,
      "name": "Hole12",
      "suppressed": false,
      "param_names": [
        "d38",
        "d39"
      ],
      "component": 19,
      "face_names": [
        "F23:bottom:F22:side:l3"
      ],
      "participants": [
        "CradleSheet"
      ],
      "type": "hole",
      "position": [38.0, 67.0, 25.0],
      "direction": [0.0, -1.0, 0.0],
      "diameter": "5.3",
      "depth": "2.5",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 27,
      "name": "Hole13",
      "suppressed": false,
      "param_names": [
        "d40",
        "d41"
      ],
      "component": 19,
      "face_names": [
        "F23:bottom:F22:side:l1"
      ],
      "participants": [
        "CradleSheet"
      ],
      "type": "hole",
      "position": [56.0, -67.0, 25.0],
      "direction": [0.0, 1.0, 0.0],
      "diameter": "5.3",
      "depth": "2.5",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 28,
      "name": "Hole14",
      "suppressed": false,
      "param_names": [
        "d42",
        "d43"
      ],
      "component": 19,
      "face_names": [
        "F23:bottom:F22:side:l3"
      ],
      "participants": [
        "CradleSheet"
      ],
      "type": "hole",
      "position": [56.0, 67.0, 25.0],
      "direction": [0.0, -1.0, 0.0],
      "diameter": "5.3",
      "depth": "2.5",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 29,
      "name": "Hole15",
      "suppressed": false,
      "param_names": [
        "d44",
        "d45"
      ],
      "component": 19,
      "face_names": [
        "F22:top"
      ],
      "participants": [
        "CradleSheet"
      ],
      "type": "hole",
      "position": [52.0, -20.0, 5.5],
      "direction": [0.0, 0.0, -1.0],
      "diameter": "6.6",
      "depth": "2.5",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 30,
      "name": "Hole16",
      "suppressed": false,
      "param_names": [
        "d46",
        "d47"
      ],
      "component": 19,
      "face_names": [
        "F22:top"
      ],
      "participants": [
        "CradleSheet"
      ],
      "type": "hole",
      "position": [52.0, 0.0, 5.5],
      "direction": [0.0, 0.0, -1.0],
      "diameter": "6.6",
      "depth": "2.5",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 31,
      "name": "Hole17",
      "suppressed": false,
      "param_names": [
        "d48",
        "d49"
      ],
      "component": 19,
      "face_names": [
        "F22:top"
      ],
      "participants": [
        "CradleSheet"
      ],
      "type": "hole",
      "position": [52.0, 20.0, 5.5],
      "direction": [0.0, 0.0, -1.0],
      "diameter": "6.6",
      "depth": "2.5",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 32,
      "name": "Hole18",
      "suppressed": false,
      "param_names": [
        "d50",
        "d51"
      ],
      "component": 19,
      "face_names": [
        "F22:top"
      ],
      "participants": [
        "CradleSheet"
      ],
      "type": "hole",
      "position": [66.0, -25.0, 5.5],
      "direction": [0.0, 0.0, -1.0],
      "diameter": "5.3",
      "depth": "2.5",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 33,
      "name": "Hole19",
      "suppressed": false,
      "param_names": [
        "d52",
        "d53"
      ],
      "component": 19,
      "face_names": [
        "F22:top"
      ],
      "participants": [
        "CradleSheet"
      ],
      "type": "hole",
      "position": [66.0, 0.0, 5.5],
      "direction": [0.0, 0.0, -1.0],
      "diameter": "5.3",
      "depth": "2.5",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 34,
      "name": "Hole20",
      "suppressed": false,
      "param_names": [
        "d54",
        "d55"
      ],
      "component": 19,
      "face_names": [
        "F22:top"
      ],
      "participants": [
        "CradleSheet"
      ],
      "type": "hole",
      "position": [66.0, 25.0, 5.5],
      "direction": [0.0, 0.0, -1.0],
      "diameter": "5.3",
      "depth": "2.5",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 35,
      "name": "Cylinder1",
      "suppressed": false,
      "body_names": [
        "LeverSpacer"
      ],
      "param_names": [
        "d56",
        "d57"
      ],
      "component": 19,
      "type": "cylinder",
      "base": [42.0, 67.0, 17.32],
      "axis": [0.0, 1.0, 0.0],
      "radius": "4",
      "height": "1.2",
      "operation": "new_body"
    },
    {
      "id": 36,
      "name": "Hole21",
      "suppressed": false,
      "param_names": [
        "d58",
        "d59"
      ],
      "component": 19,
      "face_names": [
        "F35:top"
      ],
      "participants": [
        "LeverSpacer"
      ],
      "type": "hole",
      "position": [42.0, 68.2, 17.32],
      "direction": [0.0, -1.0, 0.0],
      "diameter": "3.2",
      "depth": "1.2",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 39,
      "name": "Box4",
      "suppressed": false,
      "body_names": [
        "PodBody"
      ],
      "param_names": [
        "d60",
        "d61",
        "d62"
      ],
      "component": 37,
      "type": "box",
      "corner": [52.0, 0.0, 25.0],
      "length": "81",
      "width": "127",
      "height": "39",
      "operation": "new_body",
      "centred": true
    },
    {
      "id": 40,
      "name": "Fillet1",
      "suppressed": false,
      "param_names": [
        "d63"
      ],
      "component": 37,
      "edge_refs": [
        {
          "dir": [1.0, 0.0, 0.0],
          "min": [11.5, -63.5, 5.5],
          "max": [92.5, 63.5, 44.5]
        },
        {
          "dir": [-1.0, 0.0, 0.0],
          "min": [11.5, -63.5, 5.5],
          "max": [92.5, 63.5, 44.5]
        },
        {
          "dir": [1.0, 0.0, 0.0],
          "min": [11.5, -63.5, 5.5],
          "max": [92.5, 63.5, 44.5]
        },
        {
          "dir": [-1.0, 0.0, 0.0],
          "min": [11.5, -63.5, 5.5],
          "max": [92.5, 63.5, 44.5]
        }
      ],
      "edge_names": [
        "F39:+z|F39:-y",
        "F39:+y|F39:+z",
        "F39:-y|F39:-z",
        "F39:+y|F39:-z"
      ],
      "type": "fillet",
      "edges": [
        [52.0, -63.5, 44.5],
        [52.0, 63.5, 44.5],
        [52.0, -63.5, 5.5],
        [52.0, 63.5, 5.5]
      ],
      "radius": "3",
      "body": "PodBody",
      "fit": "reduce",
      "turn": "auto"
    },
    {
      "id": 41,
      "name": "Box5",
      "suppressed": false,
      "param_names": [
        "d64",
        "d65",
        "d66"
      ],
      "component": 37,
      "participants": [
        "PodBody"
      ],
      "type": "box",
      "corner": [9.5, -52.0, 25.0],
      "length": "4.5",
      "width": "3.5",
      "height": "33",
      "operation": "join",
      "centred": true
    },
    {
      "id": 42,
      "name": "Box6",
      "suppressed": false,
      "param_names": [
        "d67",
        "d68",
        "d69"
      ],
      "component": 37,
      "participants": [
        "PodBody"
      ],
      "type": "box",
      "corner": [9.5, -39.0, 25.0],
      "length": "4.5",
      "width": "3.5",
      "height": "33",
      "operation": "join",
      "centred": true
    },
    {
      "id": 43,
      "name": "Box7",
      "suppressed": false,
      "param_names": [
        "d70",
        "d71",
        "d72"
      ],
      "component": 37,
      "participants": [
        "PodBody"
      ],
      "type": "box",
      "corner": [9.5, -26.0, 25.0],
      "length": "4.5",
      "width": "3.5",
      "height": "33",
      "operation": "join",
      "centred": true
    },
    {
      "id": 44,
      "name": "Box8",
      "suppressed": false,
      "param_names": [
        "d73",
        "d74",
        "d75"
      ],
      "component": 37,
      "participants": [
        "PodBody"
      ],
      "type": "box",
      "corner": [9.5, -13.0, 25.0],
      "length": "4.5",
      "width": "3.5",
      "height": "33",
      "operation": "join",
      "centred": true
    },
    {
      "id": 45,
      "name": "Box9",
      "suppressed": false,
      "param_names": [
        "d76",
        "d77",
        "d78"
      ],
      "component": 37,
      "participants": [
        "PodBody"
      ],
      "type": "box",
      "corner": [9.5, 0.0, 25.0],
      "length": "4.5",
      "width": "3.5",
      "height": "33",
      "operation": "join",
      "centred": true
    },
    {
      "id": 46,
      "name": "Box10",
      "suppressed": false,
      "param_names": [
        "d79",
        "d80",
        "d81"
      ],
      "component": 37,
      "participants": [
        "PodBody"
      ],
      "type": "box",
      "corner": [9.5, 13.0, 25.0],
      "length": "4.5",
      "width": "3.5",
      "height": "33",
      "operation": "join",
      "centred": true
    },
    {
      "id": 47,
      "name": "Box11",
      "suppressed": false,
      "param_names": [
        "d82",
        "d83",
        "d84"
      ],
      "component": 37,
      "participants": [
        "PodBody"
      ],
      "type": "box",
      "corner": [9.5, 26.0, 25.0],
      "length": "4.5",
      "width": "3.5",
      "height": "33",
      "operation": "join",
      "centred": true
    },
    {
      "id": 48,
      "name": "Box12",
      "suppressed": false,
      "param_names": [
        "d85",
        "d86",
        "d87"
      ],
      "component": 37,
      "participants": [
        "PodBody"
      ],
      "type": "box",
      "corner": [9.5, 39.0, 25.0],
      "length": "4.5",
      "width": "3.5",
      "height": "33",
      "operation": "join",
      "centred": true
    },
    {
      "id": 49,
      "name": "Box13",
      "suppressed": false,
      "param_names": [
        "d88",
        "d89",
        "d90"
      ],
      "component": 37,
      "participants": [
        "PodBody"
      ],
      "type": "box",
      "corner": [9.5, 52.0, 25.0],
      "length": "4.5",
      "width": "3.5",
      "height": "33",
      "operation": "join",
      "centred": true
    },
    {
      "id": 50,
      "name": "Cylinder2",
      "suppressed": false,
      "body_names": [
        "FanShroud_1"
      ],
      "param_names": [
        "d91",
        "d92"
      ],
      "component": 37,
      "type": "cylinder",
      "base": [8.5, -32.0, 25.0],
      "axis": [1.0, 0.0, 0.0],
      "radius": "13",
      "height": "3",
      "operation": "new_body"
    },
    {
      "id": 51,
      "name": "Cylinder3",
      "suppressed": false,
      "body_names": [
        "FanShroud_2"
      ],
      "param_names": [
        "d93",
        "d94"
      ],
      "component": 37,
      "type": "cylinder",
      "base": [8.5, 32.0, 25.0],
      "axis": [1.0, 0.0, 0.0],
      "radius": "13",
      "height": "3",
      "operation": "new_body"
    },
    {
      "id": 52,
      "name": "Cylinder4",
      "suppressed": false,
      "body_names": [
        "Lens_1"
      ],
      "param_names": [
        "d95",
        "d96"
      ],
      "component": 37,
      "type": "cylinder",
      "base": [92.5, -36.0, 25.0],
      "axis": [1.0, 0.0, 0.0],
      "radius": "14",
      "height": "5",
      "operation": "new_body"
    },
    {
      "id": 53,
      "name": "Cylinder5",
      "suppressed": false,
      "body_names": [
        "Lens_2"
      ],
      "param_names": [
        "d97",
        "d98"
      ],
      "component": 37,
      "type": "cylinder",
      "base": [92.5, 0.0, 25.0],
      "axis": [1.0, 0.0, 0.0],
      "radius": "14",
      "height": "5",
      "operation": "new_body"
    },
    {
      "id": 54,
      "name": "Cylinder6",
      "suppressed": false,
      "body_names": [
        "Lens_3"
      ],
      "param_names": [
        "d99",
        "d100"
      ],
      "component": 37,
      "type": "cylinder",
      "base": [92.5, 36.0, 25.0],
      "axis": [1.0, 0.0, 0.0],
      "radius": "14",
      "height": "5",
      "operation": "new_body"
    },
    {
      "id": 55,
      "name": "Hole22",
      "suppressed": false,
      "param_names": [
        "d101",
        "d102"
      ],
      "component": 37,
      "face_names": [
        "F39:-z"
      ],
      "participants": [
        "PodBody"
      ],
      "type": "hole",
      "position": [52.0, -20.0, 5.5],
      "direction": [0.0, 0.0, 1.0],
      "diameter": "5 mm",
      "depth": "10",
      "hole": {
        "type": "simple"
      },
      "thread": "M6"
    },
    {
      "id": 56,
      "name": "Hole23",
      "suppressed": false,
      "param_names": [
        "d103",
        "d104"
      ],
      "component": 37,
      "face_names": [
        "F39:-z"
      ],
      "participants": [
        "PodBody"
      ],
      "type": "hole",
      "position": [52.0, 0.0, 5.5],
      "direction": [0.0, 0.0, 1.0],
      "diameter": "5 mm",
      "depth": "10",
      "hole": {
        "type": "simple"
      },
      "thread": "M6"
    },
    {
      "id": 57,
      "name": "Hole24",
      "suppressed": false,
      "param_names": [
        "d105",
        "d106"
      ],
      "component": 37,
      "face_names": [
        "F39:-z"
      ],
      "participants": [
        "PodBody"
      ],
      "type": "hole",
      "position": [52.0, 20.0, 5.5],
      "direction": [0.0, 0.0, 1.0],
      "diameter": "5 mm",
      "depth": "10",
      "hole": {
        "type": "simple"
      },
      "thread": "M6"
    },
    {
      "id": 58,
      "name": "Hole25",
      "suppressed": false,
      "param_names": [
        "d107",
        "d108"
      ],
      "component": 37,
      "face_names": [
        "F39:-y"
      ],
      "participants": [
        "PodBody"
      ],
      "type": "hole",
      "position": [38.0, -63.5, 25.0],
      "direction": [0.0, 1.0, 0.0],
      "diameter": "4.2 mm",
      "depth": "10",
      "hole": {
        "type": "simple"
      },
      "thread": "M5"
    },
    {
      "id": 59,
      "name": "Hole26",
      "suppressed": false,
      "param_names": [
        "d109",
        "d110"
      ],
      "component": 37,
      "face_names": [
        "F39:+y"
      ],
      "participants": [
        "PodBody"
      ],
      "type": "hole",
      "position": [38.0, 63.5, 25.0],
      "direction": [0.0, -1.0, 0.0],
      "diameter": "4.2 mm",
      "depth": "10",
      "hole": {
        "type": "simple"
      },
      "thread": "M5"
    },
    {
      "id": 60,
      "name": "Hole27",
      "suppressed": false,
      "param_names": [
        "d111",
        "d112"
      ],
      "component": 37,
      "face_names": [
        "F39:-y"
      ],
      "participants": [
        "PodBody"
      ],
      "type": "hole",
      "position": [56.0, -63.5, 25.0],
      "direction": [0.0, 1.0, 0.0],
      "diameter": "4.2 mm",
      "depth": "10",
      "hole": {
        "type": "simple"
      },
      "thread": "M5"
    },
    {
      "id": 61,
      "name": "Hole28",
      "suppressed": false,
      "param_names": [
        "d113",
        "d114"
      ],
      "component": 37,
      "face_names": [
        "F39:+y"
      ],
      "participants": [
        "PodBody"
      ],
      "type": "hole",
      "position": [56.0, 63.5, 25.0],
      "direction": [0.0, -1.0, 0.0],
      "diameter": "4.2 mm",
      "depth": "10",
      "hole": {
        "type": "simple"
      },
      "thread": "M5"
    },
    {
      "id": 64,
      "name": "Box14",
      "suppressed": false,
      "body_names": [
        "HingeBotFixed"
      ],
      "param_names": [
        "d115",
        "d116",
        "d117"
      ],
      "component": 62,
      "type": "box",
      "corner": [50.5, 0.0, -12.5],
      "length": "3",
      "width": "75",
      "height": "25",
      "operation": "new_body",
      "centred": true
    },
    {
      "id": 65,
      "name": "Cylinder7",
      "suppressed": false,
      "param_names": [
        "d118",
        "d119"
      ],
      "component": 62,
      "participants": [
        "HingeBotFixed"
      ],
      "type": "cylinder",
      "base": [52.0, -37.5, 0.0],
      "axis": [0.0, 1.0, 0.0],
      "radius": "5",
      "height": "14",
      "operation": "join"
    },
    {
      "id": 66,
      "name": "Cylinder8",
      "suppressed": false,
      "param_names": [
        "d120",
        "d121"
      ],
      "component": 62,
      "participants": [
        "HingeBotFixed"
      ],
      "type": "cylinder",
      "base": [52.0, -10.0, 0.0],
      "axis": [0.0, 1.0, 0.0],
      "radius": "5",
      "height": "20",
      "operation": "join"
    },
    {
      "id": 67,
      "name": "Cylinder9",
      "suppressed": false,
      "param_names": [
        "d122",
        "d123"
      ],
      "component": 62,
      "participants": [
        "HingeBotFixed"
      ],
      "type": "cylinder",
      "base": [52.0, 23.5, 0.0],
      "axis": [0.0, 1.0, 0.0],
      "radius": "5",
      "height": "14",
      "operation": "join"
    },
    {
      "id": 68,
      "name": "Hole29",
      "suppressed": false,
      "param_names": [
        "d124",
        "d125"
      ],
      "component": 62,
      "face_names": [
        "F64:+x"
      ],
      "participants": [
        "HingeBotFixed"
      ],
      "type": "hole",
      "position": [52.0, -25.0, -13.0],
      "direction": [-1.0, 0.0, 0.0],
      "diameter": "5.3",
      "depth": "3",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 69,
      "name": "Hole30",
      "suppressed": false,
      "param_names": [
        "d126",
        "d127"
      ],
      "component": 62,
      "face_names": [
        "F64:+x"
      ],
      "participants": [
        "HingeBotFixed"
      ],
      "type": "hole",
      "position": [52.0, 0.0, -13.0],
      "direction": [-1.0, 0.0, 0.0],
      "diameter": "5.3",
      "depth": "3",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 70,
      "name": "Hole31",
      "suppressed": false,
      "param_names": [
        "d128",
        "d129"
      ],
      "component": 62,
      "face_names": [
        "F64:+x"
      ],
      "participants": [
        "HingeBotFixed"
      ],
      "type": "hole",
      "position": [52.0, 25.0, -13.0],
      "direction": [-1.0, 0.0, 0.0],
      "diameter": "5.3",
      "depth": "3",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 73,
      "name": "Box15",
      "suppressed": false,
      "body_names": [
        "HingeBotMoving"
      ],
      "param_names": [
        "d130",
        "d131",
        "d132"
      ],
      "component": 71,
      "type": "box",
      "corner": [63.0, 0.0, 1.5],
      "length": "22",
      "width": "75",
      "height": "3",
      "operation": "new_body",
      "centred": true
    },
    {
      "id": 74,
      "name": "Cylinder10",
      "suppressed": false,
      "param_names": [
        "d133",
        "d134"
      ],
      "component": 71,
      "participants": [
        "HingeBotMoving"
      ],
      "type": "cylinder",
      "base": [52.0, -23.5, 0.0],
      "axis": [0.0, 1.0, 0.0],
      "radius": "5",
      "height": "13.5",
      "operation": "join"
    },
    {
      "id": 75,
      "name": "Cylinder11",
      "suppressed": false,
      "param_names": [
        "d135",
        "d136"
      ],
      "component": 71,
      "participants": [
        "HingeBotMoving"
      ],
      "type": "cylinder",
      "base": [52.0, 10.0, 0.0],
      "axis": [0.0, 1.0, 0.0],
      "radius": "5",
      "height": "13.5",
      "operation": "join"
    },
    {
      "id": 76,
      "name": "Cylinder12",
      "suppressed": false,
      "param_names": [
        "d137",
        "d138"
      ],
      "component": 71,
      "participants": [
        "HingeBotMoving"
      ],
      "type": "cylinder",
      "base": [52.0, -38.5, 0.0],
      "axis": [0.0, 1.0, 0.0],
      "radius": "2.6",
      "height": "77",
      "operation": "join"
    },
    {
      "id": 77,
      "name": "Hole32",
      "suppressed": false,
      "param_names": [
        "d139",
        "d140"
      ],
      "component": 71,
      "face_names": [
        "F73:-z"
      ],
      "participants": [
        "HingeBotMoving"
      ],
      "type": "hole",
      "position": [66.0, -25.0, 0.0],
      "direction": [0.0, 0.0, 1.0],
      "diameter": "5.3",
      "depth": "3",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 78,
      "name": "Hole33",
      "suppressed": false,
      "param_names": [
        "d141",
        "d142"
      ],
      "component": 71,
      "face_names": [
        "F73:-z"
      ],
      "participants": [
        "HingeBotMoving"
      ],
      "type": "hole",
      "position": [66.0, 0.0, 0.0],
      "direction": [0.0, 0.0, 1.0],
      "diameter": "5.3",
      "depth": "3",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 79,
      "name": "Hole34",
      "suppressed": false,
      "param_names": [
        "d143",
        "d144"
      ],
      "component": 71,
      "face_names": [
        "F73:-z"
      ],
      "participants": [
        "HingeBotMoving"
      ],
      "type": "hole",
      "position": [66.0, 25.0, 0.0],
      "direction": [0.0, 0.0, 1.0],
      "diameter": "5.3",
      "depth": "3",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 82,
      "name": "Box16",
      "suppressed": false,
      "body_names": [
        "ServoBody"
      ],
      "param_names": [
        "d145",
        "d146",
        "d147"
      ],
      "component": 80,
      "type": "box",
      "corner": [0.0, 94.25, -10.0],
      "length": "20",
      "width": "40.5",
      "height": "40",
      "operation": "new_body",
      "centred": true
    },
    {
      "id": 83,
      "name": "Box17",
      "suppressed": false,
      "param_names": [
        "d148",
        "d149",
        "d150"
      ],
      "component": 80,
      "participants": [
        "ServoBody"
      ],
      "type": "box",
      "corner": [0.0, 76.0, -10.0],
      "length": "20",
      "width": "4",
      "height": "56",
      "operation": "join",
      "centred": true
    },
    {
      "id": 84,
      "name": "Hole35",
      "suppressed": false,
      "param_names": [
        "d151",
        "d152"
      ],
      "component": 80,
      "face_names": [
        "F83:+y#[F82:-z,F83:-z]"
      ],
      "participants": [
        "ServoBody"
      ],
      "type": "hole",
      "position": [-5.0, 78.0, -34.75],
      "direction": [0.0, -1.0, 0.0],
      "diameter": "4.4",
      "depth": "4",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 85,
      "name": "Hole36",
      "suppressed": false,
      "param_names": [
        "d153",
        "d154"
      ],
      "component": 80,
      "face_names": [
        "F83:+y#[F82:+z,F83:+z]"
      ],
      "participants": [
        "ServoBody"
      ],
      "type": "hole",
      "position": [-5.0, 78.0, 14.75],
      "direction": [0.0, -1.0, 0.0],
      "diameter": "4.4",
      "depth": "4",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 86,
      "name": "Hole37",
      "suppressed": false,
      "param_names": [
        "d155",
        "d156"
      ],
      "component": 80,
      "face_names": [
        "F83:+y#[F82:-z,F83:-z]"
      ],
      "participants": [
        "ServoBody"
      ],
      "type": "hole",
      "position": [5.0, 78.0, -34.75],
      "direction": [0.0, -1.0, 0.0],
      "diameter": "4.4",
      "depth": "4",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 87,
      "name": "Hole38",
      "suppressed": false,
      "param_names": [
        "d157",
        "d158"
      ],
      "component": 80,
      "face_names": [
        "F83:+y#[F82:+z,F83:+z]"
      ],
      "participants": [
        "ServoBody"
      ],
      "type": "hole",
      "position": [5.0, 78.0, 14.75],
      "direction": [0.0, -1.0, 0.0],
      "diameter": "4.4",
      "depth": "4",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 88,
      "name": "Cylinder13",
      "suppressed": false,
      "body_names": [
        "ServoSpline"
      ],
      "param_names": [
        "d159",
        "d160"
      ],
      "component": 80,
      "type": "cylinder",
      "base": [0.0, 68.5, 0.0],
      "axis": [0.0, 1.0, 0.0],
      "radius": "3",
      "height": "7",
      "operation": "new_body"
    },
    {
      "id": 91,
      "name": "Cylinder14",
      "suppressed": false,
      "body_names": [
        "ServoHorn"
      ],
      "param_names": [
        "d161",
        "d162"
      ],
      "component": 89,
      "type": "cylinder",
      "base": [0.0, 68.0, 0.0],
      "axis": [0.0, 1.0, 0.0],
      "radius": "5.5",
      "height": "4",
      "operation": "new_body"
    },
    {
      "id": 92,
      "name": "HornSketch",
      "suppressed": false,
      "component": 89,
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
      "id": 93,
      "name": "Extrude1",
      "suppressed": false,
      "param_names": [
        "d163"
      ],
      "component": 89,
      "type": "extrude",
      "sketch": 92,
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
      "id": 94,
      "name": "Cylinder15",
      "suppressed": false,
      "param_names": [
        "d164",
        "d165"
      ],
      "component": 89,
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
      "id": 95,
      "name": "Hole39",
      "suppressed": false,
      "param_names": [
        "d166",
        "d167"
      ],
      "component": 89,
      "face_names": [
        "F93:bottom"
      ],
      "participants": [
        "ServoHorn"
      ],
      "type": "hole",
      "position": [-7.9999999999999964, 71.5, 13.85640646055102],
      "direction": [0.0, -1.0, 0.0],
      "diameter": "3",
      "depth": "3",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 96,
      "name": "Hole40",
      "suppressed": false,
      "param_names": [
        "d168",
        "d169"
      ],
      "component": 89,
      "face_names": [
        "F93:bottom"
      ],
      "participants": [
        "ServoHorn"
      ],
      "type": "hole",
      "position": [-9.999999999999996, 71.5, 17.320508075688775],
      "direction": [0.0, -1.0, 0.0],
      "diameter": "3",
      "depth": "3",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 97,
      "name": "Hole41",
      "suppressed": false,
      "param_names": [
        "d170",
        "d171"
      ],
      "component": 89,
      "face_names": [
        "F93:bottom"
      ],
      "participants": [
        "ServoHorn"
      ],
      "type": "hole",
      "position": [-11.999999999999995, 71.5, 20.784609690826528],
      "direction": [0.0, -1.0, 0.0],
      "diameter": "3",
      "depth": "3",
      "hole": {
        "type": "simple"
      }
    },
    {
      "id": 100,
      "name": "Cylinder16",
      "suppressed": false,
      "body_names": [
        "PushrodStud"
      ],
      "param_names": [
        "d172",
        "d173"
      ],
      "component": 98,
      "type": "cylinder",
      "base": [-6.0, 70.0, 17.32],
      "axis": [1.0, 0.0, 0.0],
      "radius": "1.5",
      "height": "44",
      "operation": "new_body"
    },
    {
      "id": 101,
      "name": "Cylinder17",
      "suppressed": false,
      "param_names": [
        "d174",
        "d175"
      ],
      "component": 98,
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
      "id": 102,
      "name": "Cylinder18",
      "suppressed": false,
      "body_names": [
        "HeimBall_1"
      ],
      "param_names": [
        "d176",
        "d177"
      ],
      "component": 98,
      "type": "cylinder",
      "base": [-10.0, 67.7, 17.32],
      "axis": [0.0, 1.0, 0.0],
      "radius": "3",
      "height": "4.6",
      "operation": "new_body"
    },
    {
      "id": 103,
      "name": "Hole42",
      "suppressed": false,
      "param_names": [
        "d178",
        "d179"
      ],
      "component": 98,
      "face_names": [
        "F102:top"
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
      "id": 104,
      "name": "Cylinder19",
      "suppressed": false,
      "param_names": [
        "d180",
        "d181"
      ],
      "component": 98,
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
      "id": 105,
      "name": "Cylinder20",
      "suppressed": false,
      "body_names": [
        "HeimBall_2"
      ],
      "param_names": [
        "d182",
        "d183"
      ],
      "component": 98,
      "type": "cylinder",
      "base": [42.0, 67.7, 17.32],
      "axis": [0.0, 1.0, 0.0],
      "radius": "3",
      "height": "4.6",
      "operation": "new_body"
    },
    {
      "id": 106,
      "name": "Hole43",
      "suppressed": false,
      "param_names": [
        "d184",
        "d185"
      ],
      "component": 98,
      "face_names": [
        "F105:top"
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
      "id": 107,
      "name": "Hole44",
      "suppressed": false,
      "param_names": [
        "d186",
        "d187"
      ],
      "component": 98,
      "face_names": [
        "F101:top"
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
      "id": 108,
      "name": "Hole45",
      "suppressed": false,
      "param_names": [
        "d188",
        "d189"
      ],
      "component": 98,
      "face_names": [
        "F104:top"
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
      "id": 111,
      "name": "Sketch1",
      "suppressed": false,
      "component": 109,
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
      "id": 112,
      "name": "Revolve1",
      "suppressed": false,
      "body_names": [
        "Body1"
      ],
      "param_names": [
        "d190"
      ],
      "component": 109,
      "type": "revolve",
      "sketch": 111,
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
      "id": 113,
      "name": "Sketch2",
      "suppressed": false,
      "param_names": [
        "d191"
      ],
      "component": 109,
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
      "id": 114,
      "name": "Extrude2",
      "suppressed": false,
      "param_names": [
        "d192"
      ],
      "component": 109,
      "type": "extrude",
      "sketch": 113,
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
      "id": 115,
      "name": "Thread1",
      "suppressed": false,
      "component": 109,
      "face_names": [
        "F112:side:l2"
      ],
      "type": "thread",
      "face": [2.0, 0.0, -6.0],
      "designation": "M4x0.7",
      "continuous_flanks": true
    },
    {
      "id": 125,
      "name": "Sketch3",
      "suppressed": false,
      "component": 123,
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
      "id": 126,
      "name": "Revolve2",
      "suppressed": false,
      "body_names": [
        "Body2"
      ],
      "param_names": [
        "d193"
      ],
      "component": 123,
      "type": "revolve",
      "sketch": 125,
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
      "id": 127,
      "name": "Sketch4",
      "suppressed": false,
      "param_names": [
        "d194"
      ],
      "component": 123,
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
      "id": 128,
      "name": "Extrude3",
      "suppressed": false,
      "param_names": [
        "d195"
      ],
      "component": 123,
      "type": "extrude",
      "sketch": 127,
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
      "id": 129,
      "name": "Thread2",
      "suppressed": false,
      "component": 123,
      "face_names": [
        "F126:side:l2"
      ],
      "type": "thread",
      "face": [2.5, 0.0, -6.0],
      "designation": "M5x0.8",
      "continuous_flanks": true
    },
    {
      "id": 139,
      "name": "Sketch5",
      "suppressed": false,
      "param_names": [
        "d196"
      ],
      "component": 137,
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
      "id": 140,
      "name": "Extrude4",
      "suppressed": false,
      "body_names": [
        "Body3"
      ],
      "param_names": [
        "d197"
      ],
      "component": 137,
      "type": "extrude",
      "sketch": 139,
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
      "id": 141,
      "name": "Sketch6",
      "suppressed": false,
      "component": 137,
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
      "id": 142,
      "name": "Revolve3",
      "suppressed": false,
      "param_names": [
        "d198"
      ],
      "component": 137,
      "type": "revolve",
      "sketch": 141,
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
      "id": 143,
      "name": "Thread3",
      "suppressed": false,
      "component": 137,
      "face_names": [
        "F142:side:l2"
      ],
      "type": "thread",
      "face": [4.0, 0.0, -10.0],
      "designation": "M8x1.25",
      "continuous_flanks": true
    },
    {
      "id": 149,
      "name": "Sketch7",
      "suppressed": false,
      "component": 147,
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
      "id": 150,
      "name": "Revolve4",
      "suppressed": false,
      "body_names": [
        "Body4"
      ],
      "param_names": [
        "d199"
      ],
      "component": 147,
      "type": "revolve",
      "sketch": 149,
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
      "id": 151,
      "name": "Sketch8",
      "suppressed": false,
      "param_names": [
        "d200"
      ],
      "component": 147,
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
      "id": 152,
      "name": "Extrude5",
      "suppressed": false,
      "param_names": [
        "d201"
      ],
      "component": 147,
      "type": "extrude",
      "sketch": 151,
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
      "id": 153,
      "name": "Thread4",
      "suppressed": false,
      "component": 147,
      "face_names": [
        "F150:side:l2"
      ],
      "type": "thread",
      "face": [2.5, 0.0, -6.55],
      "designation": "M5x0.8",
      "continuous_flanks": true
    },
    {
      "id": 156,
      "name": "Sketch9",
      "suppressed": false,
      "component": 154,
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
            "pos": [2.0999999999999996, -2.75],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [0.0, -2.75],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [0.0, 10.0],
            "fixed": false
          },
          {
            "id": "l3.end",
            "pos": [2.5, 10.0],
            "fixed": false
          },
          {
            "id": "l4.end",
            "pos": [2.5, -0.0],
            "fixed": false
          },
          {
            "id": "l5.end",
            "pos": [4.75, -0.0],
            "fixed": false
          },
          {
            "id": "l6.end",
            "pos": [4.75, -0.4125],
            "fixed": false
          },
          {
            "id": "a1.center",
            "pos": [1.7148088070172425e-15, 2.3016377005347617],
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
      "id": 157,
      "name": "Revolve5",
      "suppressed": false,
      "body_names": [
        "Body5"
      ],
      "param_names": [
        "d202"
      ],
      "component": 154,
      "type": "revolve",
      "sketch": 156,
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
      "id": 158,
      "name": "Sketch10",
      "suppressed": false,
      "param_names": [
        "d203"
      ],
      "component": 154,
      "type": "sketch",
      "plane": {
        "type": "offset",
        "base": {
          "type": "origin",
          "name": "XY"
        },
        "distance": "2.75 mm"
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
      "id": 159,
      "name": "Extrude6",
      "suppressed": false,
      "param_names": [
        "d204"
      ],
      "component": 154,
      "type": "extrude",
      "sketch": 158,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "1.56 mm",
        "convention": "total_distance",
        "direction": "negative"
      },
      "operation": "cut"
    },
    {
      "id": 160,
      "name": "Thread5",
      "suppressed": false,
      "component": 154,
      "face_names": [
        "F157:side:l4"
      ],
      "type": "thread",
      "face": [2.5, 0.0, -5.0],
      "designation": "M5x0.8",
      "continuous_flanks": true
    },
    {
      "id": 163,
      "name": "Sketch11",
      "suppressed": false,
      "component": 161,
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
      "id": 164,
      "name": "Revolve6",
      "suppressed": false,
      "body_names": [
        "Body6"
      ],
      "param_names": [
        "d205"
      ],
      "component": 161,
      "type": "revolve",
      "sketch": 163,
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
      "id": 165,
      "name": "Sketch12",
      "suppressed": false,
      "param_names": [
        "d206"
      ],
      "component": 161,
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
      "id": 166,
      "name": "Extrude7",
      "suppressed": false,
      "param_names": [
        "d207"
      ],
      "component": 161,
      "type": "extrude",
      "sketch": 165,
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
      "id": 167,
      "name": "Thread6",
      "suppressed": false,
      "component": 161,
      "face_names": [
        "F164:side:l2"
      ],
      "type": "thread",
      "face": [2.5, 0.0, -6.55],
      "designation": "M5x0.8",
      "continuous_flanks": true
    },
    {
      "id": 170,
      "name": "Sketch13",
      "suppressed": false,
      "component": 168,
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
            "pos": [2.0999999999999996, -2.75],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [0.0, -2.75],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [0.0, 10.0],
            "fixed": false
          },
          {
            "id": "l3.end",
            "pos": [2.5, 10.0],
            "fixed": false
          },
          {
            "id": "l4.end",
            "pos": [2.5, -0.0],
            "fixed": false
          },
          {
            "id": "l5.end",
            "pos": [4.75, -0.0],
            "fixed": false
          },
          {
            "id": "l6.end",
            "pos": [4.75, -0.4125],
            "fixed": false
          },
          {
            "id": "a1.center",
            "pos": [1.7148088070172425e-15, 2.3016377005347617],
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
      "id": 171,
      "name": "Revolve7",
      "suppressed": false,
      "body_names": [
        "Body7"
      ],
      "param_names": [
        "d208"
      ],
      "component": 168,
      "type": "revolve",
      "sketch": 170,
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
      "id": 172,
      "name": "Sketch14",
      "suppressed": false,
      "param_names": [
        "d209"
      ],
      "component": 168,
      "type": "sketch",
      "plane": {
        "type": "offset",
        "base": {
          "type": "origin",
          "name": "XY"
        },
        "distance": "2.75 mm"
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
      "id": 173,
      "name": "Extrude8",
      "suppressed": false,
      "param_names": [
        "d210"
      ],
      "component": 168,
      "type": "extrude",
      "sketch": 172,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "1.56 mm",
        "convention": "total_distance",
        "direction": "negative"
      },
      "operation": "cut"
    },
    {
      "id": 174,
      "name": "Thread7",
      "suppressed": false,
      "component": 168,
      "face_names": [
        "F171:side:l4"
      ],
      "type": "thread",
      "face": [2.5, 0.0, -5.0],
      "designation": "M5x0.8",
      "continuous_flanks": true
    },
    {
      "id": 177,
      "name": "Sketch15",
      "suppressed": false,
      "component": 175,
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
      "id": 178,
      "name": "Revolve8",
      "suppressed": false,
      "body_names": [
        "Body8"
      ],
      "param_names": [
        "d211"
      ],
      "component": 175,
      "type": "revolve",
      "sketch": 177,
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
      "id": 179,
      "name": "Sketch16",
      "suppressed": false,
      "param_names": [
        "d212"
      ],
      "component": 175,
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
      "id": 180,
      "name": "Extrude9",
      "suppressed": false,
      "param_names": [
        "d213"
      ],
      "component": 175,
      "type": "extrude",
      "sketch": 179,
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
      "id": 181,
      "name": "Thread8",
      "suppressed": false,
      "component": 175,
      "face_names": [
        "F178:side:l2"
      ],
      "type": "thread",
      "face": [2.5, 0.0, -6.55],
      "designation": "M5x0.8",
      "continuous_flanks": true
    },
    {
      "id": 184,
      "name": "Sketch17",
      "suppressed": false,
      "component": 182,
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
            "pos": [2.0999999999999996, -2.75],
            "fixed": false
          },
          {
            "id": "l1.end",
            "pos": [0.0, -2.75],
            "fixed": false
          },
          {
            "id": "l2.end",
            "pos": [0.0, 10.0],
            "fixed": false
          },
          {
            "id": "l3.end",
            "pos": [2.5, 10.0],
            "fixed": false
          },
          {
            "id": "l4.end",
            "pos": [2.5, -0.0],
            "fixed": false
          },
          {
            "id": "l5.end",
            "pos": [4.75, -0.0],
            "fixed": false
          },
          {
            "id": "l6.end",
            "pos": [4.75, -0.4125],
            "fixed": false
          },
          {
            "id": "a1.center",
            "pos": [1.7148088070172425e-15, 2.3016377005347617],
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
      "id": 185,
      "name": "Revolve9",
      "suppressed": false,
      "body_names": [
        "Body9"
      ],
      "param_names": [
        "d214"
      ],
      "component": 182,
      "type": "revolve",
      "sketch": 184,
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
      "id": 186,
      "name": "Sketch18",
      "suppressed": false,
      "param_names": [
        "d215"
      ],
      "component": 182,
      "type": "sketch",
      "plane": {
        "type": "offset",
        "base": {
          "type": "origin",
          "name": "XY"
        },
        "distance": "2.75 mm"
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
      "id": 187,
      "name": "Extrude10",
      "suppressed": false,
      "param_names": [
        "d216"
      ],
      "component": 182,
      "type": "extrude",
      "sketch": 186,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "1.56 mm",
        "convention": "total_distance",
        "direction": "negative"
      },
      "operation": "cut"
    },
    {
      "id": 188,
      "name": "Thread9",
      "suppressed": false,
      "component": 182,
      "face_names": [
        "F185:side:l4"
      ],
      "type": "thread",
      "face": [2.5, 0.0, -5.0],
      "designation": "M5x0.8",
      "continuous_flanks": true
    },
    {
      "id": 191,
      "name": "Sketch19",
      "suppressed": false,
      "component": 189,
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
            "pos": [0.0, 12.0],
            "fixed": false
          },
          {
            "id": "l3.end",
            "pos": [3.0, 12.0],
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
      "id": 192,
      "name": "Revolve10",
      "suppressed": false,
      "body_names": [
        "Body10"
      ],
      "param_names": [
        "d217"
      ],
      "component": 189,
      "type": "revolve",
      "sketch": 191,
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
      "id": 193,
      "name": "Sketch20",
      "suppressed": false,
      "param_names": [
        "d218"
      ],
      "component": 189,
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
      "id": 194,
      "name": "Extrude11",
      "suppressed": false,
      "param_names": [
        "d219"
      ],
      "component": 189,
      "type": "extrude",
      "sketch": 193,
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
      "id": 195,
      "name": "Thread10",
      "suppressed": false,
      "component": 189,
      "face_names": [
        "F192:side:l4"
      ],
      "type": "thread",
      "face": [3.0, 0.0, -6.0],
      "designation": "M6x1",
      "continuous_flanks": true
    },
    {
      "id": 198,
      "name": "Sketch21",
      "suppressed": false,
      "component": 196,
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
            "pos": [0.0, 12.0],
            "fixed": false
          },
          {
            "id": "l3.end",
            "pos": [3.0, 12.0],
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
      "id": 199,
      "name": "Revolve11",
      "suppressed": false,
      "body_names": [
        "Body11"
      ],
      "param_names": [
        "d220"
      ],
      "component": 196,
      "type": "revolve",
      "sketch": 198,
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
      "id": 200,
      "name": "Sketch22",
      "suppressed": false,
      "param_names": [
        "d221"
      ],
      "component": 196,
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
      "id": 201,
      "name": "Extrude12",
      "suppressed": false,
      "param_names": [
        "d222"
      ],
      "component": 196,
      "type": "extrude",
      "sketch": 200,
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
      "id": 202,
      "name": "Thread11",
      "suppressed": false,
      "component": 196,
      "face_names": [
        "F199:side:l4"
      ],
      "type": "thread",
      "face": [3.0, 0.0, -6.0],
      "designation": "M6x1",
      "continuous_flanks": true
    },
    {
      "id": 205,
      "name": "Sketch23",
      "suppressed": false,
      "component": 203,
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
            "pos": [0.0, 12.0],
            "fixed": false
          },
          {
            "id": "l3.end",
            "pos": [3.0, 12.0],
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
      "id": 206,
      "name": "Revolve12",
      "suppressed": false,
      "body_names": [
        "Body12"
      ],
      "param_names": [
        "d223"
      ],
      "component": 203,
      "type": "revolve",
      "sketch": 205,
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
      "id": 207,
      "name": "Sketch24",
      "suppressed": false,
      "param_names": [
        "d224"
      ],
      "component": 203,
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
      "id": 208,
      "name": "Extrude13",
      "suppressed": false,
      "param_names": [
        "d225"
      ],
      "component": 203,
      "type": "extrude",
      "sketch": 207,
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
      "id": 209,
      "name": "Thread12",
      "suppressed": false,
      "component": 203,
      "face_names": [
        "F206:side:l4"
      ],
      "type": "thread",
      "face": [3.0, 0.0, -6.0],
      "designation": "M6x1",
      "continuous_flanks": true
    },
    {
      "id": 212,
      "name": "Sketch25",
      "suppressed": false,
      "component": 210,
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
      "id": 213,
      "name": "Revolve13",
      "suppressed": false,
      "body_names": [
        "Body13"
      ],
      "param_names": [
        "d226"
      ],
      "component": 210,
      "type": "revolve",
      "sketch": 212,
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
      "id": 214,
      "name": "Sketch26",
      "suppressed": false,
      "param_names": [
        "d227"
      ],
      "component": 210,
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
      "id": 215,
      "name": "Extrude14",
      "suppressed": false,
      "param_names": [
        "d228"
      ],
      "component": 210,
      "type": "extrude",
      "sketch": 214,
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
      "id": 216,
      "name": "Thread13",
      "suppressed": false,
      "component": 210,
      "face_names": [
        "F213:side:l2"
      ],
      "type": "thread",
      "face": [1.5, 0.0, -6.0],
      "designation": "M3x0.5",
      "continuous_flanks": true
    },
    {
      "id": 219,
      "name": "Sketch27",
      "suppressed": false,
      "component": 217,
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
      "id": 220,
      "name": "Revolve14",
      "suppressed": false,
      "body_names": [
        "Body14"
      ],
      "param_names": [
        "d229"
      ],
      "component": 217,
      "type": "revolve",
      "sketch": 219,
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
      "id": 221,
      "name": "Sketch28",
      "suppressed": false,
      "param_names": [
        "d230"
      ],
      "component": 217,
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
      "id": 222,
      "name": "Extrude15",
      "suppressed": false,
      "param_names": [
        "d231"
      ],
      "component": 217,
      "type": "extrude",
      "sketch": 221,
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
      "id": 223,
      "name": "Thread14",
      "suppressed": false,
      "component": 217,
      "face_names": [
        "F220:side:l2"
      ],
      "type": "thread",
      "face": [1.5, 0.0, -6.0],
      "designation": "M3x0.5",
      "continuous_flanks": true
    }
  ],
  "next_id": 243,
  "reserved_body_names": [
    "Body1",
    "Body10",
    "Body11",
    "Body12",
    "Body13",
    "Body14",
    "Body2",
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
      "name": "01_SheetMetal_Frame",
      "parent": 0
    },
    {
      "id": 19,
      "identification_color_index": 1,
      "name": "02_SheetMetal_UCradle",
      "parent": 0
    },
    {
      "id": 37,
      "identification_color_index": 2,
      "name": "03_Aozoom_W5_Pod",
      "parent": 0
    },
    {
      "id": 62,
      "identification_color_index": 3,
      "name": "04A_Hinge_Bottom_Fixed",
      "parent": 0
    },
    {
      "id": 71,
      "identification_color_index": 4,
      "name": "04B_Hinge_Bottom_Moving",
      "parent": 0
    },
    {
      "id": 80,
      "identification_color_index": 5,
      "name": "05_Servo_25kg_DS3225",
      "parent": 0
    },
    {
      "id": 89,
      "identification_color_index": 6,
      "name": "06_Servo_Horn_25T",
      "parent": 0
    },
    {
      "id": 98,
      "identification_color_index": 7,
      "name": "07_Pushrod_SI3TK_52mm",
      "parent": 0
    },
    {
      "id": 109,
      "identification_color_index": 8,
      "name": "Bolt_Servo_M4",
      "parent": 0,
      "metadata": {
        "description": "Socket head cap screw M4x12",
        "part_number": "ISO 4762 M4x12"
      }
    },
    {
      "id": 123,
      "identification_color_index": 9,
      "name": "Bolt_PodSide_M5",
      "parent": 0,
      "metadata": {
        "description": "Socket head cap screw M5x12",
        "part_number": "ISO 4762 M5x12"
      }
    },
    {
      "id": 137,
      "identification_color_index": 10,
      "name": "Bolt_CrashBar_M8",
      "parent": 0,
      "metadata": {
        "description": "Hex head bolt / screw M8x20",
        "part_number": "ISO 4017 M8x20"
      }
    },
    {
      "id": 147,
      "identification_color_index": 11,
      "name": "Screw_HingeFixed_1",
      "parent": 0,
      "metadata": {
        "description": "Countersunk socket screw M5x10",
        "part_number": "ISO 10642 M5x10"
      }
    },
    {
      "id": 154,
      "identification_color_index": 12,
      "name": "Screw_HingeMove_1",
      "parent": 0,
      "metadata": {
        "description": "Button head cap screw M5x10",
        "part_number": "ISO 7380-1 M5x10"
      }
    },
    {
      "id": 161,
      "identification_color_index": 13,
      "name": "Screw_HingeFixed_2",
      "parent": 0,
      "metadata": {
        "description": "Countersunk socket screw M5x10",
        "part_number": "ISO 10642 M5x10"
      }
    },
    {
      "id": 168,
      "identification_color_index": 14,
      "name": "Screw_HingeMove_2",
      "parent": 0,
      "metadata": {
        "description": "Button head cap screw M5x10",
        "part_number": "ISO 7380-1 M5x10"
      }
    },
    {
      "id": 175,
      "identification_color_index": 15,
      "name": "Screw_HingeFixed_3",
      "parent": 0,
      "metadata": {
        "description": "Countersunk socket screw M5x10",
        "part_number": "ISO 10642 M5x10"
      }
    },
    {
      "id": 182,
      "identification_color_index": 16,
      "name": "Screw_HingeMove_3",
      "parent": 0,
      "metadata": {
        "description": "Button head cap screw M5x10",
        "part_number": "ISO 7380-1 M5x10"
      }
    },
    {
      "id": 189,
      "identification_color_index": 17,
      "name": "Bolt_PodBot_M6_1",
      "parent": 0,
      "metadata": {
        "description": "Button head cap screw M6x12",
        "part_number": "ISO 7380-1 M6x12"
      }
    },
    {
      "id": 196,
      "identification_color_index": 18,
      "name": "Bolt_PodBot_M6_2",
      "parent": 0,
      "metadata": {
        "description": "Button head cap screw M6x12",
        "part_number": "ISO 7380-1 M6x12"
      }
    },
    {
      "id": 203,
      "identification_color_index": 19,
      "name": "Bolt_PodBot_M6_3",
      "parent": 0,
      "metadata": {
        "description": "Button head cap screw M6x12",
        "part_number": "ISO 7380-1 M6x12"
      }
    },
    {
      "id": 210,
      "identification_color_index": 20,
      "name": "Bolt_PushrodA_M3",
      "parent": 0,
      "metadata": {
        "description": "Socket head cap screw M3x12",
        "part_number": "ISO 4762 M3x12"
      }
    },
    {
      "id": 217,
      "identification_color_index": 21,
      "name": "Bolt_PushrodB_M3",
      "parent": 0,
      "metadata": {
        "description": "Socket head cap screw M3x12",
        "part_number": "ISO 4762 M3x12"
      }
    }
  ],
  "next_component_color_index": 22,
  "occurrences": [
    {
      "id": 2,
      "component": 1,
      "parent": 0,
      "name": "01_SheetMetal_Frame:1",
      "transform": [
        [1.0, 0.0, 0.0, 0.0],
        [0.0, 1.0, 0.0, 0.0],
        [0.0, 0.0, 1.0, 0.0],
        [0.0, 0.0, 0.0, 1.0]
      ],
      "grounded": true
    },
    {
      "id": 20,
      "component": 19,
      "parent": 0,
      "name": "02_SheetMetal_UCradle:1",
      "transform": [
        [1.0, 0.0, 0.0, 0.0],
        [0.0, 1.0, 0.0, 0.0],
        [0.0, 0.0, 1.0, 0.0],
        [0.0, 0.0, 0.0, 1.0]
      ],
      "grounded": false
    },
    {
      "id": 38,
      "component": 37,
      "parent": 0,
      "name": "03_Aozoom_W5_Pod:1",
      "transform": [
        [1.0, 0.0, 0.0, 0.0],
        [0.0, 1.0, 0.0, 0.0],
        [0.0, 0.0, 1.0, 0.0],
        [0.0, 0.0, 0.0, 1.0]
      ],
      "grounded": false
    },
    {
      "id": 63,
      "component": 62,
      "parent": 0,
      "name": "04A_Hinge_Bottom_Fixed:1",
      "transform": [
        [1.0, 0.0, 0.0, 0.0],
        [0.0, 1.0, 0.0, 0.0],
        [0.0, 0.0, 1.0, 0.0],
        [0.0, 0.0, 0.0, 1.0]
      ],
      "grounded": false
    },
    {
      "id": 72,
      "component": 71,
      "parent": 0,
      "name": "04B_Hinge_Bottom_Moving:1",
      "transform": [
        [1.0, 0.0, 0.0, 0.0],
        [0.0, 1.0, 0.0, 0.0],
        [0.0, 0.0, 1.0, 0.0],
        [0.0, 0.0, 0.0, 1.0]
      ],
      "grounded": false
    },
    {
      "id": 81,
      "component": 80,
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
      "id": 90,
      "component": 89,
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
      "id": 99,
      "component": 98,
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
      "id": 110,
      "component": 109,
      "parent": 0,
      "name": "Bolt_Servo_M4:1",
      "transform": [
        [1.0, 0.0, 1.2246467991473532e-16, 0.0],
        [1.2246467991473532e-16, 0.0, -1.0, 0.0],
        [0.0, 1.0, 0.0, 0.0],
        [-5.000000000000004, 78.0, -34.75, 1.0]
      ],
      "grounded": false
    },
    {
      "id": 116,
      "component": 109,
      "parent": 0,
      "name": "Bolt_Servo_M4:2",
      "transform": [
        [1.0, 0.0, 1.2246467991473532e-16, 0.0],
        [1.2246467991473532e-16, 0.0, -1.0, 0.0],
        [0.0, 1.0, 0.0, 0.0],
        [4.999999999999996, 78.0, -34.75, 1.0]
      ],
      "grounded": false
    },
    {
      "id": 117,
      "component": 109,
      "parent": 0,
      "name": "Bolt_Servo_M4:3",
      "transform": [
        [1.0, 0.0, 1.2246467991473532e-16, 0.0],
        [1.2246467991473532e-16, 0.0, -1.0, 0.0],
        [0.0, 1.0, 0.0, 0.0],
        [-4.999999999999997, 78.0, 14.749999999999998, 1.0]
      ],
      "grounded": false
    },
    {
      "id": 118,
      "component": 109,
      "parent": 0,
      "name": "Bolt_Servo_M4:4",
      "transform": [
        [1.0, 0.0, 1.2246467991473532e-16, 0.0],
        [1.2246467991473532e-16, 0.0, -1.0, 0.0],
        [0.0, 1.0, 0.0, 0.0],
        [5.000000000000003, 78.0, 14.749999999999998, 1.0]
      ],
      "grounded": false
    },
    {
      "id": 124,
      "component": 123,
      "parent": 0,
      "name": "Bolt_PodSide_M5:1",
      "transform": [
        [1.0, 0.0, -1.2246467991473532e-16, 0.0],
        [1.2246467991473532e-16, 0.0, 1.0, 0.0],
        [0.0, -1.0, 0.0, 0.0],
        [38.0, -67.00000000000001, 24.999999999878113, 1.0]
      ],
      "grounded": false
    },
    {
      "id": 130,
      "component": 123,
      "parent": 0,
      "name": "Bolt_PodSide_M5:2",
      "transform": [
        [1.0, 0.0, -1.2246467991473532e-16, 0.0],
        [1.2246467991473532e-16, 0.0, 1.0, 0.0],
        [0.0, -1.0, 0.0, 0.0],
        [56.0, -67.00000000000001, 24.999999999878113, 1.0]
      ],
      "grounded": false
    },
    {
      "id": 131,
      "component": 123,
      "parent": 0,
      "name": "Bolt_PodSide_M5:3",
      "transform": [
        [1.0, 0.0, 1.2246467991473532e-16, 0.0],
        [1.2246467991473532e-16, 0.0, -1.0, 0.0],
        [0.0, 1.0, 0.0, 0.0],
        [38.0, 67.00000000000001, 24.99999999987812, 1.0]
      ],
      "grounded": false
    },
    {
      "id": 132,
      "component": 123,
      "parent": 0,
      "name": "Bolt_PodSide_M5:4",
      "transform": [
        [1.0, 0.0, 1.2246467991473532e-16, 0.0],
        [1.2246467991473532e-16, 0.0, -1.0, 0.0],
        [0.0, 1.0, 0.0, 0.0],
        [56.0, 67.00000000000001, 24.99999999987812, 1.0]
      ],
      "grounded": false
    },
    {
      "id": 138,
      "component": 137,
      "parent": 0,
      "name": "Bolt_CrashBar_M8:1",
      "transform": [
        [1.0, -1.2246467991473532e-16, 0.0, 0.0],
        [1.2246467991473532e-16, 1.0, 0.0, 0.0],
        [0.0, 0.0, 1.0, 0.0],
        [-20.0, -24.0, -41.5, 1.0]
      ],
      "grounded": false
    },
    {
      "id": 144,
      "component": 137,
      "parent": 0,
      "name": "Bolt_CrashBar_M8:2",
      "transform": [
        [1.0, -1.2246467991473532e-16, 0.0, 0.0],
        [1.2246467991473532e-16, 1.0, 0.0, 0.0],
        [0.0, 0.0, 1.0, 0.0],
        [-20.0, 24.0, -41.5, 1.0]
      ],
      "grounded": false
    },
    {
      "id": 148,
      "component": 147,
      "parent": 0,
      "name": "Screw_HingeFixed_1:1",
      "transform": [
        [6.123233995736766e-17, 0.0, -1.0, 0.0],
        [0.0, 1.0, 0.0, 0.0],
        [1.0, 0.0, 6.123233995736766e-17, 0.0],
        [52.0, -25.0, -13.0, 1.0]
      ],
      "grounded": false
    },
    {
      "id": 155,
      "component": 154,
      "parent": 0,
      "name": "Screw_HingeMove_1:1",
      "transform": [
        [1.0, 0.0, 0.0, 0.0],
        [0.0, -1.0, 1.2246467991473532e-16, 0.0],
        [0.0, -1.2246467991473532e-16, -1.0, 0.0],
        [66.0, -25.0, 0.0, 1.0]
      ],
      "grounded": false
    },
    {
      "id": 162,
      "component": 161,
      "parent": 0,
      "name": "Screw_HingeFixed_2:1",
      "transform": [
        [6.123233995736766e-17, 0.0, -1.0, 0.0],
        [0.0, 1.0, 0.0, 0.0],
        [1.0, 0.0, 6.123233995736766e-17, 0.0],
        [52.0, 0.0, -13.0, 1.0]
      ],
      "grounded": false
    },
    {
      "id": 169,
      "component": 168,
      "parent": 0,
      "name": "Screw_HingeMove_2:1",
      "transform": [
        [1.0, 0.0, 0.0, 0.0],
        [0.0, -1.0, 1.2246467991473532e-16, 0.0],
        [0.0, -1.2246467991473532e-16, -1.0, 0.0],
        [66.0, 0.0, 0.0, 1.0]
      ],
      "grounded": false
    },
    {
      "id": 176,
      "component": 175,
      "parent": 0,
      "name": "Screw_HingeFixed_3:1",
      "transform": [
        [6.123233995736766e-17, 0.0, -1.0, 0.0],
        [0.0, 1.0, 0.0, 0.0],
        [1.0, 0.0, 6.123233995736766e-17, 0.0],
        [52.0, 25.0, -13.0, 1.0]
      ],
      "grounded": false
    },
    {
      "id": 183,
      "component": 182,
      "parent": 0,
      "name": "Screw_HingeMove_3:1",
      "transform": [
        [1.0, 0.0, 0.0, 0.0],
        [0.0, -1.0, 1.2246467991473532e-16, 0.0],
        [0.0, -1.2246467991473532e-16, -1.0, 0.0],
        [66.0, 25.0, 0.0, 1.0]
      ],
      "grounded": false
    },
    {
      "id": 190,
      "component": 189,
      "parent": 0,
      "name": "Bolt_PodBot_M6_1:1",
      "transform": [
        [1.0, 0.0, 0.0, 0.0],
        [0.0, -1.0, 1.2246467991473532e-16, 0.0],
        [0.0, -1.2246467991473532e-16, -1.0, 0.0],
        [52.0, -20.0, 3.0, 1.0]
      ],
      "grounded": false
    },
    {
      "id": 197,
      "component": 196,
      "parent": 0,
      "name": "Bolt_PodBot_M6_2:1",
      "transform": [
        [1.0, 0.0, 0.0, 0.0],
        [0.0, -1.0, 1.2246467991473532e-16, 0.0],
        [0.0, -1.2246467991473532e-16, -1.0, 0.0],
        [52.0, 0.0, 3.0, 1.0]
      ],
      "grounded": false
    },
    {
      "id": 204,
      "component": 203,
      "parent": 0,
      "name": "Bolt_PodBot_M6_3:1",
      "transform": [
        [1.0, 0.0, 0.0, 0.0],
        [0.0, -1.0, 1.2246467991473532e-16, 0.0],
        [0.0, -1.2246467991473532e-16, -1.0, 0.0],
        [52.0, 20.0, 3.0, 1.0]
      ],
      "grounded": false
    },
    {
      "id": 211,
      "component": 210,
      "parent": 0,
      "name": "Bolt_PushrodA_M3:1",
      "transform": [
        [1.0, 0.0, -0.0, 0.0],
        [-0.0, 6.123233995736766e-17, -1.0, 0.0],
        [0.0, 1.0, 6.123233995736766e-17, 0.0],
        [-10.0, 72.3, 17.32, 1.0]
      ],
      "grounded": false
    },
    {
      "id": 218,
      "component": 217,
      "parent": 0,
      "name": "Bolt_PushrodB_M3:1",
      "transform": [
        [1.0, 0.0, -0.0, 0.0],
        [-0.0, 6.123233995736766e-17, -1.0, 0.0],
        [0.0, 1.0, 6.123233995736766e-17, 0.0],
        [42.0, 72.3, 17.32, 1.0]
      ],
      "grounded": false
    }
  ],
  "assembly": {
    "joints": [
      {
        "id": 119,
        "name": "Bolt_Servo_M4 seat",
        "kind": "rigid",
        "a": {
          "occurrence": 81,
          "snap": {
            "type": "circle_center",
            "pick": [-2.8, 77.8, -34.75],
            "face": "F84:bore:side:0",
            "end": "F83:+y#[F82:-z,F83:-z]",
            "x": [0.0, 0.0, -1.0]
          }
        },
        "b": {
          "occurrence": 110,
          "snap": {
            "type": "point",
            "point": [0.0, 0.0, 0.0],
            "z": [0.0, 0.0, -1.0]
          }
        },
        "values": [],
        "limits": [],
        "offset": 0.0,
        "offset_xy": [0.0, 0.0],
        "angle": 3.141592653589793
      },
      {
        "id": 120,
        "name": "Bolt_Servo_M4 seat 2",
        "kind": "rigid",
        "a": {
          "occurrence": 81,
          "snap": {
            "type": "circle_center",
            "pick": [7.2, 77.8, -34.75],
            "face": "F86:bore:side:0",
            "end": "F83:+y#[F82:-z,F83:-z]",
            "x": [0.0, 0.0, -1.0]
          }
        },
        "b": {
          "occurrence": 116,
          "snap": {
            "type": "point",
            "point": [0.0, 0.0, 0.0],
            "z": [0.0, 0.0, -1.0]
          }
        },
        "values": [],
        "limits": [],
        "offset": 0.0,
        "offset_xy": [0.0, 0.0],
        "angle": 3.141592653589793
      },
      {
        "id": 121,
        "name": "Bolt_Servo_M4 seat 3",
        "kind": "rigid",
        "a": {
          "occurrence": 81,
          "snap": {
            "type": "circle_center",
            "pick": [-2.8, 77.8, 14.75],
            "face": "F85:bore:side:0",
            "end": "F83:+y#[F82:+z,F83:+z]",
            "x": [0.0, 0.0, -1.0]
          }
        },
        "b": {
          "occurrence": 117,
          "snap": {
            "type": "point",
            "point": [0.0, 0.0, 0.0],
            "z": [0.0, 0.0, -1.0]
          }
        },
        "values": [],
        "limits": [],
        "offset": 0.0,
        "offset_xy": [0.0, 0.0],
        "angle": 3.141592653589793
      },
      {
        "id": 122,
        "name": "Bolt_Servo_M4 seat 4",
        "kind": "rigid",
        "a": {
          "occurrence": 81,
          "snap": {
            "type": "circle_center",
            "pick": [7.2, 77.8, 14.75],
            "face": "F87:bore:side:0",
            "end": "F83:+y#[F82:+z,F83:+z]",
            "x": [0.0, 0.0, -1.0]
          }
        },
        "b": {
          "occurrence": 118,
          "snap": {
            "type": "point",
            "point": [0.0, 0.0, 0.0],
            "z": [0.0, 0.0, -1.0]
          }
        },
        "values": [],
        "limits": [],
        "offset": 0.0,
        "offset_xy": [0.0, 0.0],
        "angle": 3.141592653589793
      },
      {
        "id": 133,
        "name": "Bolt_PodSide_M5 seat",
        "kind": "rigid",
        "a": {
          "occurrence": 20,
          "snap": {
            "type": "circle_center",
            "pick": [40.65, -66.8, 25.0],
            "face": "F25:face:9",
            "end": "F23:bottom:F22:side:l1",
            "x": [-0.0, 0.0, 1.0]
          }
        },
        "b": {
          "occurrence": 124,
          "snap": {
            "type": "point",
            "point": [0.0, 0.0, 0.0],
            "z": [0.0, 0.0, -1.0]
          }
        },
        "values": [],
        "limits": [],
        "offset": 0.0,
        "offset_xy": [0.0, 0.0],
        "angle": 3.141592653589793
      },
      {
        "id": 134,
        "name": "Bolt_PodSide_M5 seat 2",
        "kind": "rigid",
        "a": {
          "occurrence": 20,
          "snap": {
            "type": "circle_center",
            "pick": [58.65, -66.8, 25.0],
            "face": "F27:face:11",
            "end": "F23:bottom:F22:side:l1",
            "x": [-0.0, 0.0, 1.0]
          }
        },
        "b": {
          "occurrence": 130,
          "snap": {
            "type": "point",
            "point": [0.0, 0.0, 0.0],
            "z": [0.0, 0.0, -1.0]
          }
        },
        "values": [],
        "limits": [],
        "offset": 0.0,
        "offset_xy": [0.0, 0.0],
        "angle": 3.141592653589793
      },
      {
        "id": 135,
        "name": "Bolt_PodSide_M5 seat 3",
        "kind": "rigid",
        "a": {
          "occurrence": 20,
          "snap": {
            "type": "circle_center",
            "pick": [40.65, 66.8, 25.0],
            "face": "F26:face:18",
            "end": "F23:bottom:F22:side:l3",
            "x": [0.0, 0.0, -1.0]
          }
        },
        "b": {
          "occurrence": 131,
          "snap": {
            "type": "point",
            "point": [0.0, 0.0, 0.0],
            "z": [0.0, 0.0, -1.0]
          }
        },
        "values": [],
        "limits": [],
        "offset": 0.0,
        "offset_xy": [0.0, 0.0],
        "angle": 3.141592653589793
      },
      {
        "id": 136,
        "name": "Bolt_PodSide_M5 seat 4",
        "kind": "rigid",
        "a": {
          "occurrence": 20,
          "snap": {
            "type": "circle_center",
            "pick": [58.65, 66.8, 25.0],
            "face": "F28:face:22",
            "end": "F23:bottom:F22:side:l3",
            "x": [0.0, 0.0, -1.0]
          }
        },
        "b": {
          "occurrence": 132,
          "snap": {
            "type": "point",
            "point": [0.0, 0.0, 0.0],
            "z": [0.0, 0.0, -1.0]
          }
        },
        "values": [],
        "limits": [],
        "offset": 0.0,
        "offset_xy": [0.0, 0.0],
        "angle": 3.141592653589793
      },
      {
        "id": 145,
        "name": "Bolt_CrashBar_M8 seat",
        "kind": "rigid",
        "a": {
          "occurrence": 2,
          "snap": {
            "type": "circle_center",
            "pick": [-15.75, -24.0, -41.7],
            "face": "F15:face:10",
            "end": "F4:top",
            "x": [-0.0, 1.0, 0.0]
          }
        },
        "b": {
          "occurrence": 138,
          "snap": {
            "type": "point",
            "point": [0.0, 0.0, 0.0],
            "z": [0.0, 0.0, -1.0]
          }
        },
        "values": [],
        "limits": [],
        "offset": 0.0,
        "offset_xy": [0.0, 0.0],
        "angle": 3.141592653589793
      },
      {
        "id": 146,
        "name": "Bolt_CrashBar_M8 seat 2",
        "kind": "rigid",
        "a": {
          "occurrence": 2,
          "snap": {
            "type": "circle_center",
            "pick": [-15.75, 24.0, -41.7],
            "face": "F16:face:12",
            "end": "F4:top",
            "x": [-0.0, 1.0, 0.0]
          }
        },
        "b": {
          "occurrence": 144,
          "snap": {
            "type": "point",
            "point": [0.0, 0.0, 0.0],
            "z": [0.0, 0.0, -1.0]
          }
        },
        "values": [],
        "limits": [],
        "offset": 0.0,
        "offset_xy": [0.0, 0.0],
        "angle": 3.141592653589793
      },
      {
        "id": 224,
        "name": "Mount_Hinge_Fixed",
        "kind": "rigid",
        "a": {
          "occurrence": 2,
          "snap": {
            "type": "point",
            "point": [49.0, 0.0, -13.0]
          }
        },
        "b": {
          "occurrence": 63,
          "snap": {
            "type": "point",
            "point": [49.0, 0.0, -13.0]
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
        "id": 225,
        "name": "Mount_Servo",
        "kind": "rigid",
        "a": {
          "occurrence": 2,
          "snap": {
            "type": "point",
            "point": [0.0, 74.0, -10.0]
          }
        },
        "b": {
          "occurrence": 81,
          "snap": {
            "type": "point",
            "point": [0.0, 74.0, -10.0]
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
        "id": 226,
        "name": "Pivot_Bottom_Hinge",
        "kind": "revolute",
        "a": {
          "occurrence": 63,
          "snap": {
            "type": "point",
            "point": [52.0, 0.0, 0.0],
            "z": [0.0, 1.0, 0.0],
            "x": [1.0, 0.0, 0.0]
          }
        },
        "b": {
          "occurrence": 72,
          "snap": {
            "type": "point",
            "point": [52.0, 0.0, 0.0],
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
        "id": 227,
        "name": "Cradle_On_Hinge",
        "kind": "rigid",
        "a": {
          "occurrence": 72,
          "snap": {
            "type": "point",
            "point": [62.0, 0.0, 3.0]
          }
        },
        "b": {
          "occurrence": 20,
          "snap": {
            "type": "point",
            "point": [62.0, 0.0, 3.0]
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
        "id": 228,
        "name": "Pod_In_Cradle",
        "kind": "rigid",
        "a": {
          "occurrence": 20,
          "snap": {
            "type": "point",
            "point": [52.0, 0.0, 5.5]
          }
        },
        "b": {
          "occurrence": 38,
          "snap": {
            "type": "point",
            "point": [52.0, 0.0, 5.5]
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
        "id": 229,
        "name": "Pivot_Servo_O2",
        "kind": "revolute",
        "a": {
          "occurrence": 81,
          "snap": {
            "type": "point",
            "point": [0.0, 68.5, 0.0],
            "z": [0.0, 1.0, 0.0],
            "x": [1.0, 0.0, 0.0]
          }
        },
        "b": {
          "occurrence": 90,
          "snap": {
            "type": "point",
            "point": [0.0, 68.5, 0.0],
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
        "id": 230,
        "name": "Pin_Horn_A",
        "kind": "revolute",
        "a": {
          "occurrence": 90,
          "snap": {
            "type": "point",
            "point": [-10.0, 70.0, 17.32],
            "z": [0.0, 1.0, 0.0],
            "x": [1.0, 0.0, 0.0]
          }
        },
        "b": {
          "occurrence": 99,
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
        "id": 231,
        "name": "Pin_Lever_B",
        "kind": "revolute",
        "a": {
          "occurrence": 20,
          "snap": {
            "type": "point",
            "point": [42.0, 70.0, 17.32],
            "z": [0.0, 1.0, 0.0],
            "x": [1.0, 0.0, 0.0]
          }
        },
        "b": {
          "occurrence": 99,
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
        "id": 232,
        "name": "Tie_Bolt_0",
        "kind": "rigid",
        "a": {
          "occurrence": 63,
          "snap": {
            "type": "point",
            "point": [52.0, -25.0, -13.0],
            "z": [1.0, 0.0, 0.0],
            "x": [0.0, 0.0, 1.0]
          }
        },
        "b": {
          "occurrence": 148,
          "snap": {
            "type": "point",
            "point": [0.0, 0.0, 0.0],
            "z": [6.123233995736766e-17, 0.0, 1.0],
            "x": [-1.0, 0.0, 6.123233995736766e-17]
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
        "id": 233,
        "name": "Tie_Bolt_1",
        "kind": "rigid",
        "a": {
          "occurrence": 72,
          "snap": {
            "type": "point",
            "point": [66.0, -25.0, 0.0],
            "z": [0.0, 0.0, -1.0],
            "x": [1.0, 0.0, 0.0]
          }
        },
        "b": {
          "occurrence": 155,
          "snap": {
            "type": "point",
            "point": [0.0, 0.0, 0.0],
            "z": [0.0, -1.2246467991473532e-16, 1.0],
            "x": [1.0, 0.0, 0.0]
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
        "id": 234,
        "name": "Tie_Bolt_2",
        "kind": "rigid",
        "a": {
          "occurrence": 63,
          "snap": {
            "type": "point",
            "point": [52.0, 0.0, -13.0],
            "z": [1.0, 0.0, 0.0],
            "x": [0.0, 0.0, 1.0]
          }
        },
        "b": {
          "occurrence": 162,
          "snap": {
            "type": "point",
            "point": [0.0, 0.0, 0.0],
            "z": [6.123233995736766e-17, 0.0, 1.0],
            "x": [-1.0, 0.0, 6.123233995736766e-17]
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
        "id": 235,
        "name": "Tie_Bolt_3",
        "kind": "rigid",
        "a": {
          "occurrence": 72,
          "snap": {
            "type": "point",
            "point": [66.0, 0.0, 0.0],
            "z": [0.0, 0.0, -1.0],
            "x": [1.0, 0.0, 0.0]
          }
        },
        "b": {
          "occurrence": 169,
          "snap": {
            "type": "point",
            "point": [0.0, 0.0, 0.0],
            "z": [0.0, -1.2246467991473532e-16, 1.0],
            "x": [1.0, 0.0, 0.0]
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
        "id": 236,
        "name": "Tie_Bolt_4",
        "kind": "rigid",
        "a": {
          "occurrence": 63,
          "snap": {
            "type": "point",
            "point": [52.0, 25.0, -13.0],
            "z": [1.0, 0.0, 0.0],
            "x": [0.0, 0.0, 1.0]
          }
        },
        "b": {
          "occurrence": 176,
          "snap": {
            "type": "point",
            "point": [0.0, 0.0, 0.0],
            "z": [6.123233995736766e-17, 0.0, 1.0],
            "x": [-1.0, 0.0, 6.123233995736766e-17]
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
        "id": 237,
        "name": "Tie_Bolt_5",
        "kind": "rigid",
        "a": {
          "occurrence": 72,
          "snap": {
            "type": "point",
            "point": [66.0, 25.0, 0.0],
            "z": [0.0, 0.0, -1.0],
            "x": [1.0, 0.0, 0.0]
          }
        },
        "b": {
          "occurrence": 183,
          "snap": {
            "type": "point",
            "point": [0.0, 0.0, 0.0],
            "z": [0.0, -1.2246467991473532e-16, 1.0],
            "x": [1.0, 0.0, 0.0]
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
        "id": 238,
        "name": "Tie_Bolt_6",
        "kind": "rigid",
        "a": {
          "occurrence": 20,
          "snap": {
            "type": "point",
            "point": [52.0, -20.0, 3.0],
            "z": [0.0, 0.0, -1.0],
            "x": [1.0, 0.0, 0.0]
          }
        },
        "b": {
          "occurrence": 190,
          "snap": {
            "type": "point",
            "point": [0.0, 0.0, 0.0],
            "z": [0.0, -1.2246467991473532e-16, 1.0],
            "x": [1.0, 0.0, 0.0]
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
        "id": 239,
        "name": "Tie_Bolt_7",
        "kind": "rigid",
        "a": {
          "occurrence": 20,
          "snap": {
            "type": "point",
            "point": [52.0, 0.0, 3.0],
            "z": [0.0, 0.0, -1.0],
            "x": [1.0, 0.0, 0.0]
          }
        },
        "b": {
          "occurrence": 197,
          "snap": {
            "type": "point",
            "point": [0.0, 0.0, 0.0],
            "z": [0.0, -1.2246467991473532e-16, 1.0],
            "x": [1.0, 0.0, 0.0]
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
        "id": 240,
        "name": "Tie_Bolt_8",
        "kind": "rigid",
        "a": {
          "occurrence": 20,
          "snap": {
            "type": "point",
            "point": [52.0, 20.0, 3.0],
            "z": [0.0, 0.0, -1.0],
            "x": [1.0, 0.0, 0.0]
          }
        },
        "b": {
          "occurrence": 204,
          "snap": {
            "type": "point",
            "point": [0.0, 0.0, 0.0],
            "z": [0.0, -1.2246467991473532e-16, 1.0],
            "x": [1.0, 0.0, 0.0]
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
        "id": 241,
        "name": "Tie_Bolt_9",
        "kind": "rigid",
        "a": {
          "occurrence": 90,
          "snap": {
            "type": "point",
            "point": [-10.0, 72.3, 17.32],
            "z": [0.0, 1.0, 0.0],
            "x": [1.0, 0.0, 0.0]
          }
        },
        "b": {
          "occurrence": 211,
          "snap": {
            "type": "point",
            "point": [0.0, 0.0, 0.0],
            "z": [0.0, 6.123233995736766e-17, 1.0],
            "x": [1.0, 0.0, 0.0]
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
        "id": 242,
        "name": "Tie_Bolt_10",
        "kind": "rigid",
        "a": {
          "occurrence": 20,
          "snap": {
            "type": "point",
            "point": [42.0, 72.3, 17.32],
            "z": [0.0, 1.0, 0.0],
            "x": [1.0, 0.0, 0.0]
          }
        },
        "b": {
          "occurrence": 218,
          "snap": {
            "type": "point",
            "point": [0.0, 0.0, 0.0],
            "z": [0.0, 6.123233995736766e-17, 1.0],
            "x": [1.0, 0.0, 0.0]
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
  "sheet": {
    "rules": [
      {
        "name": "Steel_2.5mm",
        "thickness": "2.5 mm",
        "k_factor": "0.42",
        "bend_radius": "2.5 mm",
        "relief_width": "2.5 mm",
        "relief_depth": "3.5 mm",
        "corner_relief": "Thickness * 4.0",
        "corner_relief_shape": "round",
        "bend_relief_shape": "obround",
        "hem_gap": "0.01 mm",
        "gap": "Thickness",
        "material": "CRCA Steel"
      }
    ],
    "active": "Steel_2.5mm"
  },
  "parts": {
    "109": {
      "family": "socket_head_cap_screw",
      "size": "M4",
      "length": 12.0
    },
    "123": {
      "family": "socket_head_cap_screw",
      "size": "M5",
      "length": 12.0
    },
    "137": {
      "family": "hex_bolt",
      "size": "M8",
      "length": 20.0
    },
    "147": {
      "family": "countersunk_socket_screw",
      "size": "M5",
      "length": 10.0
    },
    "154": {
      "family": "button_head_cap_screw",
      "size": "M5",
      "length": 10.0
    },
    "161": {
      "family": "countersunk_socket_screw",
      "size": "M5",
      "length": 10.0
    },
    "168": {
      "family": "button_head_cap_screw",
      "size": "M5",
      "length": 10.0
    },
    "175": {
      "family": "countersunk_socket_screw",
      "size": "M5",
      "length": 10.0
    },
    "182": {
      "family": "button_head_cap_screw",
      "size": "M5",
      "length": 10.0
    },
    "189": {
      "family": "button_head_cap_screw",
      "size": "M6",
      "length": 12.0
    },
    "196": {
      "family": "button_head_cap_screw",
      "size": "M6",
      "length": 12.0
    },
    "203": {
      "family": "button_head_cap_screw",
      "size": "M6",
      "length": 12.0
    },
    "210": {
      "family": "socket_head_cap_screw",
      "size": "M3",
      "length": 12.0
    },
    "217": {
      "family": "socket_head_cap_screw",
      "size": "M3",
      "length": 12.0
    }
  },
  "materials": {
    "Body1": "Steel",
    "Body10": "Steel",
    "Body11": "Steel",
    "Body12": "Steel",
    "Body13": "Steel",
    "Body14": "Steel",
    "Body2": "Steel",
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
      "CradleSheet": {
        "name": "Custom",
        "color": [203, 213, 225],
        "opacity": 1.0
      },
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
      "FrameSheet": {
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
      "HingeBotFixed": {
        "name": "Custom",
        "color": [16, 185, 129],
        "opacity": 1.0
      },
      "HingeBotMoving": {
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
      "LeverSpacer": {
        "name": "Custom",
        "color": [245, 158, 11],
        "opacity": 1.0
      },
      "PodBody": {
        "name": "Custom",
        "color": [30, 41, 59],
        "opacity": 1.0
      },
      "PushrodStud": {
        "name": "Custom",
        "color": [226, 232, 240],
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
      "Stop_Hidden_0deg": {
        "name": "Custom",
        "color": [17, 24, 39],
        "opacity": 1.0
      },
      "Stop_MaxUp_120deg": {
        "name": "Custom",
        "color": [17, 24, 39],
        "opacity": 1.0
      }
    }
  }
}