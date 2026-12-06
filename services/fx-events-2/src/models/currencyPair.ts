export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface CurrencyPair {
  id: string;
  updatedAt: string;
  score: number;
  currency?: string;
  status: string;
  approvedBy: string;
  riskBand?: string;
  externalId: string;
  expiryDate: string;
  dueDate?: string;
  channel: string;
  reference: string;
  ratePercent?: number;
  productCode: string;
  attempts: number;
  term?: number;
  accountId: string;
  branchCode: string;
  effectiveDate?: string;
  feeAmount: number;
  note: string;
  customerId?: string;
  priority: number;
  active: boolean;
  amount?: number;
  createdAt: string;
  reasonCode: string;
  region?: string;
  limitAmount: number;
}
