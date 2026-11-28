package ca.yorku.cmg.lob.stockexchange.tradingagent;

import ca.yorku.cmg.lob.stockexchange.StockExchange;
import ca.yorku.cmg.lob.stockexchange.events.NewsBoard;
import ca.yorku.cmg.lob.trader.Trader;

public class TradingAgentFactory extends AbstractTradingAgentFactory {

    @Override
    public TradingAgent createAgent(String type, String style, Trader t, StockExchange e, NewsBoard n) {
        TradingAgent agent;

        if (type.equals("Institutional")) {
            agent = new TradingAgentInstitutional(t, e, n);
        } else {
            agent = new TradingAgentRetail(t, e, n);
        }

        if (style.equals("Conservative")) {
            agent.setStrategy(new TradingStrategyConservative(t, e));
        } else {
            agent.setStrategy(new TradingStrategyAggressive(t, e));
        }

        return agent;
    }
}