export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface MortgageCase {
  id: string;
  note: string;
  externalId: string;
  dueDate?: string;
  reasonCode: string;
  branchCode: string;
  feeAmount?: number;
  productCode: string;
  updatedAt: string;
  score?: number;
  channel: string;
  currency: string;
  amount?: number;
  status: string;
  riskBand: string;
  region?: string;
  approvedBy: string;
  createdAt: string;
  customerId?: string;
  ratePercent: number;
  term: number;
  reference?: string;
  attempts: number;
  active: boolean;
  priority?: number;
  effectiveDate: string;
  accountId: string;
  limitAmount?: number;
  expiryDate: string;
}
