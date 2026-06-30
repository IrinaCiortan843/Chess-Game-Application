package first_step;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Utility class for reading JSON documents using JSON.simple ("simple-json").
 *
 * ###### IMPORTANT: This is just an example of how to read JSON documents using the library.
 * Your classes might differ slightly, so don’t hesitate to update this class as needed.
 *
 * Expected structures:
 * - accounts.json: an array of objects with fields: email (String), password (String), points (Number), games (array of numbers)
 * - games.json: an array of objects with fields matching the JSON provided:
 *   id (Number), players (array of {email, color}), currentPlayerColor (String),
 *   board (array of {type, color, position}), moves (array of {playerColor, from, to})
 */
public final class JsonReaderUtil {

    private JsonReaderUtil() {
    }

    /**
     * Reads the accounts from the given JSON file path.
     *
     * @param path path to accounts.json
     * @return list of Account objects (empty list if file not found or array empty)
     * @throws IOException    if I/O fails
     * @throws ParseException if JSON is invalid
     */
    public static List<Account> readAccounts(Path path) throws IOException, ParseException {
        if (path == null || !Files.exists(path)) {
            return new ArrayList<>();
        }
        try (Reader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            JSONParser parser = new JSONParser();
            Object root = parser.parse(reader);
            JSONArray arr = asArray(root);
            List<Account> result = new ArrayList<>();

            if (arr == null) {
                return result;
            }

            for (Object item : arr) {
                JSONObject obj = asObject(item);
                if (obj == null) {
                    continue;
                }

                Account acc = new Account();
                acc.setEmail(asString(obj.get("email")));
                acc.setPassword(asString(obj.get("password")));
                acc.setPoints(asInt(obj.get("points"), 0));
                List<Integer> gameIds = new ArrayList<>();
                JSONArray games = asArray(obj.get("games"));
                if (games != null) {
                    for (Object gid : games) {
                        gameIds.add(asInt(gid, 0));
                    }
                }
                acc.setGames(gameIds);
                result.add(acc);
            }
            return result;
        }
    }

