@Slf4j
@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtService jwtService;

    @Override
    protected void doFilterInternal(...) {

        try {

            String authHeader = request.getHeader("Authorization");

            if(authHeader == null || !authHeader.startsWith("Bearer ")){
                filterChain.doFilter(request,response);
                return;
            }

            String token = authHeader.substring(7);

            String username = jwtService.extractUsername(token);

            ...

        } catch (ExpiredJwtException e){

            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);

            ...

        } catch (MalformedJwtException e){

            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);

            ...

        }

    }

}