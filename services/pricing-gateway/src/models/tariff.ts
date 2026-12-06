export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Tariff {
  id: string;
  currency: string;
  approvedBy: string;
  customerId?: string;
  term: number;
  reasonCode: string;
  attempts?: number;
  branchCode: string;
  effectiveDate: string;
  externalId?: string;
  reference: string;
  accountId: string;
  channel?: string;
  updatedAt: string;
  status: string;
  riskBand?: string;
  limitAmount: number;
  createdAt: string;
  region?: string;
  productCode: string;
  score: number;
  active?: boolean;
  dueDate: string;
  amount: number;
  priority?: number;
  feeAmount: number;
  expiryDate: string;
  note?: string;
  ratePercent: number;
}