    /**
     * Reads the games from the given JSON file path and returns them as a map by id.
     * The structure strictly follows games.json as provided (no title/genre).
     *
    // * @param path path to games.json
     * @return map id -> Game (empty if file missing or array empty)
     * @throws IOException    if I/O fails
     * @throws ParseException if JSON is invalid
     */
/*
    public static Map<Long, Game> readGamesAsMap(Path path) throws IOException, ParseException {
        Map<Long, Game> map = new HashMap<>();
        if (path == null || !Files.exists(path)) {
            return map;
        }
        try (Reader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            JSONParser parser = new JSONParser();
            Object root = parser.parse(reader);
            JSONArray arr = asArray(root);
            if (arr == null) return map;
            for (Object item : arr) {
                JSONObject obj = asObject(item);
                if (obj == null) {
                    continue;
                }
                long id = asLong(obj.get("id"), -1);
                if (id < 0) {
                    continue;
                }// skip invalid
                Game g = new Game();
                g.setId(id);

                // players array
                JSONArray playersArr = asArray(obj.get("players"));
                if (playersArr != null) {
                    List<Player> players = new ArrayList<>();
                    for (Object pItem : playersArr) {
                        JSONObject pObj = asObject(pItem);
                        if (pObj == null) {
                            continue;
                        }
                        String email = asString(pObj.get("email"));
                        String color = asString(pObj.get("color"));
                        players.add(new Player(email, color));
                    }
                    g.setPlayers(players);
                }

                // currentPlayerColor
                g.setCurrentPlayerColor(asString(obj.get("currentPlayerColor")));

                // board array
                JSONArray boardArr = asArray(obj.get("board"));
                if (boardArr != null) {
                    List<Piece> board = new ArrayList<>();
                    for (Object bItem : boardArr) {
                        JSONObject bObj = asObject(bItem);
                        if (bObj == null) {
                            continue;
                        }

                        String type = asString(bObj.get("type"));
                        String color = asString(bObj.get("color"));
                        String position = asString(bObj.get("position"));
                        board.add(new Piece(type, color, position));
                    }
                    g.setBoard(board);
                }

                // Parse optional moves array
                JSONArray movesArr = asArray(obj.get("moves"));
                if (movesArr != null) {
                    List<Move> moves = new ArrayList<>();
                    for (Object mItem : movesArr) {
                        JSONObject mObj = asObject(mItem);
                        if (mObj == null) {
                            continue;
                        }

                        String playerColor = asString(mObj.get("playerColor"));
                        String from = asString(mObj.get("from"));
                        String to = asString(mObj.get("to"));
                        moves.add(new Move(playerColor, from, to));
                    }
                    g.setMoves(moves);
                }
                map.put(id, g);
            }
        }
        return map;
    }

    // -------- helper converters --------

    private static JSONArray asArray(Object o) {
        return (o instanceof JSONArray) ? (JSONArray) o : null;
    }

    private static JSONObject asObject(Object o) {
        return (o instanceof JSONObject) ? (JSONObject) o : null;
    }

    private static String asString(Object o) {
        return o == null ? null : String.valueOf(o);
    }

    private static int asInt(Object o, int def) {
        if (o instanceof Number) return ((Number) o).intValue();
        try {
            return o != null ? Integer.parseInt(String.valueOf(o)) : def;
        } catch (NumberFormatException e) {
            return def;
        }
    }

    private static long asLong(Object o, long def) {
        if (o instanceof Number) return ((Number) o).longValue();
        try {
            return o != null ? Long.parseLong(String.valueOf(o)) : def;
        } catch (NumberFormatException e) {
            return def;
        }
    }
}*/

public static Map<Long, Game> readGamesAsMap(Path path) throws IOException, ParseException, InvalidCommandException {
    Map<Long, Game> map = new HashMap<>();
    if (path == null || !Files.exists(path)) {
        return map;
    }
    try (Reader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
        JSONParser parser = new JSONParser();
        Object root = parser.parse(reader);
        JSONArray arr = asArray(root);
        if (arr == null) return map;

        for (Object item : arr) {
            JSONObject obj = asObject(item);
            if (obj == null) continue;

            long id = asLong(obj.get("id"), -1);
            if (id < 0) continue;

            List<Player> tempPlayers = new ArrayList<>();
            JSONArray playersArr = asArray(obj.get("players"));
            if (playersArr != null) {
                for (Object pItem : playersArr) {
                    JSONObject pObj = asObject(pItem);
                    if (pObj == null) continue;

                    String email = asString(pObj.get("email"));
                    String color = asString(pObj.get("color"));
                    tempPlayers.add(new Player(email, parseColor(color)));
                }
            }

            List<Piece> boardPieces = new ArrayList<>();
            JSONArray boardArr = asArray(obj.get("board"));
            if (boardArr != null) {
                for (Object bItem : boardArr) {
                    JSONObject bObj = asObject(bItem);
                    if (bObj == null) continue;

                    String type = asString(bObj.get("type"));
                    String color = asString(bObj.get("color"));
                    String position = asString(bObj.get("position"));
                    boardPieces.add(createPiece(type, color, position));
                }
            }

            List<Move> moves = new ArrayList<>();
            JSONArray movesArr = asArray(obj.get("moves"));
            if (movesArr != null) {
                for (Object mItem : movesArr) {
                    JSONObject mObj = asObject(mItem);
                    if (mObj == null) continue;

                    String playerColor = asString(mObj.get("playerColor"));
                    String from = asString(mObj.get("from"));
                    String to = asString(mObj.get("to"));

                    Piece captured = null;
                    JSONObject capturedObj = asObject(mObj.get("captured"));
                    if (capturedObj != null) {
                        String type = asString(capturedObj.get("type"));
                        String color = asString(capturedObj.get("color"));
                        captured = createPiece(type, color, "A1");
                    }
                    moves.add(new Move(parseColor(playerColor), parsePosition(from), parsePosition(to), captured));
                }
            }

            String currentPlayerColor = asString(obj.get("currentPlayerColor"));
            Colors currentPlayer = parseColor(currentPlayerColor);


            Game g = new Game((int) id, tempPlayers.get(0), tempPlayers.get(1), currentPlayer, boardPieces, moves, false);
            map.put(id, g);
        }
    }
    return map;
}
    private static Position parsePosition(String s) throws InvalidCommandException {
        if (s == null || s.length() != 2) {
        throw new InvalidCommandException("format invalid" + s);
        }
        char x = s.charAt(0);
        int y;
        try {
            y = Integer.parseInt(String.valueOf(s.charAt(1)));
        } catch (NumberFormatException e) {
        throw new InvalidCommandException("invalid");
        }
        if (x < 'A' || x > 'H' || y < 1 || y > 8) {
        throw new InvalidCommandException("coordonate in afara tablei" + s);
        }
        return new Position(x, y);
    }

    private static Colors parseColor(String s) throws InvalidCommandException {
        try {
            return Colors.valueOf(s.toUpperCase());
        } catch (IllegalArgumentException e) {
        throw new InvalidCommandException("culoare invalida" + s);
        }
    }

    private static Piece createPiece(String typeStr, String colorStr, String positionStr) throws InvalidCommandException {
        Colors color = parseColor(colorStr);
        Position pos = parsePosition(positionStr);
        char type = typeStr.charAt(0);

        switch (type) {
            case 'K': return new King(color, pos);
            case 'Q': return new Queen(color, pos);
            case 'R': return new Rook(color, pos);
            case 'B': return new Bishop(color, pos);
            case 'N': return new Knight(color, pos);
            case 'P': return new Pawn(color, pos);
            default:
            throw new InvalidCommandException("piesa invalida" + typeStr);
        }
    }

// -------- helper converters --------

    private static JSONArray asArray(Object o) {
        return (o instanceof JSONArray) ? (JSONArray) o : null;
    }

    private static JSONObject asObject(Object o) {
        return (o instanceof JSONObject) ? (JSONObject) o : null;
    }

    private static String asString(Object o) {
        return o == null ? null : String.valueOf(o);
    }

    private static int asInt(Object o, int def) {
        if (o instanceof Number) return ((Number) o).intValue();
        try {
            return o != null ? Integer.parseInt(String.valueOf(o)) : def;
        } catch (NumberFormatException e) {
            return def;
        }
    }

    private static long asLong(Object o, long def) {
        if (o instanceof Number) return ((Number) o).longValue();
        try {
            return o != null ? Long.parseLong(String.valueOf(o)) : def;
        } catch (NumberFormatException e) {
            return def;
        }
    }
}